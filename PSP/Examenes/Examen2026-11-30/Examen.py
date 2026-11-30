from traceback import print_list
import random
import threading
import queue
import time

# Cola con capacidad máxima 5: si está llena, put() BLOQUEA al productor
cola = queue.Queue(maxsize=5)
lock = threading.Lock() 

def prodPanadero():
    for i in range(3, 9):  
        panes = 0       
        panes += random.randint(3, 9)
        print(f"[PANADERO] Empiezo a hornear panes. Hoy haré {panes} panes.")
        pan = 0
        for j in range(panes):
            pan += 1
            pn = f"Pan caliente #{pan}"
            cola.put(pn)              # Se bloquea si la cola está llena (diap. 76)
            print(f"[PANADERO] Dejo en la cesta: {pn} {cola.qsize()}/5)")
            time.sleep(random.uniform(0, 2))             # Tiempo de "fabricación"

def prodPastelero():
    for i in range(4, 10): 
        pasteles = 0       
        pasteles += random.randint(4, 10)
        print(f"[PASTELERO] Empiezo a hornear pasteles. Hoy haré {pasteles} pasteles.")
        pastel = 0
        for j in range(pasteles):
            pastel += 1
            pstel = f"Tarta fría #{pastel}"
            cola.put(pstel)              # Se bloquea si la cola está llena (diap. 76)
            print(f"[PASTELERO] Dejo en la cesta: {pstel} {cola.qsize()}/5)")
            time.sleep(random.uniform(0, 2))   

def cliente():
    for i in range(1, 4):
        with lock:
            lleva = cola.get()           # Se bloquea si la cola está vacía (diap. 76)
            #print(f"{list(cola.queue)}")
            time.sleep(random.uniform(2, 3))
            print(f"[CLIENTE {i}] compra {lleva}")
            cola.task_done()            # Avisa de que ese item ya está procesado (diap. 76)

if __name__ == "__main__":
    
    tpn = threading.Thread(target=prodPanadero)
    tps = threading.Thread(target=prodPastelero)
    tc1 = threading.Thread(target=cliente)
    tc2 = threading.Thread(target=cliente)
    tc3 = threading.Thread(target=cliente)

    tpn.start()
    tps.start()
    tc1.start()
    tc2.start()
    tc3.start()

    tps.join()
    tpn.join()
    tc1.join()
    tc2.join()
    tc3.join()

    print("Programa finalizado.")