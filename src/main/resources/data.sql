-- ROLES
INSERT INTO roles (id, nombre, descripcion) VALUES (1, 'DEV', 'Desarrollador');
INSERT INTO roles (id, nombre, descripcion) VALUES (2, 'QA', 'Quality Assurance');
INSERT INTO roles (id, nombre, descripcion) VALUES (3, 'DEVOPS', 'DevOps Engineer');
INSERT INTO roles (id, nombre, descripcion) VALUES (4, 'PM', 'Product Manager');
INSERT INTO roles (id, nombre, descripcion) VALUES (5, 'ARCHITECT', 'Solution Architect');

-- FRAGMENTS - CONTEXTO
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (1, 'CONTEXTO', 'Durante la revisión de código de un viernes a la tarde', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (2, 'CONTEXTO', 'Mientras se ejecutaba el deployment de producción', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (3, 'CONTEXTO', 'En la mitad de una demo al cliente', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (4, 'CONTEXTO', 'Justo después de decir "ya está, lo tenemos"', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (5, 'CONTEXTO', 'Cuando el servidor estaba siendo monitoreado', NULL);

-- FRAGMENTS - CAUSA
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (6, 'CAUSA', 'El YAML decidió interpretarse de una manera creativa', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (7, 'CAUSA', 'Mercurio estaba retrógrado y afectó los bits', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (8, 'CAUSA', 'La dependencia que no actualicé tenía una sorpresa oculta', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (9, 'CAUSA', 'Alguien actualizó el servidor sin avisar', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (10, 'CAUSA', 'El universo tiene sentido del humor', NULL);

-- FRAGMENTS - CONSECUENCIA
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (11, 'CONSECUENCIA', 'Todo se derrumbó más rápido que un castillo de naipes en un huracán', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (12, 'CONSECUENCIA', 'Los usuarios empezaron a ver errores creativos', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (13, 'CONSECUENCIA', 'El log desapareció misteriosamente', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (14, 'CONSECUENCIA', 'Pasamos de "listo" a "SOS"', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (15, 'CONSECUENCIA', 'Tuvimos que explicar lo inexplicable', NULL);

-- FRAGMENTS - RECOMENDACION
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (16, 'RECOMENDACION', 'Rezar a los dioses del código y hacer un rollback silencioso', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (17, 'RECOMENDACION', 'Borrar el historial de git (es broma, no lo hagas)', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (18, 'RECOMENDACION', 'Clonar el repo de nuevo y rezar que no se repita', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (19, 'RECOMENDACION', 'Considerar carrera alternativa en repostería o filosofía', NULL);
INSERT INTO fragments (id, tipo, texto, role_id) VALUES (20, 'RECOMENDACION', 'Café. Mucho café. Y posiblemente terapia', NULL);

-- LAWS (Murphy, Hofstadter, DevOps Principles, etc.)
INSERT INTO laws (id, nombre, texto, fuente, tags) VALUES (1, 'Ley de Murphy', 'Si algo puede fallar en producción, va a fallar justo después de que te vayas a tu casa.', 'Murphy', 'murphy,prod');
INSERT INTO laws (id, nombre, texto, fuente, tags) VALUES (2, 'Ley de Murphy', 'El bug más grave siempre aparece cinco minutos después de decir "ya está, lo tenemos".', 'Murphy', 'murphy,bugs');
INSERT INTO laws (id, nombre, texto, fuente, tags) VALUES (3, 'Ley de Murphy', 'Si hay dos maneras de configurar el YAML y una rompe el deploy, el YAML va a elegir esa.', 'Murphy', 'murphy,yaml');
INSERT INTO laws (id, nombre, texto, fuente, tags) VALUES (4, 'Axioma de Hofstadter', 'La Ley de Hofstadter: siempre toma más tiempo que lo esperado, incluso si cuentas con la Ley de Hofstadter.', 'Hofstadter', 'hofstadter,tiempo');
INSERT INTO laws (id, nombre, texto, fuente, tags) VALUES (5, 'Principio de DevOps', 'Automatiza todo o prepárate para sufrir', 'DevOps', 'devops,automatizacion');
INSERT INTO laws (id, nombre, texto, fuente, tags) VALUES (6, 'Principio de DevOps', 'Si no está en git, no existe', 'DevOps', 'devops,git');
INSERT INTO laws (id, nombre, texto, fuente, tags) VALUES (7, 'Ley de Dilbert', 'Los requisitos siempre cambian después de que terminas de implementarlos', 'Dilbert', 'dilbert,requisitos');

-- MEMES
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (1, 'No es un bug, es una feature con poca comunicación.', NULL, NULL, 'bugs,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (2, 'Mi framework favorito es el que no me tocó mantener en producción.', NULL, NULL, 'frameworks,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (3, 'Si funcionó a la primera, claramente olvidé algo.', NULL, NULL, 'sospechoso,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (4, 'Compilar no es gratis: te cobra en ansiedad.', NULL, NULL, 'build,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (5, 'Nada une más a un equipo que un deploy fallido en viernes.', NULL, NULL, 'deploy,viernes,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (6, 'Ctrl+Z es mi plan de rollback favorito.', NULL, NULL, 'rollback,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (7, 'El ambiente local es un multiverso donde todo funciona.', NULL, NULL, 'env,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (8, 'DevOps es la ciencia de arreglar lo que desarrollo rompió y de romper lo que andaba por casualidad.', NULL, NULL, 'devops,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (9, 'Mi superpoder es romper producción leyendo el código con la mirada.', NULL, NULL, 'prod,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (10, 'Jira dice "En progreso" pero mi alma dice "En modo pánico".', NULL, NULL, 'jira,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (11, 'Nada como un "tiny refactor" que termina cambiando media base de código.', NULL, NULL, 'refactor,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (12, 'A veces leo mi código viejo y me pregunto quién me dejó programar sin supervisión.', NULL, NULL, 'legacy,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (13, 'Si no rompe los tests, no fue un cambio importante.', NULL, NULL, 'tests,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (14, 'El tiempo de build siempre es directamente proporcional a la urgencia del hotfix.', NULL, NULL, 'build,urgencia,humor');
INSERT INTO memes (id, texto, url, role_id, tags) VALUES (15, 'Se cayó el deploy porque Mercurio está retrógrado… y porque nadie revisó el YAML.', NULL, 3, 'argentina,deploy,devops');

-- Actualizar secuencia (ajustar según la cantidad de datos)
ALTER SEQUENCE roles_id_seq RESTART WITH 6;
ALTER SEQUENCE fragments_id_seq RESTART WITH 21;
ALTER SEQUENCE laws_id_seq RESTART WITH 8;
ALTER SEQUENCE memes_id_seq RESTART WITH 16;
