import threading
import time

database = "Datos iniciales"
db_lock = threading.Lock()  # Exclusión mutua para el escritor
counter_lock = threading.Lock()  # Protege readers_count
readers_count = 0


def reader(id):
    global readers_count
    with counter_lock:
        readers_count = readers_count + 1
        if readers_count == 1:
            db_lock.acquire()  # El primer lector bloquea a los escritores

    print(f"[Lector {id}] Leyendo: {database} (lectores: {readers_count})")
    time.sleep(1)

    with counter_lock:
        readers_count = readers_count - 1
        if readers_count == 0:
            db_lock.release()  # El último lector deja pasar al escritor
    print(f"[Lector {id}] Ha terminado de leer.")


def writer(id):
    global database
    print(f"  [Escritor {id}] Intentando escribir...")
    with db_lock:
        print(f"  [Escritor {id}] Escribiendo...")
        database = f"Datos modificados por el escritor {id}"
        time.sleep(2)
        print(f"  [Escritor {id}] Ha terminado de escribir.")


if __name__ == "__main__":
    threads = []

    for i in range(1, 4):  # 3 lectores
        threads.append(threading.Thread(target=reader, args=(i,)))

    threads.append(threading.Thread(target=writer, args=(1,)))  # 1 escritor

    for i in range(4, 6):  # 2 lectores tardíos
        threads.append(threading.Thread(target=reader, args=(i,)))

    for i in range(4):  # Arranca los 3 lectores y el escritor
        threads[i].start()

    time.sleep(2)  # Los lectores 4 y 5 llegan tarde
    threads[4].start()
    threads[5].start()

    for t in threads:
        t.join()

    print("--- Todos han terminado ---")
    print("Estado final:", database)