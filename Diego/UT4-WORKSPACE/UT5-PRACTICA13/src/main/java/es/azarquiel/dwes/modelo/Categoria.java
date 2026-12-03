package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "UT5_CATEGORIA")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "categoriaSeq")
    @SequenceGenerator(name = "categoriaSeq", sequenceName = "UT5_CATEGORIA_SEQ", allocationSize = 1)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String nombre;


    public Categoria() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
