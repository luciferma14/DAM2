import threading
import time
import random

lock = threading.Lock()
carrera_terminada = threading.Event()
ganador = None


def corredor(nombre):
    global ganador
    posicion = 0
    while not carrera_terminada.is_set():  # Se detiene si alguien ya ganó
        posicion = posicion + random.randint(1, 10)
        print(f"[{nombre}] va por el paso {posicion}")
        time.sleep(0.1)
        if posicion >= 100:
            with lock:
                if ganador is None:  # Solo el primero se declara ganador
                    ganador = nombre
                    print(f"*** {nombre} GANA LA CARRERA ***")
                    carrera_terminada.set()  # Avisa al resto
            break


if __name__ == "__main__":
    hilos = []
    for i in range(1, 6):
        t = threading.Thread(target=corredor, args=(f"Corredor-{i}",))
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Ganador:", ganador)