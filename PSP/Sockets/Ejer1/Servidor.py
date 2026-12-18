import socket
import threading

HOST = '127.0.0.1'
PORT = 6000

# Listas asociadas por posición: conexiones[i] pertenece a alias[i]
conexiones = []
alias = []


def enviar_a_todos(mensaje, emisor = None):
    """Envía un mensaje a todos los usuarios conectados (menos al emisor, si se indica)."""

    for conn in list(conexiones):  # se recorre una copia porque la lista puede cambiar
        if conn is emisor:
            continue
        try:
            conn.sendall(mensaje.encode('utf-8'))
        except Exception as e:
            print(f"[Servidor] Error al enviar a un cliente: {e}")


def eliminar_cliente(conn):
    """Elimina al cliente de ambas listas y cierra su socket."""

    if conn in conexiones:
        posicion = conexiones.index(conn)
        conexiones.pop(posicion)
        nombre = alias.pop(posicion)
        print(f"[Servidor] {nombre} se ha desconectado")
        enviar_a_todos(f"*** {nombre} ha salido del chat ***\n")
    conn.close()


def atender_cliente(conn, addr):
    """Función del hilo: se lanza un hilo por cada cliente conectado."""

    try:
        # 1. El usuario elige su alias
        conn.sendall("Elige tu alias: ".encode('utf-8'))
        nombre = conn.recv(1024).decode('utf-8').strip()
        if not nombre:
            nombre = f"{addr[0]}:{addr[1]}"

        conexiones.append(conn)
        alias.append(nombre)
        print(f"[Servidor] {nombre} se ha conectado desde {addr}")
        enviar_a_todos(f"*** {nombre} ha entrado en el chat ***\n")

        # 2. Se reciben los mensajes y se reparten al resto de usuarios
        while True:
            datos = conn.recv(1024)
            if not datos:  # datos vacíos = el cliente ha cerrado la conexión
                break
            mensaje = datos.decode('utf-8').strip()
            if mensaje.lower() == "salir":
                break
            # El alias se localiza con la posición de la conexión en la lista
            nombre = alias[conexiones.index(conn)]
            enviar_a_todos(f"{nombre}: {mensaje}\n", emisor=conn)
    except Exception as e:
        print(f"[Servidor] Error con el cliente {addr}: {e}")
    finally:
        eliminar_cliente(conn)


def main():
    try:
        with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as servidor:
            servidor.bind((HOST, PORT))
            servidor.listen()
            print(f"[Servidor] Sala de chat esperando conexiones en {HOST}:{PORT}")
            print("Pulsa Ctrl+C para detenerlo.")
            
            while True:
                conn, addr = servidor.accept()  # se bloquea hasta que llega un cliente
                hilo = threading.Thread(target=atender_cliente, args=(conn, addr), daemon=True)
                hilo.start()
    except KeyboardInterrupt:  # captura Ctrl+C para detener el servidor correctamente
        print("\n[Servidor] Detenido por el usuario.")


if __name__ == "__main__":
    main()