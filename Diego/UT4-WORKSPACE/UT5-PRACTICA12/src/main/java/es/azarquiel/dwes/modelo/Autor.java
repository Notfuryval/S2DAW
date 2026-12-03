package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "UT5_AUTOR")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "autorSeq")
    @SequenceGenerator(name = "autorSeq", sequenceName = "UT5_AUTOR_SEQ", allocationSize = 1)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String nombre;

    @OneToMany(mappedBy = "autor")
    private List<Libro> libros = new ArrayList<>();

    public List<Libro> getLibros() { return libros; }

    public void incorporarLibro(Libro libro) {
        Autor anterior = libro.getAutor();
        if (anterior != null && anterior != this) {
            anterior.getLibros().remove(libro);
        }
        if (!libros.contains(libro)) {
            libros.add(libro);
        }
        libro.setAutor(this);
    }

    public Autor() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
