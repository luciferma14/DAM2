import threading
import time

condition = threading.Condition()
lista = []


def esperar_lista():
    with condition:
        while len(lista) < 5:
            print(f"[Espera] la lista tiene {len(lista)} elementos, espero...")
            condition.wait()  # Libera el lock y espera el notify
        print(f"[Espera] ¡Condición cumplida! Lista: {lista}")


def añadir_elementos():
    for i in range(1, 6):
        time.sleep(1)
        with condition:
            lista.append(i)
            print(f"[Añade] añadido {i}")
            condition.notify()  # Despierta al hilo que espera


if __name__ == "__main__":
    t1 = threading.Thread(target=esperar_lista)
    t2 = threading.Thread(target=añadir_elementos)

    t1.start()
    t2.start()

    t1.join()
    t2.join()