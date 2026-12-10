import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Comment;

import jakarta.persistence.*;
import net.bytebuddy.asm.Advice.Local;


@Entity
@Table(name = "pedido")
public class Pedido{
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // "hoy por defecto": se inicializa con la fecha actual al crear el objecto
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha = LocalDate.now();

    @Column(name = "estado", nullable = false, length = 20)
    private String estado; // Pendiente, entregado...

    @Column(name = "direccion_entrega", nullable = false, length = 255)
    private String direccionEntrega;

    // Lado propietario: aqui esta la FK cliente_id
    @ManyToMany
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    // Lado inverso: no hay columna en la tabla pedido
    @OneToMany(mappedBy = "pedido", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<LineaPedido> lineas = new ArrayList<>();

    
    public Pedido(){}

    public Pedido(String estado, String direccionEntrega, Cliente cliente){
        this.estado = estado;
        this.direccionEntrega = direccionEntrega;
        this.cliente = cliente;
    }

    // Mantiene sincronizados los dos lados en memoria
    public void addLinea(LineaPedido linea){
        lineas.add(linea);
        linea.setPedido(this);
    }

    // Getters
    public int getId(){
        return id;
    }

    public LocalDate getFecha(){
        return fecha;
    }

    public String getEstado(){
        return estado;
    }

    public String getDireccionEntrega(){
        return direccionEntrega;
    }

    public Cliente getCliente(){
        return cliente;
    }

    public List<LineaPedido> getLineas(){
        return lineas;
    }

    // Setters
    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    public void setDireccionEntrega(String direccionEntrega){
        this.direccionEntrega = direccionEntrega;
    }
}
