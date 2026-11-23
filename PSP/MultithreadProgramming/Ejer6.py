import threading
import time
import random

lock = threading.Lock()
contador_lineas = 0  # Contador global de líneas


def escribir_log(nombre):
    global contador_lineas
    for i in range(1, 6):
        time.sleep(random.random())  # Pausa aleatoria entre 0 y 1 s
        with lock:  # Solo un hilo escribe a la vez
            contador_lineas = contador_lineas + 1
            with open("log.txt", "a") as f:
                f.write(f"{contador_lineas} [{nombre}] Mensaje {i}\n")


if __name__ == "__main__":
    open("log.txt", "w").close()  # Vacía el fichero antes de empezar

    t1 = threading.Thread(target=escribir_log, args=("Hilo-1",))
    t2 = threading.Thread(target=escribir_log, args=("Hilo-2",))
    t3 = threading.Thread(target=escribir_log, args=("Hilo-3",))

    t1.start()
    t2.start()
    t3.start()

    t1.join()
    t2.join()
    t3.join()

    with open("log.txt", "r") as f:
        print(f.read())  # Deben salir 15 líneas numeradas del 1 al 15