import threading
import time


class Worker(threading.Thread):
    def __init__(self, nombre, tareas):
        super().__init__()
        self.name = nombre
        self.tareas = tareas

    def run(self):
        for i in range(1, self.tareas + 1):
            print(f"[{self.name}] tarea {i} de {self.tareas}")
            time.sleep(1)
        print(f"[{self.name}] terminado.")


def monitor(intervalo, prefijo="[Monitor]", **dict_args):
    # intervalo llega por args; prefijo y dict_args llegan por kwargs
    while True:
        time.sleep(intervalo)
        print(f"{prefijo} hilos vivos: {threading.enumerate()}")


if __name__ == "__main__":
    w1 = Worker("Worker-1", 2)
    w2 = Worker("Worker-2", 3)
    w3 = Worker("Worker-3", 4)

    mon = threading.Thread(
        target=monitor,
        args=(0.5,),
        kwargs={"prefijo": "[Monitor]"},
    )
    mon.daemon = True  # Antes de start(): se corta al acabar el programa

    mon.start()
    w1.start()
    w2.start()
    w3.start()

    w1.join()
    w2.join()
    w3.join()

    print("Main termina. El monitor daemon se cierra solo.")