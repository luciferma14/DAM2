import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity 
@Table(name = "linea_pedido")
public class LineaPedido{

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    // Precio del plato EN EL MOMENTO del pedido (una copia, no una referencia)
    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    // Lado propietario: FK pedido_id
    @ManyToOne 
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    // Lado propietario: FK plato_id
    @ManyToOne 
    @JoinColumn(name = "plato_id", nullable = false)
    private Plato plato;


    public LineaPedido(){}

    public LineaPedido(int cantidad, BigDecimal precioUnitario, Plato plato){
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.plato = plato;
    }

    // Getters
    public int getId(){
        return id;
    }

    public int getCantidad(){
        return cantidad;
    }

    public BigDecimal getPrecioUnitario(){
        return precioUnitario;
    }

    public Pedido getPedido(){
        return pedido;
    }

    public Plato getPlato(){
        return plato;
    }

    // Setters
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario){
        this.precioUnitario = precioUnitario; 
    }

    public void setPedido(Pedido pedido){
        this.pedido = pedido;
    }

    public void setPlato(Plato plato){
        this.plato = plato;
    }
}