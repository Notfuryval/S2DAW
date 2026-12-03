package es.azarquiel.dwes.mapper;

import es.azarquiel.dwes.modelo.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibroMapper {
    public Libro convertir(ResultSet rs) throws SQLException {
        Libro libro = new Libro();
        libro.setId(rs.getLong("id"));
        libro.setTitulo(rs.getString("titulo"));
        libro.setIsbn(rs.getString("isbn"));
        libro.setAnio(rs.getInt("anio"));
        libro.setPrecio(rs.getBigDecimal("precio"));
        libro.setSinopsis(rs.getString("sinopsis"));
        libro.setImagen(rs.getString("imagen"));

        Autor autor = new Autor();
        autor.setId(rs.getLong("autor_id"));
        autor.setNombre(rs.getString("autor_nombre"));
        Categoria categoria = new Categoria();
        categoria.setId(rs.getLong("categoria_id"));
        categoria.setNombre(rs.getString("categoria_nombre"));
        libro.setAutor(autor);
        libro.setCategoria(categoria);
        return libro;
    }
}
