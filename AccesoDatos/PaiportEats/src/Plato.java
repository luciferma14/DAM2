import java.math.BigDecimal;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "plato")
public class Plato{

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "disponible", nullable = false)
    private boolean disponible;

    @ManyToMany 
    @JoinTable(name = "plato_ingrediente", joinColumns = @JoinColumn(name = "plato_id"), inverseJoinColumns = @JoinColumn(name = "ingrediente_id"))
    private Set<Ingrediente> ingredientes = new HashSet<>();


    public Plato(){}

    public Plato(String nombre, String descripcion, BigDecimal precio, boolean disponible){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.disponible = disponible;
    }

    // Getters
    public int getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public BigDecimal getPrecio(){
        return precio;
    }

    public boolean getDisponible(){
        return disponible;
    }

    public Set<Ingrediente> getIngredientes(){
        return ingredientes;
    }

    // Setters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setPrecio(BigDecimal precio){
        this.precio = precio;
    }

    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }



    public void addIngrediente(Ingrediente ingrediente){
        ingredientes.add(ingrediente);
    }

    // No es una columna: es un cálculo a partir de los ingredientes
    public boolean esVegetariano() {
        return !ingredientes.isEmpty() && ingredientes.stream().allMatch(Ingrediente::getEsVegetariano);
    }
    
}