# =====================================================================
# EJERCICIO 14 - Clase Worker (hereda de Thread) + monitor daemon
# =====================================================================
# QUÉ PIDE: clase Worker que hereda de Thread, con __init__ (nombre y nº de
#           tareas) y run() (imprime cada tarea con pausa). 3 workers.
#           Un hilo monitor con daemon=True que imprime cada 0.5 s la lista
#           de hilos vivos (enumerate()) y termina solo al acabar el programa.
#           Pasar los datos al monitor con args y kwargs.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Clase que hereda de Thread (__init__ y run) . apartado 6,   diap. 32-33
#   - daemon = True (antes de start()) ............. apartado 5.1, diap. 22-24
#   - args y kwargs (* y **) ....................... apartado 5.2, diap. 25-27
#   - enumerate(), name, current_thread() .......... apartado 5,   diap. 21
#   - join() ....................................... apartado 4.1, diap. 15
#
# REVISIÓN: ✅ Correcto. Puntos clave que cumple:
#   1) super().__init__() dentro de __init__ (diap. 32).
#   2) daemon = True se pone ANTES de start() (diap. 24).
#   3) main solo hace join() de los workers, NO del monitor (es un bucle
#      infinito; al ser daemon se corta solo al terminar main).
# =====================================================================
import threading
import time


class Worker(threading.Thread):
    def __init__(self, nombre, tareas):
        super().__init__()      # Inicializa la clase padre Thread (diap. 32)
        self.name = nombre      # Nombre del hilo
        self.tareas = tareas    # Nº de tareas que hará

    # run() se ejecuta automáticamente cuando se llama a start() (diap. 32)
    def run(self):
        for i in range(1, self.tareas + 1):
            print(f"[{self.name}] tarea {i} de {self.tareas}")
            time.sleep(1)  # Pausa entre tareas
        print(f"[{self.name}] terminado.")


# Función del monitor. Recibe los datos así (diap. 25-27):
#   - intervalo  -> llega por "args"   (parámetro posicional)
#   - prefijo    -> llega por "kwargs" (clave=valor)
#   - **dict_args recoge cualquier otro kwargs extra (aquí no hay ninguno)
def monitor(intervalo, prefijo="[Monitor]", **dict_args):
    while True:  # Bucle infinito: por eso es daemon
        time.sleep(intervalo)
        # enumerate(): lista de todos los hilos vivos (diap. 21)
        print(f"{prefijo} hilos vivos: {threading.enumerate()}")


if __name__ == "__main__":
    w1 = Worker("Worker-1", 2)
    w2 = Worker("Worker-2", 3)
    w3 = Worker("Worker-3", 4)

    # Monitor: args=(0.5,) -> tupla con los argumentos posicionales
    #          kwargs={...} -> diccionario con los argumentos con nombre
    mon = threading.Thread(
        target=monitor,
        args=(0.5,),
        kwargs={"prefijo": "[Monitor]"},
    )
    mon.daemon = True  # DEBE ir antes de start(): se corta al acabar el programa (diap. 22 y 24)

    mon.start()
    w1.start()
    w2.start()
    w3.start()

    # Solo esperamos a los workers (no al monitor, que no termina nunca)
    w1.join()
    w2.join()
    w3.join()

    print("Main termina. El monitor daemon se cierra solo.")