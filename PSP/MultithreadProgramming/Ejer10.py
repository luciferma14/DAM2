import threading
import time

barrera = threading.Barrier(4)


def trabajador(id, tiempo):
    print(f"[Hilo {id}] Fase 1 ({tiempo}s)...")
    time.sleep(tiempo)
    print(f"[Hilo {id}] Fase 1 terminada, espera en la barrera.")

    llegada = barrera.wait()  # Nadie pasa hasta que lleguen los 4

    if llegada == 0:  # Solo uno imprime el resumen
        print(f"\n[Hilo {id}] RESUMEN: los 4 hilos han terminado la fase 1.\n")
    print(f"[Hilo {id}] Fase 2 empieza.")


if __name__ == "__main__":
    hilos = []
    for i in range(4):
        t = threading.Thread(target=trabajador, args=(i, i + 1))
        hilos.append(t)
        t.start()

    for t in hilos:
        t.join()

    print("Programa finalizado.")