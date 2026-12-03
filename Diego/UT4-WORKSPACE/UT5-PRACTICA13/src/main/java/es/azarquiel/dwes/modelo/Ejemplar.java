package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "UT5_EJEMPLAR")
public class Ejemplar {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ejemplarSeq")
    @SequenceGenerator(name = "ejemplarSeq", sequenceName = "UT5_EJEMPLAR_SEQ", allocationSize = 1)
    private Long id;
    @Column(nullable = false, length = 60)
    private String codigo;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "TITULO_ID", nullable = false)
    private TituloDemo titulo;

    public Long getId() { return id; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setTitulo(TituloDemo titulo) { this.titulo = titulo; }
}
