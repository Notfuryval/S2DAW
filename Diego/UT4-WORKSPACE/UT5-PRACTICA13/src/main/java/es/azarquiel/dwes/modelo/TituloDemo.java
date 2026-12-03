package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "UT5_TITULO_DEMO")
public class TituloDemo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tituloDemoSeq")
    @SequenceGenerator(name = "tituloDemoSeq", sequenceName = "UT5_TITULO_DEMO_SEQ", allocationSize = 1)
    private Long id;
    @Column(nullable = false, length = 120)
    private String nombre;
    @OneToMany(mappedBy = "titulo", cascade = {CascadeType.PERSIST, CascadeType.MERGE},
               orphanRemoval = true)
    private List<Ejemplar> ejemplares = new ArrayList<>();

    public Long getId() { return id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Ejemplar> getEjemplares() { return ejemplares; }

    public void agregar(Ejemplar ejemplar) {
        ejemplares.add(ejemplar);
        ejemplar.setTitulo(this);
    }

    public void retirar(Ejemplar ejemplar) {
        ejemplares.remove(ejemplar);
        ejemplar.setTitulo(null);
    }
}
