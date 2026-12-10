import java.util.*;
import jakarta.persistence.*;
import java.math.BigDecimal;


public class Main {
    
    static Scanner sc = new Scanner(System.in);
    static EntityManagerFactory emf;
    public static void main(String[] args) throws Exception {

        emf = Persistence.createEntityManagerFactory("PAIPORTEATS_PU");
        
        System.out.println("************************************************");
        System.out.println("************ Welcome to PaiportEats ************");
        System.out.println("************************************************");
        System.out.println("************************************************");
        System.out.println(" TU APLICACIÓN DE GESTIÓN DE COMIDA A DOMICILIO");
        System.out.println("************************************************");
        int opcion;
        do{
            try{
                opcion = mainMenu();
                switch(opcion){
                    case 1:
                        menuPlatos();
                        break;
                    case 2:
                        menuClientes();
                        break;
                    case 3:
                        menuPedidos();
                        break;
                    case 4:
                        menuEstadisticas();
                        break;
                    case 0:
                        System.out.println("¡HASTA PRONTO!");
                        break;
                    default:
                        System.out.println("Lo siento, no te he entendido, introduce una opción válida");
                        break;
                }
            } catch (InputMismatchException e){
                System.out.println("Lo siento, no te he entendido, introduce una opción válida");
                sc.nextLine();
                opcion = -1;
            }
        } while(opcion != 0);
        
        emf.close();
    }

    public static int mainMenu(){
        System.out.println("    ************************");
        System.out.println("    **** MENU PRINCIPAL ****");
        System.out.println("    ************************");
        System.out.println("    1. Gestión de platos");
        System.out.println("    2. Gestión de clientes");
        System.out.println("    3. Gestión de pedidos");
        System.out.println("    4. Consultas y estadísticas");
        System.out.println("    0. Salir");
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    public static void menuPlatos(){
        char accion;
        do{
            System.out.println("\t************************");
            System.out.println("\t**** MENU DE PLATOS ****");
            System.out.println("\t************************");
            System.out.println("\ta. Mostrar ingredientes");
            System.out.println("\tb. Añadir nuevo ingrediente");
            System.out.println("\tc. Mostrar platos");
            System.out.println("\td. Registrar nuevo plato");
            System.out.println("\te. Modificar precio de plato");
            System.out.println("\tf. Cambiar disponibilidad de un plato");
            System.out.println("\tg. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch(accion){
                case 'a':
                    mostrarIngredientes();
                    break;
                case 'b':
                    anadirIngrediente();
                    break;
                case 'c':
                    mostrarPlatos();
                    break;
                case 'd':
                    registrarPlato();
                    break;
                case 'e':
                    modificarPrecioPlato();
                    break;
                case 'f':
                    cambiarDisponibilidadPlato();
                    break;
                case 'g':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'g');
    }

    public static void menuClientes(){
        char accion;
        do{
            System.out.println("\t**************************");
            System.out.println("\t**** MENU DE CLIENTES ****");
            System.out.println("\t**************************");
            System.out.println("\ta. Registrar un cliente");
            System.out.println("\tb. Listar todos los clientes");
            System.out.println("\tc. Eliminar cliente");
            System.out.println("\td. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);

            switch(accion){
                case 'a':
                    registrarCliente();
                    break;
                case 'b':
                    listarClientes();
                    break;
                case 'c':
                    eliminarCliente();
                    break;
                case 'd':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'd');
    }

    public static void menuPedidos(){
        char accion;
        do{
            System.out.println("\t*************************");
            System.out.println("\t**** MENU DE PEDIDOS ****");
            System.out.println("\t*************************");
            System.out.println("\ta. Crear un pedido para un cliente");
            System.out.println("\tb. Listar pedidos");
            System.out.println("\tc. Marcar pedido como entregado");
            System.out.println("\td. Ver el contenido de un pedido");
            System.out.println("\te. Cancelar un pedido");
            System.out.println("\tf. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch(accion){
                case 'a':
                    break;
                case 'b':
                    break;
                case 'c':
                    break;
                case 'd':
                    break;
                case 'e':
                    break;
                case 'f':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'f');
    }

    public static void menuEstadisticas(){
        char accion;
        do{
            System.out.println("\t******************************");
            System.out.println("\t**** MENU DE ESTADISTICAS ****");
            System.out.println("\t******************************");
            System.out.println("\ta. Consultar pedidos realizados por un cliente");
            System.out.println("\tb. Mostrar el plato más vendido");
            System.out.println("\tc. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch(accion){
                case 'a':
                    break;
                case 'b':
                    break;
                case 'c':
                    break;
                case 'd':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'c');
    }


    // Pregunta Si o No y repite hasta que se responda bien
    private static boolean leerSN(String pregunta) {
        while (true) {
            System.out.print(pregunta + " (S|N): ");
            String r = sc.nextLine().trim().toUpperCase();
            if (r.equals("S")) return true;
            if (r.equals("N")) return false;
            System.out.println("Escribe S o N.");
        }
    }


    // Mostrar ingredientes (consulta JPQL, sin transacción porque no modifica nada)

    public static void mostrarIngredientes() {
        EntityManager em = emf.createEntityManager();
        
        try {
            List<Ingrediente> lista = em.createQuery(
                "SELECT i FROM Ingrediente i ORDER BY i.id", Ingrediente.class
            ).getResultList();
            for (Ingrediente i : lista) {
                System.out.println(i.getId() + " - " + i.getNombre()
                        + (i.getEsVegetariano() ? " (V)" : ""));
            }
        } catch (Exception e) {
            System.out.println("Hubo un error inesperado.");
        } finally {
            em.close();
        }
    }


    // Añadir ingrediente (modifica datos, así que va en transacción)

    public static void anadirIngrediente() {
        System.out.print("Nombre del ingrediente: ");
        String nombre = sc.nextLine().trim();
        boolean vegetariano = leerSN("¿Es vegetariano?");

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(new Ingrediente(nombre, vegetariano));
            tx.commit();
            System.out.println("Ingrediente registrado correctamente.");
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.out.println("Hubo un error inesperado.");
        } finally {
            em.close();
        }
    }


    // Mostrar platos

    public static void mostrarPlatos() {
        EntityManager em = emf.createEntityManager();
        try {
            List<Plato> lista = em.createQuery(
                "SELECT p FROM Plato p ORDER BY p.id", Plato.class
            ).getResultList();

            for (Plato p : lista) {
                System.out.println(p.getId() + " - " + p.getNombre() + " - " + p.getPrecio() + "€"
                        + (p.getDisponible() ? "" : " - NO DISPONIBLE -"));
            }

        } catch (Exception e) {
            System.out.println("Hubo un error inesperado.");

        } finally {
            em.close();
        }
    }


    // Registrar platos

    public static void registrarPlato() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();

        System.out.print("Descripción (opcional, Enter para dejarla vacía): ");
        String descripcion = sc.nextLine().trim();
        
        if (descripcion.isEmpty()) descripcion = null;

        System.out.print("Precio: ");
        String precioTxt = sc.nextLine().trim().replace(",", ".");
        boolean disponible = leerSN("¿Disponible para la venta?");

        mostrarIngredientes();

        System.out.print("Ingredientes del plato (ids separados por coma, ej. 1,7,12,5): ");
        String[] ids = sc.nextLine().split(",");

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Plato plato = new Plato(nombre, descripcion, new BigDecimal(precioTxt), disponible);
            for (String idTxt : ids) {
                
                Ingrediente ing = em.find(Ingrediente.class, Integer.parseInt(idTxt.trim()));

                if (ing == null) {
                    throw new IllegalArgumentException("No existe el ingrediente " + idTxt);
                }
                plato.addIngrediente(ing);
            }
            em.persist(plato);
            tx.commit();
            System.out.println("Plato registrado correctamente.");

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.out.println("Hubo un error inesperado.");

        } finally {
            em.close();
        }
    }


    // Modificar el precio del plato

    public static void modificarPrecioPlato() {

        mostrarPlatos();

        System.out.print("Id del plato: ");
        String idTxt = sc.nextLine().trim();
        System.out.print("Nuevo precio: ");
        String precioTxt = sc.nextLine().trim().replace(",", ".");

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Plato plato = em.find(Plato.class, Integer.parseInt(idTxt));
            if (plato == null) {
                tx.rollback();
                System.out.println("No existe ese plato.");
            } else {
                plato.setPrecio(new BigDecimal(precioTxt));
                tx.commit();
                System.out.println("Precio modificado correctamente.");
            }
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.out.println("Hubo un error inesperado.");
        } finally {
            em.close();
        }
    }


    // Cambiar la disponibilidad del plato

    public static void cambiarDisponibilidadPlato() {

        mostrarPlatos();
        
        System.out.print("Id del plato: ");
        String idTxt = sc.nextLine().trim();

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Plato plato = em.find(Plato.class, Integer.parseInt(idTxt));
            
            if (plato == null) {
                tx.rollback();
                System.out.println("No existe ese plato.");
            } else {
                String pregunta = plato.getDisponible()
                        ? "¿Quieres desactivar el plato?"
                        : "¿Quieres activar el plato?";
                
                if (leerSN(pregunta)) {
                    plato.setDisponible(!plato.getDisponible());
                    tx.commit();
                    System.out.println("Disponibilidad cambiada correctamente.");
                } else {
                    tx.rollback();
                    System.out.println("No se ha cambiado nada.");
                }
            }
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.out.println("Hubo un error inesperado.");

        } finally {
            em.close();
        }
    }


    // Registrar cliente

    public static void registrarCliente() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();

        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = sc.nextLine().trim();

        System.out.print("Dirección: ");
        String direccion = sc.nextLine().trim();

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(new Cliente(nombre, email, telefono, direccion));
            tx.commit();

            System.out.println("Cliente registrado correctamente.");

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.out.println("Hubo un error inesperado.");
            
        } finally {
            em.close();
        }
    }


    // Listar clientes

    public static void listarClientes() {
        EntityManager em = emf.createEntityManager();

        try {
            List<Cliente> lista = em.createQuery(
                "SELECT c FROM Cliente c ORDER BY c.id", Cliente.class
            ).getResultList();

            for (Cliente c : lista) {
                System.out.println(c.getId() + " - " + c.getNombre() + " - " + c.getTelefono());
            }

        } catch (Exception e) {
            System.out.println("Hubo un error inesperado.");

        } finally {
            em.close();
        }
    }


    // Eliminar cliente

    public static void eliminarCliente() {

        listarClientes();

        System.out.print("Id del cliente a eliminar: ");
        String idTxt = sc.nextLine().trim();

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Cliente cliente = em.find(Cliente.class, Integer.parseInt(idTxt));

            if (cliente == null) {
                tx.rollback();
                System.out.println("No existe ese cliente.");

            } else {
                em.remove(cliente);
                tx.commit();
                System.out.println("Cliente eliminado correctamente.");
            }

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.out.println("Hubo un error inesperado.");

        } finally {
            em.close();
        }
    }
}