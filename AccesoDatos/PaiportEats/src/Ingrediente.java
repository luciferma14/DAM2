import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "ingrediente")
public class Ingrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(name = "esVegetariano", nullable = false)
    private boolean esVegetariano;


    public Ingrediente(){}

    public Ingrediente(String nombre, boolean esVegetariano){
        this.nombre = nombre;
        this.esVegetariano = esVegetariano;
    }

    // Getters
    public int getId(){
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean getEsVegetariano(){
        return esVegetariano;
    }

    // Setters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setEsVegetariano(boolean esVegetariano){
        this.esVegetariano = esVegetariano;
    }
}