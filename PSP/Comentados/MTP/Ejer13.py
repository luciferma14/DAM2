# =====================================================================
# EJERCICIO 13 - Problema Lectores-Escritor (Reader-Writer)
# =====================================================================
# QUÉ PIDE: 3 lectores + 1 escritor sobre una "base de datos" compartida y
#           2 lectores que llegan tarde. Varios lectores a la vez, pero el
#           escritor necesita acceso exclusivo. Usar db_lock, counter_lock
#           y una variable global readers_count.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Características (lectores, escritores, prioridad)  apartado 11, diap. 83
#   - Recursos necesarios (db_lock, counter_lock,
#     readers_count, el último lector libera) ........... apartado 11, diap. 84
#   - Código: variables globales ........................ diap. 85
#   - Código: reader() .................................. diap. 86
#   - Código: writer() .................................. diap. 87
#   - Código: main (crear hilos, lectores tardíos) ...... diap. 88-89
#   - Lock con "with" ................................... apartado 8.1, diap. 45
#
# REVISIÓN: ✅ Correcto. Es la misma solución que la de la teoría.
#   - El PRIMER lector bloquea el db_lock (así el escritor no entra).
#   - El ÚLTIMO lector lo libera (así el escritor puede entrar).
#   - Los lectores tardíos esperan si el escritor está escribiendo.
# =====================================================================
import threading
import time

database = "Datos iniciales"             # Recurso compartido
db_lock = threading.Lock()               # Exclusión mutua para el ESCRITOR (y para el grupo de lectores)
counter_lock = threading.Lock()          # Protege la variable readers_count
readers_count = 0                        # Nº de lectores leyendo ahora mismo


def reader(id):
    global readers_count  # Vamos a modificar readers_count
    # --- ENTRADA: actualizar el contador de lectores con exclusión mutua ---
    with counter_lock:
        readers_count = readers_count + 1
        if readers_count == 1:
            # El primer lector cierra la puerta a los escritores
            db_lock.acquire()

    # --- LECTURA: varios lectores pueden estar aquí a la vez ---
    print(f"[Lector {id}] Leyendo: {database} (lectores: {readers_count})")
    time.sleep(1)

    # --- SALIDA: actualizar el contador ---
    with counter_lock:
        readers_count = readers_count - 1
        if readers_count == 0:
            # El último lector abre la puerta al escritor
            db_lock.release()
    print(f"[Lector {id}] Ha terminado de leer.")


def writer(id):
    global database  # Vamos a modificar la base de datos
    print(f"  [Escritor {id}] Intentando escribir...")
    # El escritor necesita acceso EXCLUSIVO: espera a que no haya lectores
    with db_lock:
        print(f"  [Escritor {id}] Escribiendo...")
        database = f"Datos modificados por el escritor {id}"
        time.sleep(2)  # Escribir es lento
        print(f"  [Escritor {id}] Ha terminado de escribir.")


if __name__ == "__main__":
    threads = []

    for i in range(1, 4):  # Lectores 1, 2 y 3
        threads.append(threading.Thread(target=reader, args=(i,)))

    threads.append(threading.Thread(target=writer, args=(1,)))  # Escritor 1 (posición 3 de la lista)

    for i in range(4, 6):  # Lectores 4 y 5: los que llegarán tarde (posiciones 4 y 5)
        threads.append(threading.Thread(target=reader, args=(i,)))

    # Arranca los 3 primeros lectores y el escritor (posiciones 0 a 3)
    for i in range(4):
        threads[i].start()

    time.sleep(2)  # Pausa: los lectores 4 y 5 llegan tarde
    threads[4].start()
    threads[5].start()

    for t in threads:
        t.join()

    print("--- Todos han terminado ---")
    print("Estado final:", database)