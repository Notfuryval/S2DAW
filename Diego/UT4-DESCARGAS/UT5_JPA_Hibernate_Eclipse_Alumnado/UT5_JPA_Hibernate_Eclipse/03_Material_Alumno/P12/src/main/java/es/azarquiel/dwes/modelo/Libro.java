package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "UT5_LIBRO")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "libroSeq")
    @SequenceGenerator(name = "libroSeq", sequenceName = "UT5_LIBRO_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "TITULO", nullable = false, length = 180)
    private String titulo;
    @Column(nullable = false, length = 20, unique = true)
    private String isbn;
    @Column(nullable = false, precision = 4)
    private int anio;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;
    @Column(length = 1200)
    private String sinopsis;
    @Column(length = 300)
    private String imagen;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "AUTOR_ID", nullable = false)
    private Autor autor;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CATEGORIA_ID", nullable = false)
    private Categoria categoria;

    public Libro() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public String getSinopsis() { return sinopsis; }
    public void setSinopsis(String sinopsis) { this.sinopsis = sinopsis; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
