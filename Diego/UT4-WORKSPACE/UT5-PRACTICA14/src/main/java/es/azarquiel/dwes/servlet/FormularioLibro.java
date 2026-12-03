package es.azarquiel.dwes.servlet;

import es.azarquiel.dwes.modelo.*;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.List;

public class FormularioLibro {
    private final String titulo;
    private final String isbn;
    private final String anio;
    private final String precio;
    private final String sinopsis;
    private final String imagen;
    private final String autorId;
    private final String categoriaId;

    public FormularioLibro(HttpServletRequest req) {
        titulo = valor(req, "titulo");
        isbn = valor(req, "isbn");
        anio = valor(req, "anio");
        precio = valor(req, "precio");
        sinopsis = valor(req, "sinopsis");
        imagen = valor(req, "imagen");
        autorId = valor(req, "autorId");
        categoriaId = valor(req, "categoriaId");
    }

    public FormularioLibro(Libro libro) {
        titulo = libro.getTitulo();
        isbn = libro.getIsbn();
        anio = libro.getAnio() == 0 ? "" : Integer.toString(libro.getAnio());
        precio = libro.getPrecio() == null ? "" : libro.getPrecio().toPlainString();
        sinopsis = libro.getSinopsis();
        imagen = libro.getImagen();
        autorId = libro.getAutor() == null ? "" : libro.getAutor().getId().toString();
        categoriaId = libro.getCategoria() == null ? "" : libro.getCategoria().getId().toString();
    }

    private static String valor(HttpServletRequest req, String nombre) {
        String valor = req.getParameter(nombre);
        return valor == null ? "" : valor.strip();
    }

    public Libro convertir(Long id, List<Autor> autores, List<Categoria> categorias) {
        if (titulo.isEmpty() || titulo.length() > 180 || isbn.isEmpty() || isbn.length() > 20
                || sinopsis.length() > 1200 || imagen.length() > 300) {
            throw new IllegalArgumentException("Revisa título, ISBN y longitud de los campos.");
        }
        int anioNumero;
        BigDecimal importe;
        try {
            anioNumero = Integer.parseInt(anio);
            if (!precio.matches("[0-9]{1,8}([.,][0-9]{1,2})?")) {
                throw new NumberFormatException();
            }
            importe = new BigDecimal(precio.replace(',', '.'));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Introduce un año y un precio válidos.");
        }
        if (anioNumero < 1450 || anioNumero > 2100) {
            throw new IllegalArgumentException("El año debe estar entre 1450 y 2100.");
        }
        Autor autor = autores.stream().filter(a -> a.getId().toString().equals(autorId))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Selecciona un autor."));
        Categoria categoria = categorias.stream().filter(c -> c.getId().toString().equals(categoriaId))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Selecciona una categoría."));
        Libro libro = new Libro();
        libro.setId(id);
        libro.setTitulo(titulo);
        libro.setIsbn(isbn);
        libro.setAnio(anioNumero);
        libro.setPrecio(importe);
        libro.setSinopsis(sinopsis);
        libro.setImagen(imagen);
        libro.setAutor(autor);
        libro.setCategoria(categoria);
        return libro;
    }

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public String getAnio() { return anio; }
    public String getPrecio() { return precio; }
    public String getSinopsis() { return sinopsis; }
    public String getImagen() { return imagen; }
    public String getAutorId() { return autorId; }
    public String getCategoriaId() { return categoriaId; }
}
