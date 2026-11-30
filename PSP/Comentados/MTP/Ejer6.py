# =====================================================================
# EJERCICIO 6 - 3 hilos escribiendo en el mismo fichero (log.txt) con Lock
# =====================================================================
# QUÉ PIDE: 3 hilos escriben 5 mensajes cada uno en log.txt con un lock
#           (para que no se mezclen), con pausa aleatoria, un contador
#           global de línea y, al final, leer e imprimir el fichero.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Lock con "with" ............................ apartado 8.1, diap. 45-46
#   - Variable global + "global" + Lock .......... apartado 9.1, diap. 72-73
#   - Cuándo usar Lock (exclusión mutua) ......... apartado 8,   diap. 40
#   - join() para esperar a todos ................ apartado 4.1, diap. 15
#   (Abrir/escribir ficheros y random no están en las diapositivas: es Python básico)
#
# REVISIÓN: ✅ Correcto. Salen 15 líneas numeradas del 1 al 15.
#           La pausa (sleep) está FUERA del lock, que es lo correcto: así un
#           hilo no bloquea a los demás mientras "trabaja".
# =====================================================================
import threading
import time
import random

lock = threading.Lock()   # Un único lock compartido por los 3 hilos
contador_lineas = 0       # Contador global: numera cada línea del log


def escribir_log(nombre):
    global contador_lineas  # Necesario porque modificamos la variable (diap. 42)
    for i in range(1, 6):   # 5 mensajes por hilo
        # Pausa aleatoria entre 0 y 1 s para simular trabajo (fuera del lock)
        time.sleep(random.random())
        with lock:  # SECCIÓN CRÍTICA: solo un hilo escribe a la vez
            contador_lineas = contador_lineas + 1  # Nº de línea único entre todos los hilos
            # "a" = append: añade al final sin borrar lo anterior
            with open("log.txt", "a") as f:
                f.write(f"{contador_lineas} [{nombre}] Mensaje {i}\n")


if __name__ == "__main__":
    # Vacía el fichero antes de empezar ("w" lo borra y lo deja vacío)
    open("log.txt", "w").close()

    t1 = threading.Thread(target=escribir_log, args=("Hilo-1",))
    t2 = threading.Thread(target=escribir_log, args=("Hilo-2",))
    t3 = threading.Thread(target=escribir_log, args=("Hilo-3",))

    t1.start()
    t2.start()
    t3.start()

    # Hay que esperar a que acaben ANTES de leer el fichero
    t1.join()
    t2.join()
    t3.join()

    # Lee e imprime el log para comprobar que están las 15 líneas
    with open("log.txt", "r") as f:
        print(f.read())