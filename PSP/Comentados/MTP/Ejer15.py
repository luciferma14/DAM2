# =====================================================================
# EJERCICIO 15 - Almacenamiento local de hilo: threading.local()
# =====================================================================
# QUÉ PIDE: 3 hilos guardan su propio número en un objeto threading.local(),
#           esperan un tiempo aleatorio e imprimen el valor guardado.
#           Comprobar que cada uno recupera el SUYO y nadie lo sobrescribe.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Thread Local Storage (TLS) ................ apartado 5.3, diap. 28-30
#     (el código de la diap. 29-30 es casi idéntico a este ejercicio)
#   - current_thread().name ..................... apartado 5,   diap. 21
#
# REVISIÓN: ✅ Correcto. Aunque "local_data" es una variable GLOBAL, cada
#           hilo ve su propia copia de sus atributos, por eso no se pisan
#           y no hace falta ningún Lock.
# =====================================================================
import threading
import time
import random

# Objeto global: se comporta como una variable global, pero cada hilo tiene
# sus propios atributos privados dentro de él (diap. 28).
local_data = threading.local()


def tarea(numero):
    name = threading.current_thread().name

    # Guarda el valor EN LA COPIA de este hilo (atributo creado dinámicamente)
    local_data.mi_numero = numero
    print(f"[{name}] guardé mi número: {local_data.mi_numero}")

    # Espera aleatoria: da tiempo a que los otros hilos guarden SU valor
    time.sleep(random.random())

    # Recupera el valor: sigue siendo el suyo, no el de otro hilo
    valor = local_data.mi_numero
    print(f"[{name}] recupero: {valor}")

    # Verificación de aislamiento (como en la diap. 30)
    if valor == numero:
        print(f"[{name}] Correcto, mi valor no ha sido sobrescrito.")
    else:
        print(f"[{name}] ERROR, otro hilo cambió mi valor.")


if __name__ == "__main__":
    hilos = []
    for i in range(1, 4):
        # Cada hilo guarda un número distinto: 10, 20 y 30
        t = threading.Thread(target=tarea, args=(i * 10,), name=f"Hilo-{i}")
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Main: todos los hilos han terminado.")