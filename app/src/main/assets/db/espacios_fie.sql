-- =====================================================================
-- ESPOCH Finder - Catalogo georreferenciado de espacios academicos FIE
-- Base SQLite local precargada en el APK (LP-05, RNF-01, Anexo D).
-- Fuente: inventario LP-01 y coordenadas LP-02 (acta RT-01).
-- Version de datos: 3 (16/12/2026) - debe coincidir con EspacioDbHelper.VERSION_BD
-- Notas:
--   * categoria y funcion solo se llenan en los espacios de tipo 'otro'.
--   * Coordenadas tomadas en el acceso exterior de cada bloque (riesgo R-01).
--   * Cada sentencia termina en ';' al final de la linea (lo exige el cargador).
-- =====================================================================
CREATE TABLE espacio (
    identificador      INTEGER PRIMARY KEY,
    tipo               TEXT    NOT NULL CHECK (tipo IN ('aula', 'laboratorio', 'otro')),
    nombre_oficial     TEXT    NOT NULL,
    bloque_edificio    TEXT    NOT NULL,
    piso               TEXT    NOT NULL,
    latitud            REAL,
    longitud           REAL,
    capacidad          INTEGER NOT NULL DEFAULT 0,
    tiene_proyector    INTEGER NOT NULL DEFAULT 0 CHECK (tiene_proyector IN (0, 1)),
    categoria          TEXT,
    funcion            TEXT
);
CREATE INDEX idx_espacio_bloque ON espacio (bloque_edificio);
CREATE INDEX idx_espacio_tipo ON espacio (tipo);

-- Edificio de Ciencias
INSERT INTO espacio VALUES (1, 'laboratorio', 'Lab. - ECB Informático 17', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (2, 'laboratorio', 'Lab. - ECB Informático 18', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (3, 'laboratorio', 'Lab. - ECB Informático 19', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (4, 'aula', 'Aula 301 - ECB', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (5, 'aula', 'Aula 302 - ECB', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (6, 'aula', 'Aula 303 - ECB', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (7, 'aula', 'Aula 304 - ECB', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (8, 'aula', 'Aula 305 - ECB', 'Edificio de Ciencias', '3er Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (9, 'aula', 'Aula 201 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (10, 'aula', 'Aula 202 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (11, 'aula', 'Aula 203 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (12, 'aula', 'Aula 204 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (13, 'aula', 'Aula 205 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (14, 'aula', 'Aula 206 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (15, 'aula', 'Aula 207 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (16, 'aula', 'Aula 208 - ECB', 'Edificio de Ciencias', '2do Piso', -1.6558670, -78.6748960, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (17, 'aula', 'Aula 102 - ECB', 'Edificio de Ciencias', '1er Piso', -1.6558670, -78.6748960, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (18, 'aula', 'Aula 103 - ECB', 'Edificio de Ciencias', '1er Piso', -1.6558670, -78.6748960, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (19, 'aula', 'Aula 104 - ECB', 'Edificio de Ciencias', '1er Piso', -1.6558670, -78.6748960, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (20, 'aula', 'Aula 105 - ECB', 'Edificio de Ciencias', '1er Piso', -1.6558670, -78.6748960, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (21, 'aula', 'Aula 106 - ECB', 'Edificio de Ciencias', '1er Piso', -1.6558670, -78.6748960, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (22, 'aula', 'Aula 107 - ECB', 'Edificio de Ciencias', '1er Piso', -1.6558670, -78.6748960, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (23, 'aula', 'Aula 108 - ECB', 'Edificio de Ciencias', '1er Piso', -1.6558670, -78.6748960, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (24, 'laboratorio', 'Lab. - ECB GITEA', 'Edificio de Ciencias', 'Planta Baja', -1.6558670, -78.6748960, 25, 0, NULL, NULL);
INSERT INTO espacio VALUES (25, 'laboratorio', 'Lab. - ECB Multidisciplinario de Electrónica', 'Edificio de Ciencias', 'Planta Baja', -1.6558670, -78.6748960, 25, 0, NULL, NULL);
INSERT INTO espacio VALUES (26, 'laboratorio', 'Lab. - ECB Telemática', 'Edificio de Ciencias', 'Planta Baja', -1.6558670, -78.6748960, 25, 0, NULL, NULL);
INSERT INTO espacio VALUES (27, 'laboratorio', 'Lab. - ECB Física Básica', 'Edificio de Ciencias', 'Planta Baja', -1.6558670, -78.6748960, 25, 0, NULL, NULL);

-- Modular de Aulas
INSERT INTO espacio VALUES (28, 'aula', 'Aula 301 - EA', 'Modular de Aulas', '2do Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (29, 'aula', 'Aula 302 - EA', 'Modular de Aulas', '2do Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (30, 'aula', 'Aula 303 - EA', 'Modular de Aulas', '2do Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (31, 'aula', 'Aula 304 - EA', 'Modular de Aulas', '2do Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (32, 'aula', 'Aula 305 - EA', 'Modular de Aulas', '2do Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (33, 'aula', 'Aula 201 - EA', 'Modular de Aulas', '1er Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (34, 'aula', 'Aula 202 - EA', 'Modular de Aulas', '1er Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (35, 'aula', 'Aula 203 - EA', 'Modular de Aulas', '1er Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (36, 'aula', 'Aula 204 - EA', 'Modular de Aulas', '1er Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (37, 'aula', 'Aula 205 - EA', 'Modular de Aulas', '1er Piso', -1.6553850, -78.6761450, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (38, 'aula', 'Aula 102 - EA', 'Modular de Aulas', 'Planta Baja', -1.6553850, -78.6761450, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (39, 'aula', 'Aula 103 - EA', 'Modular de Aulas', 'Planta Baja', -1.6553850, -78.6761450, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (40, 'laboratorio', 'Laboratorio Subacuático', 'Modular de Aulas', 'Planta Baja', -1.6553850, -78.6761450, 20, 0, NULL, NULL);
INSERT INTO espacio VALUES (41, 'laboratorio', 'Laboratorio de Investigación de Compatibilidad Electromagnética', 'Modular de Aulas', '1er Piso', -1.6553850, -78.6761450, 20, 0, NULL, NULL);

-- Edificio de Electrónica y Automatización
INSERT INTO espacio VALUES (42, 'otro', 'Bodega Electrónica - ERI', 'Edificio de Electrónica y Automatización', 'Planta Baja', -1.6557751, -78.6765401, 8, 0, 'Administrativo / Apoyo', 'Área de soporte técnico y préstamo de equipos (ERI).');
INSERT INTO espacio VALUES (43, 'laboratorio', 'Lab. - ERI Prototipado', 'Edificio de Electrónica y Automatización', 'Planta Baja', -1.6557751, -78.6765401, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (44, 'laboratorio', 'Lab. - ERI Industria 4.0', 'Edificio de Electrónica y Automatización', 'Planta Baja', -1.6557751, -78.6765401, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (45, 'laboratorio', 'Lab. - ERI Robótica', 'Edificio de Electrónica y Automatización', 'Planta Baja', -1.6557751, -78.6765401, 23, 1, NULL, NULL);
INSERT INTO espacio VALUES (46, 'otro', 'Oficina Técnica', 'Edificio de Electrónica y Automatización', 'Planta Baja', -1.6557751, -78.6765401, 13, 0, 'Administrativo / Apoyo', 'Oficina de soporte y mantenimiento técnico.');

-- Edificio de Diseño Gráfico
INSERT INTO espacio VALUES (47, 'laboratorio', 'Lab. - EDG Informático 09', 'Edificio de Diseño Gráfico', '1er Piso', -1.6565968, -78.6764654, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (48, 'laboratorio', 'Lab. - EDG Informático 10', 'Edificio de Diseño Gráfico', '1er Piso', -1.6565968, -78.6764654, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (49, 'aula', 'Aula 01 - EDG', 'Edificio de Diseño Gráfico', 'Planta Baja', -1.6565968, -78.6764654, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (50, 'aula', 'Aula 02 - EDG', 'Edificio de Diseño Gráfico', 'Planta Baja', -1.6565968, -78.6764654, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (51, 'aula', 'Aula 03 - EDG', 'Edificio de Diseño Gráfico', 'Planta Baja', -1.6565968, -78.6764654, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (52, 'aula', 'Aula 04 - EDG', 'Edificio de Diseño Gráfico', 'Planta Baja', -1.6565968, -78.6764654, 45, 1, NULL, NULL);

-- Talleres de Diseño Gráfico
INSERT INTO espacio VALUES (53, 'laboratorio', 'Lab. Serigrafía y Aerografía', 'Talleres de Diseño Gráfico', 'Planta Baja', -1.6552433, -78.6764979, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (54, 'otro', 'Sala de Docentes - TDG', 'Talleres de Diseño Gráfico', 'Planta Baja', -1.6552433, -78.6764979, 10, 0, 'Administrativo / Docente', 'Sala de atención y coordinación de profesores (TDG).');
INSERT INTO espacio VALUES (55, 'laboratorio', 'Lab. Objetos 3D', 'Talleres de Diseño Gráfico', 'Planta Baja', -1.6552433, -78.6764979, 24, 1, NULL, NULL);

-- Edificio de Telecomunicaciones
INSERT INTO espacio VALUES (56, 'otro', 'GICI - ETEL', 'Edificio de Telecomunicaciones', '1er Piso', -1.6554224, -78.6776219, 35, 1, 'Investigación / Grupo', 'Laboratorio / Sede del Grupo de Investigación (GICI).');
INSERT INTO espacio VALUES (57, 'laboratorio', 'Lab. de Comunicaciones y TV digital', 'Edificio de Telecomunicaciones', '1er Piso', -1.6554224, -78.6776219, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (58, 'otro', 'Radio Club - ETEL', 'Edificio de Telecomunicaciones', '1er Piso', -1.6554224, -78.6776219, 30, 1, 'Organización / Club', 'Sede del Club de Radioaficionados de Telecomunicaciones.');
INSERT INTO espacio VALUES (59, 'otro', 'Servidores ETEL', 'Edificio de Telecomunicaciones', '1er Piso', -1.6554224, -78.6776219, 25, 1, 'Infraestructura / TI', 'Cuarto técnico de servidores y telecomunicaciones.');
INSERT INTO espacio VALUES (60, 'aula', 'Aula EIE - 201', 'Edificio de Telecomunicaciones', '1er Piso', -1.6554224, -78.6776219, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (61, 'laboratorio', 'Lab. Cisco', 'Edificio de Telecomunicaciones', '1er Piso', -1.6554224, -78.6776219, 20, 1, NULL, NULL);
INSERT INTO espacio VALUES (62, 'otro', 'Sala de Profesores 09', 'Edificio de Telecomunicaciones', 'Planta Baja', -1.6554224, -78.6776219, 10, 0, 'Administrativo / Docente', 'Sala de docentes de Telecomunicaciones (Planta Baja).');
INSERT INTO espacio VALUES (63, 'aula', 'Aula EIE - 103', 'Edificio de Telecomunicaciones', 'Planta Baja', -1.6554224, -78.6776219, 40, 1, NULL, NULL);
INSERT INTO espacio VALUES (64, 'otro', 'IEEE - ETEL', 'Edificio de Telecomunicaciones', 'Planta Baja', -1.6554224, -78.6776219, 15, 1, 'Organización / Club', 'Sede de la Rama Estudiantil IEEE - ESPOCH.');
INSERT INTO espacio VALUES (65, 'aula', 'Aula EIE - 102', 'Edificio de Telecomunicaciones', 'Planta Baja', -1.6554224, -78.6776219, 45, 1, NULL, NULL);
INSERT INTO espacio VALUES (66, 'aula', 'Aula EIE - 101', 'Edificio de Telecomunicaciones', 'Planta Baja', -1.6554224, -78.6776219, 45, 1, NULL, NULL);

-- Modular de Sistemas (Abejita)
INSERT INTO espacio VALUES (67, 'laboratorio', 'Lab. - ESW Informático 07', 'Modular de Sistemas (Abejita)', '2do Piso', -1.6560693, -78.6792989, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (68, 'laboratorio', 'Lab. - ESW Informático 06', 'Modular de Sistemas (Abejita)', '2do Piso', -1.6560693, -78.6792989, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (69, 'laboratorio', 'Lab. - ESW Informático 05', 'Modular de Sistemas (Abejita)', '2do Piso', -1.6560693, -78.6792989, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (70, 'laboratorio', 'Lab. - ESW Informático 04', 'Modular de Sistemas (Abejita)', '2do Piso', -1.6560693, -78.6792989, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (71, 'laboratorio', 'Lab. - ESW Informático 03', 'Modular de Sistemas (Abejita)', '1er Piso', -1.6560693, -78.6792989, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (72, 'laboratorio', 'Lab. - ESW Informático 02', 'Modular de Sistemas (Abejita)', '1er Piso', -1.6560693, -78.6792989, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (73, 'laboratorio', 'Lab. - ESW Informático 01', 'Modular de Sistemas (Abejita)', '1er Piso', -1.6560693, -78.6792989, 20, 1, NULL, NULL);
INSERT INTO espacio VALUES (74, 'aula', 'Aula QUI - 101', 'Modular de Sistemas (Abejita)', 'Planta Baja', -1.6560693, -78.6792989, 50, 1, NULL, NULL);
INSERT INTO espacio VALUES (75, 'aula', 'Aula QUI - 102', 'Modular de Sistemas (Abejita)', 'Planta Baja', -1.6560693, -78.6792989, 50, 1, NULL, NULL);
INSERT INTO espacio VALUES (76, 'aula', 'Aula QUI - 103', 'Modular de Sistemas (Abejita)', 'Planta Baja', -1.6560693, -78.6792989, 45, 1, NULL, NULL);

-- Facultad de Informática y Electrónica (FIE)
INSERT INTO espacio VALUES (77, 'aula', 'Aula 06 - EP', 'Facultad de Informática y Electrónica (FIE)', '2do Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (78, 'aula', 'Aula 05 - EP', 'Facultad de Informática y Electrónica (FIE)', '2do Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (79, 'aula', 'Aula 04 - EP', 'Facultad de Informática y Electrónica (FIE)', '2do Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (80, 'laboratorio', 'Lab. Comunicaciones y Microondas', 'Facultad de Informática y Electrónica (FIE)', '2do Piso', -1.6563024, -78.6757830, 30, 0, NULL, NULL);
INSERT INTO espacio VALUES (81, 'laboratorio', 'Lab. Producción Digital', 'Facultad de Informática y Electrónica (FIE)', '2do Piso', -1.6563024, -78.6757830, 30, 0, NULL, NULL);
INSERT INTO espacio VALUES (82, 'aula', 'Aula 03 - EP', 'Facultad de Informática y Electrónica (FIE)', '1er Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (83, 'aula', 'Aula 02 - EP', 'Facultad de Informática y Electrónica (FIE)', '1er Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (84, 'aula', 'Aula 01 - EP', 'Facultad de Informática y Electrónica (FIE)', '1er Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (85, 'laboratorio', 'Lab. Informático 16', 'Facultad de Informática y Electrónica (FIE)', '1er Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (86, 'laboratorio', 'Lab. Informático 15', 'Facultad de Informática y Electrónica (FIE)', '1er Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (87, 'laboratorio', 'Lab. Informático 14', 'Facultad de Informática y Electrónica (FIE)', '1er Piso', -1.6563024, -78.6757830, 35, 1, NULL, NULL);
INSERT INTO espacio VALUES (88, 'aula', 'Aula Museo', 'Facultad de Informática y Electrónica (FIE)', 'Planta Baja', -1.6563024, -78.6757830, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (89, 'laboratorio', 'Lab. Procesos Industriales', 'Facultad de Informática y Electrónica (FIE)', 'Planta Baja', -1.6563024, -78.6757830, 25, 1, NULL, NULL);
INSERT INTO espacio VALUES (90, 'laboratorio', 'Lab. Automatización', 'Facultad de Informática y Electrónica (FIE)', 'Planta Baja', -1.6563024, -78.6757830, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (91, 'laboratorio', 'Lab. CISCO 1', 'Facultad de Informática y Electrónica (FIE)', 'Planta Baja', -1.6563024, -78.6757830, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (92, 'laboratorio', 'Lab. Informática 2', 'Facultad de Informática y Electrónica (FIE)', 'Planta Baja', -1.6563024, -78.6757830, 30, 1, NULL, NULL);
INSERT INTO espacio VALUES (93, 'laboratorio', 'Lab. Informática 1', 'Facultad de Informática y Electrónica (FIE)', 'Planta Baja', -1.6563024, -78.6757830, 30, 1, NULL, NULL);
