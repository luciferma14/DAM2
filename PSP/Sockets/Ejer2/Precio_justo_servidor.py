HOST = '127.0.0.1'
PORT = 7000
NUM_JUGADORES = 3
FICHERO_OBJETOS = "objetos.txt"

MARCA_TURNO = "Tu turno"
MARCA_FIN = "Fin"

def cargar_objetos():
    "Lee el fichero de objectos (formato: nombre:precio) y devuelve una lista de tuplas"
    objetos = []
    with open(FICHERO_OBJETOS, encoding="utf-8") as fichero:
        for linea in fichero:
            linea = linea.strip()
            if linea:
                nombre, precio = linea.split(";")
                objetos.append((nombre, float(precio)))
    return objetos

def convertir_precio(texto):
    """Convierte el texto recibido en un precio. Lanza ValueError si no es válido."""
    precio = float(texto.replace(",", "."))
    if precio < 0:
        raise ValueError("precio negativo")
    return precio


def convertir_si_no(texto):
    """Convierte el texto recibido en True (s) o False (n). Lanza ValueError si no es válido."""
    texto = texto.lower()
    if texto == "s":
        return True
    if texto == "n":
        return False
    raise ValueError("respuesta no válida")


def preguntar(conn, texto, convertir, resultados, posicion):
    """Función del hilo: envía una pregunta a un jugador y guarda su respuesta ya convertida.
    Si el jugador falla o se desconecta, guarda None."""
    try:
        conn.sendall((texto + MARCA_TURNO).encode('utf-8'))
        while True:
            datos = conn.recv(1024)
            if not datos:  # el jugador ha cerrado la conexión
                resultados[posicion] = None
                return
            try:
                resultados[posicion] = convertir(datos.decode('utf-8').strip())
                return
            except ValueError:
                conn.sendall(("Respuesta no válida, inténtalo de nuevo.\n" + MARCA_TURNO).encode('utf-8'))
    except Exception as e:
        print(f"[Servidor] Error con el jugador {posicion + 1}: {e}")
        resultados[posicion] = None


def preguntar_a_todos(conexiones, texto, convertir):
    """Pregunta lo mismo a todos los jugadores a la vez (un hilo por jugador)
    y espera con join() a que todos hayan respondido."""
    resultados = [None] * len(conexiones)
    hilos = []
    for i, conn in enumerate(conexiones):
        hilo = threading.Thread(target=preguntar, args=(conn, texto, convertir, resultados, i))
        hilos.append(hilo)
        hilo.start()
    for hilo in hilos:
        hilo.join()
    return resultados


def calcular_resultado(nombre, precio, apuestas):
    """Decide quién gana y devuelve el texto con el resultado."""
    lineas = [f"\n--- RESULTADO ---",
              f"El precio real de '{nombre}' es {precio:.2f} €"]
    validos = []  # jugadores que no se han pasado: (posición, apuesta)
    for i, apuesta in enumerate(apuestas):
        if apuesta is None:
            lineas.append(f"Jugador {i + 1}: sin respuesta")
        elif apuesta > precio:
            lineas.append(f"Jugador {i + 1}: {apuesta:.2f} € -> ¡Se ha pasado!")
        else:
            lineas.append(f"Jugador {i + 1}: {apuesta:.2f} €")
            validos.append((i, apuesta))

    if validos:
        mejor = max(apuesta for _, apuesta in validos)
        ganadores = [f"Jugador {i + 1}" for i, apuesta in validos if apuesta == mejor]
        if mejor == precio:
            lineas.append(f"¡PRECIO EXACTO! Ganador/es: {', '.join(ganadores)}")
        else:
            lineas.append(f"Ganador/es: {', '.join(ganadores)} (el/los que más se ha(n) acercado sin pasarse)")
    else:
        lineas.append("Nadie gana: todos se han pasado.")
    return "\n".join(lineas)


def main():
    conexiones = []
    try:
        objetos = cargar_objetos()
        with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as servidor:
            servidor.bind((HOST, PORT))
            servidor.listen()
            print(f"[Servidor] El Precio Justo esperando {NUM_JUGADORES} jugadores en {HOST}:{PORT}")
            print("Pulsa Ctrl+C para detenerlo.")

            # Se esperan los 3 jugadores
            while len(conexiones) < NUM_JUGADORES:
                conn, addr = servidor.accept()
                conexiones.append(conn)
                print(f"[Servidor] Jugador {len(conexiones)} conectado desde {addr}")
                conn.sendall((f"Bienvenido, eres el Jugador {len(conexiones)}. "
                              f"Esperando al resto de jugadores...\n").encode('utf-8'))

            # Bucle de partidas
            jugar = True
            while jugar:
                nombre, precio = random.choice(objetos)
                print(f"[Servidor] Nueva partida: {nombre} ({precio:.2f} €)")

                texto = (f"\n=== NUEVA PARTIDA ===\n"
                         f"Objeto: {nombre}\n"
                         f"¿Cuánto crees que cuesta? ¡Cuidado, no te pases del precio!\n"
                         f"Tu precio (en €): ")
                apuestas = preguntar_a_todos(conexiones, texto, convertir_precio)

                resultado = calcular_resultado(nombre, precio, apuestas)
                print(resultado)

                # El resultado y la pregunta de otra partida se envían juntos en un solo mensaje
                pregunta = resultado + "\n\n¿Jugar otra partida? (s/n): "
                respuestas = preguntar_a_todos(conexiones, pregunta, convertir_si_no)
                jugar = all(r is True for r in respuestas)

            # Fin del juego
            for conn in conexiones:
                try:
                    conn.sendall(("\nFin del juego. ¡Gracias por jugar!\n" + MARCA_FIN).encode('utf-8'))
                except Exception as e:
                    print(f"[Servidor] Error al despedir a un jugador: {e}")
    except KeyboardInterrupt:  # captura Ctrl+C para detener el servidor correctamente
        print("\n[Servidor] Detenido por el usuario.")
    except Exception as e:
        print(f"[Servidor] Error inesperado: {e}")
    finally:
        for conn in conexiones:
            conn.close()


if __name__ == "__main__":
    main()