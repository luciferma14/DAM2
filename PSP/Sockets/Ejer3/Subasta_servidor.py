import socket
import threading

HOST = '127.0.0.1'
PORT = 8000
FICHERO_PRODUCTOS = "productos.txt"

# Marcas que se añaden al final de los mensajes para que el cliente sepa qué hacer
MARCA_TURNO = "Tu turno"  # el cliente debe escribir una respuesta
MARCA_FIN = "Fin"          # el cliente debe terminar

# producto -> [puja más alta actual, nombre del cliente que la ha hecho]
productos = {}


def cargar_productos():
    """Lee el fichero (formato producto:precio) y rellena el diccionario de productos."""
    with open(FICHERO_PRODUCTOS, encoding="utf-8") as fichero:
        for linea in fichero:
            linea = linea.strip()
            if linea:
                nombre, precio = linea.split(":")
                productos[nombre.strip().lower()] = [int(precio), None]


def preguntar(conn, texto):
    """Envía un mensaje al cliente y espera su respuesta. Devuelve None si se desconecta."""
    conn.sendall((texto + MARCA_TURNO).encode('utf-8'))
    datos = conn.recv(1024)
    if not datos:  # el cliente ha cerrado la conexión
        return None
    return datos.decode('utf-8').strip()


def atender_cliente(conn, addr):
    """Función del hilo: se lanza un hilo por cada cliente conectado."""
    nombre = None
    try:
        # 1. El cliente indica su nombre
        nombre = preguntar(conn, "Introduce tu nombre: ")
        if not nombre:
            return
        print(f"[Servidor] {nombre} se ha conectado desde {addr}")

        aviso = ""  # mensaje que se antepone a la siguiente pregunta
        while True:
            # 2. Se muestra la lista de productos y el cliente elige uno
            lista = ", ".join(productos.keys())
            eleccion = preguntar(conn, f"{aviso}Productos: [{lista}]\n"
                                       f"Elige un producto (o 'exit' para salir): ")
            aviso = ""
            if eleccion is None or eleccion.lower() == "exit":
                break

            producto = eleccion.lower()
            if producto not in productos:
                aviso = "Producto no está en la lista\n\n"
                continue

            # 3. Se muestra la última puja y el cliente puja
            precio_actual = productos[producto][0]
            respuesta = preguntar(conn, f"{producto} - Última puja: {precio_actual}\n"
                                        f"Introduce tu puja: ")
            if respuesta is None:
                break

            try:
                puja = int(respuesta)
            except ValueError:
                aviso = "Puja no válida. Puja rechazada.\n\n"
                continue

            # 4. Solo se acepta si supera la puja actual
            if puja > productos[producto][0]:
                productos[producto] = [puja, nombre]
                print(f"> {nombre} puja {puja} por {producto}")
                aviso = f"Puja aceptada: {producto} - Nuevo precio: {puja}\n\n"
            else:
                aviso = "Puja rechazada: debe ser mayor que la última puja.\n\n"

        conn.sendall((f"Hasta pronto, {nombre}.\n" + MARCA_FIN).encode('utf-8'))
    except Exception as e:
        print(f"[Servidor] Error con el cliente {addr}: {e}")
    finally:
        if nombre:
            print(f"[Servidor] {nombre} se ha desconectado")
        conn.close()


def main():
    try:
        cargar_productos()
        with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as servidor:
            servidor.bind((HOST, PORT))
            servidor.listen()
            print(f"[Servidor] Casa de subastas esperando clientes en {HOST}:{PORT}")
            print("Pulsa Ctrl+C para cerrar la subasta.")
            while True:
                conn, addr = servidor.accept()  # se bloquea hasta que llega un cliente
                hilo = threading.Thread(target=atender_cliente, args=(conn, addr), daemon=True)
                hilo.start()
    except KeyboardInterrupt:  # captura Ctrl+C para cerrar la subasta correctamente
        print("\n[Servidor] Subasta cerrada. Resultados:")
        for producto, (precio, ganador) in productos.items():
            if ganador:
                print(f"  {producto}: gana {ganador} con {precio}")
            else:
                print(f"  {producto}: sin pujas")
    except Exception as e:
        print(f"[Servidor] Error inesperado: {e}")


if __name__ == "__main__":
    main()