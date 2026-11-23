import threading
import time
import random

local_data = threading.local()  # Cada hilo tiene su copia privada


def tarea(numero):
    name = threading.current_thread().name
    local_data.mi_numero = numero
    print(f"[{name}] guardé mi número: {local_data.mi_numero}")

    time.sleep(random.random())  # Espera aleatoria

    valor = local_data.mi_numero
    print(f"[{name}] recupero: {valor}")
    if valor == numero:
        print(f"[{name}] Correcto, mi valor no ha sido sobrescrito.")
    else:
        print(f"[{name}] ERROR, otro hilo cambió mi valor.")


if __name__ == "__main__":
    hilos = []
    for i in range(1, 4):
        t = threading.Thread(target=tarea, args=(i * 10,), name=f"Hilo-{i}")
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Main: todos los hilos han terminado.")