# =====================================================================
# EJERCICIO 7 - Carrera de 5 hilos con Lock + Event
# =====================================================================
# QUÉ PIDE: 5 hilos avanzan entre 1 y 10 pasos por turno, con pausa corta.
#           El primero en llegar a 100 gana: un lock para que solo UNO sea
#           declarado ganador y un event para que el resto pare.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Lock con "with" ............................ apartado 8.1, diap. 45-46
#   - Event (set, is_set, wait, clear) ........... apartado 8.3, diap. 52-55
#   - Variable global + Event (avisar al resto) .. apartado 9.2, diap. 74-75
#
# REVISIÓN: ✅ Correcto. El lock evita dos ganadores si dos llegan a 100 a
#           la vez; el event.set() hace que los demás salgan del while.
#           (Detalle: un corredor puede dar un paso más después de que
#           alguien gane, porque comprueba el event al empezar cada vuelta.
#           Es normal y válido.)
# =====================================================================
import threading
import time
import random

lock = threading.Lock()                  # Para decidir UN solo ganador
carrera_terminada = threading.Event()    # "Bandera": False = sigue la carrera
ganador = None                           # Global: nombre del ganador


def corredor(nombre):
    global ganador   # Vamos a asignar a "ganador" dentro de la función
    posicion = 0     # Variable LOCAL de cada hilo (cada uno la suya)

    # is_set() devuelve True si alguien ya llamó a set() (diap. 52)
    while not carrera_terminada.is_set():
        # Avanza un número aleatorio de pasos entre 1 y 10
        posicion = posicion + random.randint(1, 10)
        print(f"[{nombre}] va por el paso {posicion}")
        time.sleep(0.1)  # Pausa corta entre turnos

        if posicion >= 100:
            with lock:  # Solo un hilo a la vez comprueba/asigna el ganador
                # Doble comprobación: solo el PRIMERO en entrar se declara ganador
                if ganador is None:
                    ganador = nombre
                    print(f"*** {nombre} GANA LA CARRERA ***")
                    # set() levanta la bandera: el resto sale del while (diap. 52)
                    carrera_terminada.set()
            break  # Este corredor ya terminó


if __name__ == "__main__":
    hilos = []
    for i in range(1, 6):  # 5 corredores
        t = threading.Thread(target=corredor, args=(f"Corredor-{i}",))
        hilos.append(t)
        t.start()

    # main espera a que terminen todos
    for t in hilos:
        t.join()

    print("Ganador:", ganador)