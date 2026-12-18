import socket

HOST = '127.0.0.1'
PORT = 8000

# Deben coincidir con las marcas del servidor
MARCA_TURNO = "Tu turno"
MARCA_FIN = "Fin"


def main():
    try:
        with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as sock:
            sock.connect((HOST, PORT))

            while True:
                datos = sock.recv(4096)  # espera mensajes del servidor
                if not datos:
                    print("[Cliente] El servidor ha cerrado la conexión.")
                    break
                mensaje = datos.decode('utf-8')

                if mensaje.endswith(MARCA_FIN):
                    print(mensaje[:-len(MARCA_FIN)])
                    break
                elif mensaje.endswith(MARCA_TURNO):
                    print(mensaje[:-len(MARCA_TURNO)], end='')
                    respuesta = input()
                    sock.sendall(respuesta.encode('utf-8'))
                else:
                    print(mensaje, end='')
    except KeyboardInterrupt:
        print("\n[Cliente] Subasta cerrada por el usuario.")
    except Exception as e:
        print(f"[Cliente] Error: {e}")


if __name__ == "__main__":
    main()