package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "UT5_ORDEN")
public class Orden {
    // TODO mapear el identificador y su secuencia.
    private Long id;

    @Column(nullable = false, length = 120)
    private String descripcion;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal importe;

    @Transient // TODO mapear TALLER_ID como asociación obligatoria y LAZY.
    private Taller taller;

    public Orden() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public BigDecimal getImporte() { return importe; }
    public void setImporte(BigDecimal importe) { this.importe = importe; }

    public Taller getTaller() { return taller; }
    public void setTaller(Taller taller) { this.taller = taller; }
}
