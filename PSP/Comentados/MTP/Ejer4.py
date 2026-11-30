# =====================================================================
# EJERCICIO 4 - Factorial de 20 con ThreadPoolExecutor
# =====================================================================
# QUÉ PIDE: dividir 20! en rangos de multiplicación; cada hilo calcula
#           el producto parcial de su rango y lo DEVUELVE (pool). El hilo
#           principal combina los resultados.
#
# DÓNDE BUSCARLO EN LA TEORÍA:
#   - ThreadPoolExecutor (qué es, max_workers) ... apartado 7,   diap. 35-36
#   - submit() + Future + as_completed() ......... apartado 7.2, diap. 38
#   - map() (alternativa a submit) ............... apartado 7.1, diap. 37
#
# REVISIÓN: ✅ Correcto. 20! = 2432902008176640000.
# =====================================================================
import concurrent.futures
import threading


# Tarea que ejecuta cada hilo: multiplica todos los números de inicio a fin.
# Devuelve (return) el resultado: así lo recoge el Future (diap. 35).
def producto_parcial(inicio, fin):
    name = threading.current_thread().name
    resultado = 1
    for i in range(inicio, fin + 1):  # fin + 1 porque range NO incluye el último
        resultado = resultado * i
    print(f"[{name}] producto de {inicio} a {fin}: {resultado}")
    return resultado


if __name__ == "__main__":
    future_list = []  # Aquí guardamos los Future que devuelve submit() (diap. 38)

    # "with" crea el pool y lo cierra solo al terminar (espera a las tareas).
    # max_workers=4: máximo 4 hilos a la vez (diap. 36: "Control").
    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as executor:
        # submit(función, arg1, arg2...) envía UNA tarea al pool y devuelve un
        # Future (resultado "futuro", se obtiene luego con .result()).
        # 4 rangos que cubren 1..20: 1-5, 6-10, 11-15, 16-20
        future_list.append(executor.submit(producto_parcial, 1, 5))
        future_list.append(executor.submit(producto_parcial, 6, 10))
        future_list.append(executor.submit(producto_parcial, 11, 15))
        future_list.append(executor.submit(producto_parcial, 16, 20))

        # El hilo principal combina los resultados según van terminando.
        # as_completed() devuelve los Future en orden de finalización (diap. 38).
        factorial = 1
        for future in concurrent.futures.as_completed(future_list):
            # result() devuelve lo que retornó la tarea (bloquea si no ha acabado)
            factorial = factorial * future.result()

    print(f"20! = {factorial}")