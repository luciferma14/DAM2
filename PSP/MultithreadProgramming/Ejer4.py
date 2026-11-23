import concurrent.futures
import threading


def producto_parcial(inicio, fin):
    name = threading.current_thread().name
    resultado = 1
    for i in range(inicio, fin + 1):  # fin + 1 para incluir el último número
        resultado = resultado * i
    print(f"[{name}] producto de {inicio} a {fin}: {resultado}")
    return resultado


if __name__ == "__main__":
    future_list = []  # Lista para guardar los Future que devuelve submit()

    # Pool con 4 hilos, uno por cada rango
    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as executor:
        # Enviamos cada rango con submit() y guardamos su Future
        future_list.append(executor.submit(producto_parcial, 1, 5))
        future_list.append(executor.submit(producto_parcial, 6, 10))
        future_list.append(executor.submit(producto_parcial, 11, 15))
        future_list.append(executor.submit(producto_parcial, 16, 20))

        # El hilo principal combina los resultados según van terminando
        factorial = 1
        for future in concurrent.futures.as_completed(future_list):
            factorial = factorial * future.result()

    print(f"20! = {factorial}")