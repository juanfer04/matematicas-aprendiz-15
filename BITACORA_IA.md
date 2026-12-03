# Bitácora de uso de IA

Aprendiz: Juan Felipe Majin Castaño  
Ficha: 3409871  
Aprendiz N.º: 15

## 1. Reglas del contrato del servicio (con mis palabras)

El servicio permite calcular el término y la suma de sucesiones aritméticas y geométricas.

En la sucesión aritmética se recibe el primer término, la diferencia y la cantidad de términos. La cantidad debe estar entre 1 y 10000.

En la sucesión geométrica se recibe el primer término, la razón y la cantidad de términos. La cantidad debe estar entre 1 y 100.

El primer término y la diferencia no pueden superar 1000000 en valor absoluto. La razón no puede superar 10 en valor absoluto.

Los resultados se redondean a dos decimales utilizando HALF_UP.

Si los valores están fuera del rango permitido, se devuelve FUERA_DE_RANGO. Si faltan datos o tienen un tipo incorrecto, se devuelve SOLICITUD_INVALIDA. Ambos errores tienen estado HTTP 400.

## 2. Reglas del contrato del simulador (con mis palabras)

El simulador funciona como un asesor académico que recibe las notas, sus porcentajes y una meta de aprobación. Si no se indica una meta, se utiliza 3.0.

Si los porcentajes suman menos de 100, consulta al proveedor para saber qué nota necesita el estudiante.

Si los porcentajes suman 100 o más, consulta el promedio y determina si el estudiante está aprobado o reprobado.

El simulador no realiza los cálculos matemáticos del proveedor. Utiliza RestClient para comunicarse con el servicio del compañero.

Los errores que maneja son:

- 400: SOLICITUD_INVALIDA.
- 422: DATOS_RECHAZADOS.
- 503: PROVEEDOR_NO_DISPONIBLE.

## 3. Prompts usados (herramienta, prompt, qué acepté y qué rechacé)

Herramienta utilizada: ChatGPT.

Resumen de las solicitudes realizadas:

- Ayúdame a configurar Java 17 y crear los proyectos en Spring Boot.
- Ayúdame a implementar el servicio de sucesiones respetando el contrato asignado.
- Genera pruebas automáticas para comprobar los resultados y errores.
- Ayúdame a implementar el simulador utilizando RestClient.
- Ayúdame a realizar la integración con el servicio de mi compañero.

Acepté las recomendaciones relacionadas con la organización de paquetes, el uso de BigDecimal, las validaciones, las pruebas automáticas y el manejo de errores.

No acepté cambios que alteraran las reglas del contrato o agregaran respuestas que no estaban solicitadas.

## 4. Errores o excesos de la IA y cómo los detecté

Spring Initializr mostraba versiones diferentes a la solicitada. Se corrigió el archivo pom.xml para utilizar Spring Boot 3.5.0.

Una clase de pruebas quedó en src/main en lugar de src/test y fue necesario moverla.

También aparecieron errores por importaciones ambiguas de jsonPath, que se solucionaron utilizando importaciones específicas.

El proveedor temporal quedó incluido por error en un commit y posteriormente se retiró del repositorio.

## 5. Pruebas: qué error introduje a propósito y qué prueba lo detectó

En el servicio de sucesiones modifiqué el cálculo de la suma aritmética para que devolviera cero.

Las pruebas aritmeticaCorrecta, aritmeticaLimiteMinimo y aritmeticaRedondeo detectaron el error.

En el simulador invertí los estados APROBADO y REPROBADO. Las pruebas casoAprobado y casoReprobado detectaron el error.

En ambos proyectos restauré el código correcto y obtuve BUILD SUCCESS.

## 6. Integración con el compañero

Fecha: 03/12/2026.

Compañero: Juan Camilo Vivas Dorado.

Aprendiz: 16.

Dirección del proveedor: http://10.92.223.162:8080

Resultado: integración exitosa.

Inicialmente tuvimos problemas de conexión. Compartimos internet desde mi celular y verificamos las direcciones IP.

El simulador presentó un error 503. Probamos directamente el servicio del compañero y comprobamos que funcionaba.

Reinicié el simulador con la dirección correcta y obtuve el siguiente resultado:

- Estado: EN_CURSO.
- Nota necesaria: 3.23.
- Posible: true.

Se guardaron capturas como evidencia de la integración.

## 7. Reflexión: ¿qué haría distinto la próxima vez?

Revisaría las versiones de Java y Spring Boot antes de comenzar. También organizaría mejor los archivos y revisaría los cambios antes de realizar los commits.

Aprendí que es importante comprobar el código generado por la IA y realizar pruebas para verificar su funcionamiento.

También aprendí a conectar servicios que se ejecutan en computadores diferentes.