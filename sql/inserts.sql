TRUNCATE TABLE CENTROS_FORENSES RESTART IDENTITY CASCADE;
TRUNCATE TABLE MUESTRAS_FORENSES RESTART IDENTITY CASCADE;
TRUNCATE TABLE INFORMES_FORENSES RESTART IDENTITY CASCADE;



INSERT INTO CENTROS_FORENSES (NOMBRE, PAIS, NIVEL_SEGURIDAD, AUTOR_EXAMEN) VALUES
('Centro Forense Madrid', 'España', 5, 'Ara Andrés'),
('Centro Forense Barcelona', 'España', 4, 'Ara Andrés'),
('Centro Forense Ciudad de México', 'México', 5, 'Ara Andrés'),
('Centro Forense Buenos Aires', 'Argentina', 3, 'Ara Andrés'),
('Centro Forense Bogotá', 'Colombia', 4, 'Ara Andrés');

INSERT INTO MUESTRAS_FORENSES (NOMBRE, TIPO_MUESTRA, FECHA_RECOGIDA, ESTADO_CUSTODIA, CENTRO_FORENSE_ID, AUTOR_EXAMEN) VALUES
('Muestra ADN Caso 123', 'ADN', '2024-01-15', 'En custodia', 1, 'Ara Andrés'),
('Muestra Huella Dactilar Caso 456', 'Huella Dactilar', '2024-02-20', 'En custodia', 2, 'Ara Andrés'),
('Muestra Fibra Textil Caso 789', 'Fibra Textil', '2024-03-10', 'En custodia', 3, 'Ara Andrés'),
('Muestra Sangre Caso 321', 'Sangre', '2024-04-05', 'En custodia', 4, 'Ara Andrés'),
('Muestra Cabello Caso 654', 'Cabello', '2024-05-12', 'En custodia', 5, 'Ara Andrés');

INSERT INTO INFORMES_FORENSES (ADN_POSTIVO, NIVEL_RIESGO, CONCLUSION, FK_MUESTRA_ID, AUTOR_EXAMEN) VALUES
(true, 5, 'El ADN coincide con el sospechoso', 1, 'Ara Andrés'),
(false, 2, 'No se encontraron coincidencias en las huellas dactilares', 2, 'Ara Andrés'),
(true, 3, 'Se encontraron fibras textiles similares a las del sospechoso', 3, 'Ara Andrés'),
(false, 4, 'No se encontraron coincidencias en el ADN', 4, 'Ara Andrés'),
(true, 2, 'Se encontraron cabellos similares a los del sospechoso', 5, 'Ara Andrés');