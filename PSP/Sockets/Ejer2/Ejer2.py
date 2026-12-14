HOST = '127.0.0.1'
PORT = 7000
NUM_JUGADORES = 3
FICHERO_OBJETOS = "objetos.txt"

MARCA_TURNO = "Tu turno"
MARCA_FIN = "Fin"

def cargar_objetos():
    "Lee el fichero de objectos (formato: nombre:precio) y devuelve una lista de tuplas"
    objetos = []
    with open(FICHERO_OBJETOS, encoding="utf-8") as fichero:
        for linea in fichero:
            linea = linea.strip()
            if linea:
                nombre, precio = linea.split(";")
                objetos.append((nombre, float(precio)))
    return objetos