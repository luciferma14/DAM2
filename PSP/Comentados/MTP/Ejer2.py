# =====================================================================
# EJERCICIO 2 - Productor / Consumidor con Queue
# =====================================================================
# QUÉ PIDE: un hilo productor genera 5 números y un hilo consumidor
#           los procesa usando una Queue.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Queue (put, get, bloqueo si vacía) ........ apartado 9.3, diap. 76-79
#   - Problema Productor-Consumidor ............. apartado 10,  diap. 81
#   - Crear hilos con start() y join() .......... apartado 4.1, diap. 14-15
#
# REVISIÓN: ✅ Correcto. La Queue ya es thread-safe (no hace falta Lock).
# =====================================================================
import threading
import time
import queue

# Cola FIFO compartida entre los dos hilos (diap. 76).
# Sin maxsize = sin límite de tamaño.
cola = queue.Queue()


def productor():
    # Genera los números del 1 al 5
    for i in range(1, 6):
        print("Productor genera el número ", i)
        cola.put(i)       # put(): mete el elemento en la cola
        time.sleep(1)     # Simula el tiempo que cuesta fabricarlo


def consumidor():
    # Sabemos que habrá exactamente 5 números, por eso range(5)
    for _ in range(5):
        # get(): saca un elemento; si la cola está vacía, el hilo se BLOQUEA
        # hasta que el productor ponga algo (diap. 76)
        numero = cola.get()
        print(f"Consumidor procesa el numero {numero}. Resultado: {numero * 2}")


if __name__ == "__main__":
    tp = threading.Thread(target=productor)
    tc = threading.Thread(target=consumidor)

    tp.start()
    tc.start()

    # join(): main espera a que terminen los dos
    tp.join()
    tc.join()

    print("Programa finalizado")