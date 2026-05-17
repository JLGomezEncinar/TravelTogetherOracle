-- 1. LIMPIEZA DE ENTORNO
DROP TABLE viajes CASCADE CONSTRAINTS;
DROP TABLE destinos CASCADE CONSTRAINTS;
DROP TABLE usuarios CASCADE CONSTRAINTS;
DROP TYPE t_viaje;
DROP TYPE nt_etapas;
DROP TYPE t_etapa;
DROP TYPE nt_participantes;

-- 2. DEFINICIÓN DE TIPOS DE OBJETO
-- Representa una parada dentro de la ruta del viaje
CREATE OR REPLACE TYPE t_etapa AS OBJECT (
                                             id_destino      NUMBER,
                                             nombre_parada   VARCHAR2(100),
                                             hora_inicio     TIMESTAMP,
                                             duracion_min    NUMBER
                                         );
/

-- Colección para el array de etapas
CREATE OR REPLACE TYPE nt_etapas AS TABLE OF t_etapa;
/

-- Colección para el array de participantes (IDs de usuario)
CREATE OR REPLACE TYPE nt_participantes AS TABLE OF NUMBER;
/

-- 3. OBJETO PRINCIPAL: VIAJE
CREATE OR REPLACE TYPE t_viaje AS OBJECT (
                                             id_viaje        NUMBER,
                                             id_creador      NUMBER,
                                             nombre          VARCHAR2(100),
                                             descripcion     VARCHAR2(500),
                                             fecha_inicio    DATE,
                                             fecha_fin       DATE,
    -- Campos que actúan como ENUM mediante CHECK en la tabla
                                             tabaco_permitido NUMBER(1), -- 1: Sí, 0: No
                                             mascota_tipo     VARCHAR2(20),
                                             etapas          nt_etapas,
                                             participantes   nt_participantes
                                         );
/

-- 4. CREACIÓN DE TABLAS
-- Tabla de Usuarios con ENUMs (CHECK Constraints)
CREATE TABLE usuarios (
                          id_usuario  NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          alias       VARCHAR2(50) UNIQUE NOT NULL,
                          nombre      VARCHAR2(100),
                          correo      VARCHAR2(100) NOT NULL UNIQUE CHECK (correo LIKE '%@%'),
                          pass        VARCHAR2(255) NOT NULL,
    -- Simulación de ENUM para Usuario
                          tabaco      VARCHAR2(20) CHECK (tabaco IN ('FUMADOR', 'TOLERANTE', 'INTOLERANTE')),
                          mascota     VARCHAR2(20) CHECK (mascota IN ('COMPAÑÍA', 'ASISTENCIA', 'TOLERANTE', 'INTOLERANTE'))
);

-- Tabla de Destinos con MDSYS y JSON
CREATE TABLE destinos (
                          id_destino      NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          nombre          VARCHAR2(100) NOT NULL,
                          dificultad      NUMBER CHECK (dificultad BETWEEN 0 AND 5),
    -- Coordenadas Geográficas (Longitud, Latitud)
                          coord_x         NUMBER(12, 9), -- Longitud con alta precisión decimal
                          coord_y         NUMBER(12, 9), -- Latitud con alta precisión decimal
    -- Recomendaciones flexibles
                          recomendaciones JSON
);

-- Tabla de Viajes basada en el Objeto t_viaje
CREATE TABLE viajes OF t_viaje (
                                   id_viaje PRIMARY KEY,
                                   CONSTRAINT fk_creador FOREIGN KEY (id_creador) REFERENCES usuarios(id_usuario),
    -- Validaciones de ENUM y lógica para Viaje
                                   CONSTRAINT chk_viaje_mascota CHECK (mascota_tipo IN ('TODAS', 'ASISTENCIA', 'NO')),
                                   CONSTRAINT chk_viaje_tabaco  CHECK (tabaco_permitido IN (0, 1)),
                                   CONSTRAINT chk_fechas        CHECK (fecha_fin > fecha_inicio)
)
    NESTED TABLE etapas STORE AS tab_etapas_almacen
    NESTED TABLE participantes STORE AS tab_participantes_almacen;


-- 6. INSERCIÓN DE DATOS DE PRUEBA
INSERT INTO usuarios (alias, nombre, correo, pass, tabaco, mascota)
VALUES ('carlos_v', 'Carlos Vera', 'carlos@travel.com', 'hash123', 'TOLERANTE', 'COMPAÑÍA');

INSERT INTO usuarios (alias, nombre, correo, pass, tabaco, mascota) VALUES
    ('senderista_88', 'Laura Montes', 'laura@trekking.es', 'hash_01', 'INTOLERANTE', 'ASISTENCIA');
INSERT INTO usuarios (alias, nombre, correo, pass, tabaco, mascota) VALUES
    ('aventura_extreme', 'Marcos Polo', 'marcos@adventure.com', 'hash_02', 'FUMADOR', 'TOLERANTE');
INSERT INTO usuarios (alias, nombre, correo, pass, tabaco, mascota) VALUES
    ('viajera_petfriendly', 'Elena Canes', 'elena@doglover.com', 'hash_03', 'TOLERANTE', 'COMPAÑÍA');
INSERT INTO usuarios (alias, nombre, correo, pass, tabaco, mascota) VALUES
    ('guia_montaña', 'Roberto Roca', 'roberto@guia.net', 'hash_04', 'INTOLERANTE', 'INTOLERANTE');

INSERT INTO destinos (nombre, coord_x, coord_y, recomendaciones)
VALUES ('Playa de Bolonia', -5.7794, 36.0892, JSON('{"parking": "gratis", "viento": "fuerte"}'));
INSERT INTO destinos (nombre, coord_x, coord_y, recomendaciones) VALUES
    ('Cabo de Gata', -2.2031, 36.7214, JSON('{"actividad": "snorkel", "temporada": "verano", "viento": "levante"}'));

INSERT INTO destinos (nombre, coord_x, coord_y, recomendaciones) VALUES
    ('Sierra de Gredos', -5.2536, 40.2541, JSON('{"alojamiento": "Plataforma", "dificultad": "alta", "fauna": "cabra montés"}'));

INSERT INTO destinos (nombre, coord_x, coord_y, recomendaciones) VALUES
    ('Selva de Irati', -1.1444, 42.9877, JSON('{"bosque": "hayedo", "permiso": "requerido", "descuento_grupos": 10}'));

INSERT INTO destinos (nombre, coord_x, coord_y, recomendaciones) VALUES
    ('Montserrat', 1.8105, 41.5933, JSON('{"transporte": "cremallera", "monasterio": true, "escalada": "clásica"}'));

INSERT INTO viajes VALUES (
                              t_viaje(
                                      1, 1, 'Ascensión Volcánica', 'Ruta técnica al Teide',
                                      DATE '2026-06-01', DATE '2026-06-05',
                                      0, 'ASISTENCIA', -- Tabaco No, Mascotas Asistencia
                                      nt_etapas(t_etapa(1, 'Refugio Altavista', SYSTIMESTAMP, 480)),
                                      nt_participantes(1)
                              )
                          );
-- Viaje 2: Ruta Pirineos (Creador: Marcos Polo - ID 2)
INSERT INTO viajes VALUES (
                              t_viaje(
                                      2, 2, 'Expedición Aneto', 'viaje al aneto',
                                      DATE'2026-08-15', DATE'2026-08-20',
                                      0, 'NO', -- Tabaco No, Mascotas Asistencia
                                      nt_etapas(
                                              t_etapa(2, 'Llegada al Refugio', SYSTIMESTAMP, 300),
                                              t_etapa(2, 'Ataque a Cima', SYSTIMESTAMP + 1, 600)
                                      ),
                                      nt_participantes(2, 3, 5) -- Usuarios 2, 3 y 5
                              )
                          );

-- Viaje 3: Tour de Playas (Creadora: Elena Canes - ID 3)
INSERT INTO viajes VALUES (
                              t_viaje(
                                      3, 3, 'Relax Almería', '',
                                      TO_DATE('2026-09-01', 'YYYY-MM-DD'), TO_DATE('2026-09-07', 'YYYY-MM-DD'),
                                      1, 'TODAS',
                                      nt_etapas(
                                              t_etapa(2, 'Playa de los Muertos', SYSTIMESTAMP, 240),
                                              t_etapa(2, 'Arrecife de las Sirenas', SYSTIMESTAMP + 0.5, 120)
                                      ),
                                      nt_participantes(3, 1, 4) -- Usuarios 3, 1 y 4
                              )
                          );