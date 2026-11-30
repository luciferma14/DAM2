# =====================================================================
# EJERCICIO 10 - 4 hilos, fase 1 / fase 2, con Barrier
# =====================================================================
# QUÉ PIDE: 4 hilos hacen una fase 1 de duración distinta. Ninguno empieza
#           la fase 2 hasta que los 4 terminen la fase 1 (Barrier). El hilo
#           para el que wait() devuelve 0 imprime un resumen UNA sola vez.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Barrier (parties, wait, reset, abort) ...... apartado 8.6, diap. 67
#   - Ejemplo completo (wait() devuelve el índice
#     y el "líder" con arrival == 0 hace el extra) apartado 8.6, diap. 68-69
#
# REVISIÓN: ✅ Correcto. Barrier(4) = 4 "parties". El resumen sale una vez
#           (solo el hilo con llegada == 0) y siempre antes de que ese hilo
#           empiece la fase 2.
#           Opcional (viene en la diap. 68): envolver barrera.wait() en un
#           try/except threading.BrokenBarrierError. No es obligatorio aquí.
# =====================================================================
import threading
import time

# Barrera para 4 hilos: se abre cuando los 4 han llamado a wait() (diap. 67)
barrera = threading.Barrier(4)


def trabajador(id, tiempo):
    print(f"[Hilo {id}] Fase 1 ({tiempo}s)...")
    time.sleep(tiempo)  # Fase 1: cada hilo tarda distinto
    print(f"[Hilo {id}] Fase 1 terminada, espera en la barrera.")

    # wait(): el hilo se BLOQUEA aquí hasta que lleguen los 4.
    # Devuelve un número (índice de llegada) distinto para cada hilo (diap. 68).
    llegada = barrera.wait()

    # Solo el hilo con llegada == 0 hace el trabajo extra (se hace UNA vez)
    if llegada == 0:
        print(f"\n[Hilo {id}] RESUMEN: los 4 hilos han terminado la fase 1.\n")

    # A partir de aquí ya pueden pasar todos a la fase 2
    print(f"[Hilo {id}] Fase 2 empieza.")


if __name__ == "__main__":
    hilos = []
    for i in range(4):
        # Tiempos de fase 1 distintos: 1, 2, 3 y 4 segundos
        t = threading.Thread(target=trabajador, args=(i, i + 1))
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Programa finalizado.")