# =====================================================================
# EJERCICIO 1 - start() vs run(), join() y active_count()
# =====================================================================
# QUÉ PIDE: lanzar 3 hilos con start() (cada uno con sleep() distinto),
#           esperar con join(), repetir con run(), comparar los tiempos
#           e imprimir el nº de hilos activos con active_count().
#
# DÓNDE BUSCARLO EN LA TEORÍA (PDF "Multithread programming"):
#   - Lista de métodos (start, run, join...) ..... apartado 4,   diap. 13
#   - start() + join() (concurrente) .............. apartado 4.1, diap. 14-16
#   - run() (secuencial, SIN hilo nuevo) ........... apartado 4.2, diap. 17-19
#   - active_count() ............................... apartado 5,   diap. 21
#
# REVISIÓN: ✅ Correcto. Solo había un fallo: el último print decía
#           "con start" cuando era la versión con run() (ya corregido).
# =====================================================================
import threading
import time


# Función que ejecutarán los hilos (igual que my_message de la diap. 14).
# Imprime una frase "times" veces con 1 segundo de pausa (sleep).
def funcion(frase, times):
    for _ in range(times):
        print(frase)
        time.sleep(1)


# Punto de entrada del programa (diap. 15)
if __name__ == "__main__":
    # ---------- PARTE 1: con start() ----------
    # Thread(target=..., args=(...)): crea el hilo (estado NEW, diap. 10).
    # Cada hilo tarda distinto: 3, 5 y 7 segundos (distinto timeout).
    t1 = threading.Thread(target=funcion, args=("Hilo 1", 3))
    t2 = threading.Thread(target=funcion, args=("Hilo 2", 5))
    t3 = threading.Thread(target=funcion, args=("Hilo 3", 7))

    start_time = time.time()  # Guardamos el instante inicial para medir

    # start() crea un hilo nuevo y ejecuta run() en él: los 3 van A LA VEZ
    t1.start()
    t2.start()
    t3.start()

    # active_count() = nº de hilos activos. Serán 4: main + los 3 hilos
    print("Hilos activos: ", threading.active_count())

    # join(): el hilo principal espera a que termine cada hilo
    t1.join()
    t2.join()
    t3.join()

    # Tarda ~7 s (lo que tarda el hilo más lento, porque van en paralelo)
    tiempo_start = time.time() - start_time

    print("Programa finalizado con start, tiempo total: ", tiempo_start)

    # ---------- PARTE 2: con run() ----------
    # Hay que crear hilos NUEVOS: un hilo no se puede arrancar dos veces
    t4 = threading.Thread(target=funcion, args=("Hilo 1", 3))
    t5 = threading.Thread(target=funcion, args=("Hilo 2", 5))
    t6 = threading.Thread(target=funcion, args=("Hilo 3", 7))

    start_time = time.time()

    # run() NO crea un hilo: ejecuta la función en el hilo principal,
    # uno detrás de otro y bloqueándolo (no hay concurrencia). Por eso no
    # hace falta join().
    t4.run()
    t5.run()
    t6.run()

    # Tarda ~15 s (3 + 5 + 7, se suman porque van en secuencia)
    tiempo_run = time.time() - start_time

    # Aquí solo queda 1 hilo activo (main), porque run() no creó ninguno
    print("Hilos activos: ", threading.active_count())

    print("Programa finalizado con run, tiempo total: ", tiempo_run)  # CORREGIDO (decía "start")

    # Comparación: run() tarda unos 8 s más que start()
    print("Diferencia entre los dos tiempos: ", tiempo_run - tiempo_start)