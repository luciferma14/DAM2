import concurrent.futures


def suma_parcial(lista, inicio, fin):
    total = 0
    for i in range(inicio, fin):  # fin no se incluye
        total = total + lista[i]
    return total


if __name__ == "__main__":
    numeros = []
    for i in range(1, 1000001):
        numeros.append(i)

    future_list = []
    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as executor:
        future_list.append(executor.submit(suma_parcial, numeros, 0, 250000))
        future_list.append(executor.submit(suma_parcial, numeros, 250000, 500000))
        future_list.append(executor.submit(suma_parcial, numeros, 500000, 750000))
        future_list.append(executor.submit(suma_parcial, numeros, 750000, 1000000))

        total = 0
        for future in concurrent.futures.as_completed(future_list):
            total = total + future.result()

    print("Suma total:", total)  # 500000500000