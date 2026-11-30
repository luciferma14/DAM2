# =====================================================================
# EJERCICIO 3 - Contador global compartido protegido con Lock
# =====================================================================
# QUÉ PIDE: 2 hilos incrementan 5 veces cada uno un contador global
#           usando un lock. Mostrar el valor final (debe ser 10).
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Lock (acquire, release, with lock) ......... apartado 8.1, diap. 41
#   - Lock con "with" (la forma recomendada) ..... apartado 8.1, diap. 45-46
#   - Por qué hace falta "global" ................ apartado 8.1, diap. 42 y 45
#   - Contador global + Lock (ejemplo casi igual)  apartado 9.1, diap. 72-73
#
# REVISIÓN: ✅ Correcto. Resultado final = 10.
# =====================================================================
import time
import threading

cont = 0                  # Variable global COMPARTIDA por los dos hilos
lock = threading.Lock()   # Lock global: garantiza exclusión mutua (diap. 41)


def incremental():
    # "global" es obligatorio porque MODIFICAMOS cont dentro de la función;
    # si no, Python lo trataría como variable local (diap. 42).
    # lock NO necesita global porque solo lo usamos, no lo reasignamos.
    global cont
    nombre = threading.current_thread().name  # Nombre del hilo (diap. 21)
    for _ in range(5):
        # "with lock": hace acquire() al entrar y release() al salir,
        # incluso si hay error (diap. 41 y 45). Es la forma recomendada.
        with lock:
            # SECCIÓN CRÍTICA: solo un hilo a la vez puede estar aquí
            temp = cont          # Lee el valor
            time.sleep(0.5)      # Simula trabajo: sin lock aquí habría condición de carrera
            cont = temp + 1      # Escribe el valor +1
            print(f"{nombre} incrementa el contador a {cont}")


if __name__ == "__main__":
    t1 = threading.Thread(target=incremental, name="Hilo 1")
    t2 = threading.Thread(target=incremental, name="Hilo 2")

    t1.start()
    t2.start()

    t1.join()
    t2.join()

    # 2 hilos x 5 incrementos = 10
    print("Valor final del contador: ", cont)