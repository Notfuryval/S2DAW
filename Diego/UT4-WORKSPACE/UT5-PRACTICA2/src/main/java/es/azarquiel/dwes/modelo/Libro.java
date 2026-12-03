package es.azarquiel.dwes.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
// TODO indicar la tabla de laboratorio
public class Libro {
    // TODO mapear id y secuencia
    private Long id;

    // TODO mapear TITULO, su longitud y nulabilidad
    private String titulo;
    @Column(nullable = false, length = 20, unique = true)
    private String isbn;
    @Column(nullable = false, precision = 4)
    private int anio;
    // TODO mapear precisión y escala de PRECIO
    private BigDecimal precio;
    @Column(length = 1200)
    private String sinopsis;
    @Column(length = 300)
    private String imagen;

    @Column(name = "AUTOR_ID", nullable = false)
    private Long autorId;
    @Column(name = "CATEGORIA_ID", nullable = false)
    private Long categoriaId;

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

    public Long getAutorId() { return autorId; }
    public void setAutorId(Long autorId) { this.autorId = autorId; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
}
