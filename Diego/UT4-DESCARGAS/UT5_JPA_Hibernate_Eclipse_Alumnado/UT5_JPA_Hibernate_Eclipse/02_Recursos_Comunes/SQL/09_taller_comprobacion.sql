SELECT o.id,o.descripcion,o.importe,t.nombre
FROM ut5_orden o JOIN ut5_taller t ON t.id=o.taller_id ORDER BY o.id;
SELECT sequence_name,increment_by FROM user_sequences WHERE sequence_name='UT5_ORDEN_SEQ';
SELECT COUNT(*) AS talleres FROM ut5_taller;
