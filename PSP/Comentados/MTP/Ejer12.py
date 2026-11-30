# =====================================================================
# EJERCICIO 12 - Esperar a que una lista tenga 5 elementos con Condition
# =====================================================================
# QUÉ PIDE: un hilo espera hasta que la lista compartida tenga >= 5
#           elementos; otro hilo añade 1 elemento por segundo. Usar un
#           condition con wait() y notify().
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - Condition (wait, notify, notify_all) ....... apartado 8.4, diap. 56
#   - Condition con acquire/release manual ....... apartado 8.4, diap. 57-59
#   - Condition con "with" (como este código) .... apartado 8.4, diap. 60-61
#
# REVISIÓN: ✅ Correcto. Puntos clave que sí cumple:
#   1) Se usa "with condition" antes de wait() y notify() (hay que tener el lock).
#   2) La espera está dentro de un "while" (no "if"): al despertar se vuelve
#      a comprobar la condición (igual que la diap. 60).
#   3) wait() suelta el lock mientras espera; si no, el otro hilo nunca
#      podría añadir elementos.
# =====================================================================
import threading
import time

condition = threading.Condition()  # Lleva un lock interno incluido (diap. 56)
lista = []                         # Lista compartida (estado que vigila la condition)


def esperar_lista():
    with condition:  # Adquiere el lock interno de la condition
        # while (no if): cuando despierta, vuelve a comprobar la condición
        while len(lista) < 5:
            print(f"[Espera] la lista tiene {len(lista)} elementos, espero...")
            # wait(): SUELTA el lock y bloquea el hilo hasta un notify().
            # Al despertar, re-adquiere el lock solo (diap. 56).
            condition.wait()
        # Si sale del while es que ya hay 5 o más elementos
        print(f"[Espera] ¡Condición cumplida! Lista: {lista}")


def añadir_elementos():
    for i in range(1, 6):
        time.sleep(1)  # Un elemento por segundo (la pausa va FUERA del with)
        with condition:  # Hay que tener el lock para modificar y notificar
            lista.append(i)
            print(f"[Añade] añadido {i}")
            # notify(): despierta al hilo que está en wait() (diap. 56)
            condition.notify()


if __name__ == "__main__":
    t1 = threading.Thread(target=esperar_lista)
    t2 = threading.Thread(target=añadir_elementos)

    t1.start()
    t2.start()

    t1.join()
    t2.join()