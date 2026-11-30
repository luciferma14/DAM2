# =====================================================================
# EJERCICIO 5 - Suma de 1 a 1.000.000 en 4 partes con ThreadPoolExecutor
# =====================================================================
# QUÉ PIDE: dividir la lista 1..1.000.000 en 4 partes; cada hilo suma su
#           parte (suma parcial) y la devuelve. Main suma los parciales.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - ThreadPoolExecutor ........................ apartado 7,   diap. 35-36
#   - submit() + Future + as_completed() ........ apartado 7.2, diap. 38
#   - map() (alternativa) ....................... apartado 7.1, diap. 37
#   (Es la misma estructura que el Ejercicio 4)
#
# REVISIÓN: ✅ Correcto. Resultado = 500000500000.
# =====================================================================
import concurrent.futures


# Tarea de cada hilo: suma los elementos de lista[inicio:fin].
# OJO: range(inicio, fin) NO incluye "fin", por eso los rangos encajan:
# 0-250000, 250000-500000... sin repetir ni dejar ningún elemento.
def suma_parcial(lista, inicio, fin):
    total = 0
    for i in range(inicio, fin):
        total = total + lista[i]
    return total  # El Future guardará este valor


if __name__ == "__main__":
    # Lista con los números del 1 al 1.000.000 (1000001 porque el final no entra)
    numeros = []
    for i in range(1, 1000001):
        numeros.append(i)

    future_list = []  # Futures devueltos por submit()
    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as executor:
        # 4 partes de 250.000 elementos cada una (índices de la lista)
        future_list.append(executor.submit(suma_parcial, numeros, 0, 250000))
        future_list.append(executor.submit(suma_parcial, numeros, 250000, 500000))
        future_list.append(executor.submit(suma_parcial, numeros, 500000, 750000))
        future_list.append(executor.submit(suma_parcial, numeros, 750000, 1000000))

        # El hilo principal suma los 4 resultados parciales
        total = 0
        for future in concurrent.futures.as_completed(future_list):
            total = total + future.result()

    print("Suma total:", total)  # Debe salir 500000500000