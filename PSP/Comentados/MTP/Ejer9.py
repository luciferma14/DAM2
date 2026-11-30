# =====================================================================
# EJERCICIO 9 - 5 hilos, recurso compartido (impresora) con Semaphore(2)
# =====================================================================
# QUÉ PIDE: 5 hilos quieren usar un recurso, pero solo 2 a la vez. Cada
#           uso dura 3 segundos. Controlar con un semáforo inicializado a 2.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Semaphore (contador, acquire, release) ..... apartado 8.5, diap. 62
#   - Semaphore con acquire/release manual ....... apartado 8.5, diap. 63-64
#   - Semaphore con "with" (como este código) .... apartado 8.5, diap. 65-66
#
# REVISIÓN: ✅ Correcto. Entran 2 hilos, los otros 3 esperan; tarda ~9 s
#           en total (3 tandas: 2 + 2 + 1).
# =====================================================================
import threading
import time

# Semaphore(2): contador interno = 2 -> máximo 2 hilos dentro a la vez.
# Si el contador es 0, el siguiente hilo se bloquea (diap. 62).
semaforo = threading.Semaphore(2)


def usar_impresora(id):
    print(f"[Hilo {id}] esperando turno...")
    # "with semaforo": acquire() al entrar (contador -1) y release() al
    # salir (contador +1), automático (diap. 65).
    with semaforo:
        print(f"[Hilo {id}] USA la impresora")
        time.sleep(3)  # Simula el uso durante 3 segundos
        print(f"[Hilo {id}] termina de usarla")


if __name__ == "__main__":
    hilos = []
    for i in range(1, 6):  # 5 hilos
        t = threading.Thread(target=usar_impresora, args=(i,))
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Todos han terminado.")