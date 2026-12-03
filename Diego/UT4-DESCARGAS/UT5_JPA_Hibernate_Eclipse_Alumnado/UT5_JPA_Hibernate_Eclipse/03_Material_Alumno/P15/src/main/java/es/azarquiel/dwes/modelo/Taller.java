package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "UT5_TALLER")
public class Taller {
    @Id
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    public Taller() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
