-- =============================================================================
-- AD-UD2-AT.01 Biblioteca: permisos del usuario dam
-- =============================================================================
-- El usuario dam solo tiene permisos sobre la base de datos "empresa".
-- Para que pueda crear y borrar su propia base de datos (biblioCrisP,
-- biblioAnaL...) se le dan permisos sobre TODAS las bases de datos cuyo
-- nombre empiece por "biblio".
--
-- Cómo usar este fichero (elige UNA opción):
--   a) phpMyAdmin (http://localhost:8080) entrando como root -> pestaña SQL ->
--      pegar las dos sentencias de abajo -> Continuar.
--   b) Copiarlo en entorno-bd/init/ y recrear el entorno con
--      docker compose down -v  y  docker compose up -d
--      (¡se borran los datos y se vuelve a ejecutar 01-empresa.sql!).
-- =============================================================================

-- % es un comodín: biblio% = cualquier nombre que empiece por "biblio"
GRANT ALL PRIVILEGES ON `biblio%`.* TO 'dam'@'%';

-- Comprobación: debe aparecer una línea con `biblio%`.*
SHOW GRANTS FOR 'dam'@'%';
