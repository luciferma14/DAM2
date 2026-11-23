import threading
import time

rlock = threading.RLock()


def countdown(n):
    with rlock:  # El mismo hilo puede volver a adquirirlo en cada nivel
        name = threading.current_thread().name
        print(f"[{name}] {n}")
        time.sleep(0.5)
        if n > 1:
            countdown(n - 1)


if __name__ == "__main__":
    t1 = threading.Thread(target=countdown, args=(3,), name="Hilo-A")
    t2 = threading.Thread(target=countdown, args=(5,), name="Hilo-B")

    t1.start()
    t2.start()

    t1.join()
    t2.join()

    print("Fin.")