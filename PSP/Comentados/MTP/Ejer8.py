# =====================================================================
# EJERCICIO 8 - 2 productores + 1 consumidor con Queue(maxsize=5)
# =====================================================================
# QUÉ PIDE: 2 productores generan 10 items cada uno; un consumidor procesa
#           los 20. La cola tiene capacidad máxima de 5 elementos.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Queue (put, get, task_done, join, maxsize) . apartado 9.3, diap. 76-79
#     (el ejemplo de la diap. 77 usa también maxsize=5)
#   - Problema Productor-Consumidor .............. apartado 10,  diap. 81
#
# REVISIÓN: ✅ Correcto. 2 x 10 = 20, y el consumidor hace range(20).
#           Los productores se bloquean si la cola está llena (5) y el
#           consumidor se bloquea si está vacía.
# =====================================================================
import threading
import queue
import time

# Cola con capacidad máxima 5: si está llena, put() BLOQUEA al productor
cola = queue.Queue(maxsize=5)


def productor(id):
    for i in range(1, 11):          # 10 items por productor
        item = f"P{id}-{i}"         # Ej.: "P1-3" = 3er item del productor 1
        cola.put(item)              # Se bloquea si la cola está llena (diap. 76)
        # qsize() = nº de elementos que hay ahora en la cola
        print(f"[Productor {id}] puso {item} (en cola: {cola.qsize()}/5)")
        time.sleep(0.1)             # Tiempo de "fabricación"


def consumidor():
    for _ in range(20):             # 2 productores x 10 items = 20
        item = cola.get()           # Se bloquea si la cola está vacía (diap. 76)
        print(f"[Consumidor] procesa {item}")
        time.sleep(0.3)             # Procesar es más lento que producir -> la cola se llena
        cola.task_done()            # Avisa de que ese item ya está procesado (diap. 76)


if __name__ == "__main__":
    # args=(1,) : tupla de un solo elemento (la coma es obligatoria)
    tp1 = threading.Thread(target=productor, args=(1,))
    tp2 = threading.Thread(target=productor, args=(2,))
    tc = threading.Thread(target=consumidor)

    tp1.start()
    tp2.start()
    tc.start()

    tp1.join()
    tp2.join()
    tc.join()

    print("Procesados los 20 items.")