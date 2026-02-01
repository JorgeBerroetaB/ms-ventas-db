package cl.duoc.app.model.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_ventas")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegistroVentaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Aquí guardamos el ID de la venta original si lo necesitas
    @Column(name="id_venta_asociada")
    private Long idVentaAsociada;

    @Column(name="monto_total")
    private int monto;

    @Column(name="cantidad_productos")
    private int cantidadProductos;

    @Column(name="nombre_cliente")
    private String nombreCliente;

    @Column(name="fecha_compra")
    private LocalDateTime fechaCompra;


    @PrePersist
    public void prePersist() {
        this.fechaCompra = LocalDateTime.now();
    }
}