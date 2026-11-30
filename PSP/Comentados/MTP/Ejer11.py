# =====================================================================
# EJERCICIO 11 - Función recursiva countdown(n) con RLock
# =====================================================================
# QUÉ PIDE: función recursiva countdown(n) que imprime de n a 1 y adquiere
#           el MISMO rlock en cada nivel. Lanzar 2 hilos (p. ej. 3 y 5) y
#           comprobar que un hilo no se bloquea a sí mismo mientras el otro
#           espera a que el lock se libere del todo.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - RLock (reentrante, contador interno, RuntimeError)  apartado 8.2, diap. 47
#   - RLock manual (acquire/release + try/finally) ...... apartado 8.2, diap. 48-49
#   - RLock con "with" (como este código) ............... apartado 8.2, diap. 50-51
#   - Por qué un Lock normal se bloquea (deadlock) ...... apartado 8.1, diap. 41
#
# REVISIÓN: ✅ Correcto. Con un Lock normal, el hilo se quedaría colgado
#           (deadlock) al volver a hacer "with" en la llamada recursiva.
#           Con RLock el mismo hilo puede re-adquirirlo; el otro hilo espera
#           hasta que el primero haya soltado TODOS los niveles.
# =====================================================================
import threading
import time

# RLock = lock REENTRANTE: el mismo hilo puede adquirirlo varias veces.
# Lleva un contador interno; solo se libera cuando llega a 0 (diap. 47).
rlock = threading.RLock()


def countdown(n):
    with rlock:  # Cada nivel de la recursión adquiere el mismo rlock (contador +1)
        name = threading.current_thread().name
        print(f"[{name}] {n}")
        time.sleep(0.5)
        if n > 1:
            countdown(n - 1)  # Llamada recursiva: vuelve a hacer "with rlock"
    # Al salir de cada "with" el contador baja 1; con el último nivel queda libre


if __name__ == "__main__":
    t1 = threading.Thread(target=countdown, args=(3,), name="Hilo-A")
    t2 = threading.Thread(target=countdown, args=(5,), name="Hilo-B")

    t1.start()
    t2.start()

    t1.join()
    t2.join()

    # Salida esperada: uno cuenta completo (3,2,1) y luego el otro (5,4,3,2,1),
    # sin mezclarse, porque el rlock no se libera hasta acabar la recursión.
    print("Fin.")