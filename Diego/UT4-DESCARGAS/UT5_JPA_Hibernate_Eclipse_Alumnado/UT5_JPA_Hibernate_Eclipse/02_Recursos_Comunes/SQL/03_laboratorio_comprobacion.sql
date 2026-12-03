SELECT 1 AS conexion FROM dual;
SELECT table_name FROM user_tables WHERE table_name LIKE 'UT5%' ORDER BY table_name;
SELECT sequence_name, increment_by FROM user_sequences WHERE sequence_name LIKE 'UT5%' ORDER BY 1;
SELECT l.id,l.titulo,l.isbn,l.precio,l.autor_id,l.categoria_id FROM ut5_libro l ORDER BY l.id;
SELECT l.titulo,a.nombre AS autor,c.nombre AS categoria
FROM ut5_libro l JOIN ut5_autor a ON a.id=l.autor_id
JOIN ut5_categoria c ON c.id=l.categoria_id ORDER BY l.id;
SELECT COUNT(*) AS filas_p03 FROM ut5_libro WHERE isbn LIKE 'LAB-%';
