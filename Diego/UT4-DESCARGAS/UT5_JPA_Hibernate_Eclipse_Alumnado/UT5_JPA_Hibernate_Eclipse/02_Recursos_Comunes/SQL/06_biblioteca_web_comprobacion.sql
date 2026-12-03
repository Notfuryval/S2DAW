SELECT table_name,column_name,generation_type
FROM user_tab_identity_cols WHERE table_name IN ('LIBRO','AUTOR','CATEGORIA');
SELECT l.id,l.titulo,l.isbn,l.anio,l.precio,a.nombre AS autor,c.nombre AS categoria
FROM libro l JOIN autor a ON a.id=l.autor_id JOIN categoria c ON c.id=l.categoria_id
ORDER BY l.id;
-- En un esquema original revisa las identidades con el administrador si algún alta choca con una PK.
