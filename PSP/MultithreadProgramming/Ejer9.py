import threading
import time

semaforo = threading.Semaphore(2)  # Máximo 2 hilos a la vez


def usar_impresora(id):
    print(f"[Hilo {id}] esperando turno...")
    with semaforo:
        print(f"[Hilo {id}] USA la impresora")
        time.sleep(3)
        print(f"[Hilo {id}] termina de usarla")


if __name__ == "__main__":
    hilos = []
    for i in range(1, 6):
        t = threading.Thread(target=usar_impresora, args=(i,))
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Todos han terminado.")