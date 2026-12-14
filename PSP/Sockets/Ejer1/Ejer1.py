import socket
import threading

HOST = '127.0.0.1'
PORT = 6000


def recibir_mensajes(sock):
    """Hilo secundario: bucle infinito bloqueado en recv() esperando datos del servidor."""
    while True:
        try:
            datos = sock.recv(1024)
        except Exception:
            break
        if not datos:
            print("\n[Cliente] El servidor ha cerrado la conexión.")
            break
        print(datos.decode('utf-8'), end='')


def main():
    try:
        with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as sock:
            sock.connect((HOST, PORT))

            # Hilo daemon: termina automáticamente cuando acaba el programa principal
            hilo_recibir = threading.Thread(target=recibir_mensajes, args=(sock,), daemon=True)
            hilo_recibir.start()

            # Hilo principal: lee del teclado y envía (la primera línea es el alias)
            print("Escribe 'salir' para abandonar el chat.")
            while True:
                texto = input()
                sock.sendall(texto.encode('utf-8'))
                if texto.lower() == "salir":
                    break
    except KeyboardInterrupt:
        print("\n[Cliente] Chat cerrado por el usuario.")
    except Exception as e:
        print(f"[Cliente] Error: {e}")


if __name__ == "__main__":
    main()