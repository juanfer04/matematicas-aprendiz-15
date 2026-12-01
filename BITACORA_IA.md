\# Bitácora de uso de IA



Aprendiz: Juan Felipe Majin Castaño



Ficha: 3409871



Aprendiz N.°: 15



\## 1. Reglas del contrato del servicio (con mis palabras)



El servicio permite calcular el término y la suma de sucesiones aritméticas y geométricas.



En la sucesión aritmética se recibe el primer término, la diferencia y la cantidad de términos. La cantidad debe estar entre 1 y 10000.



En la sucesión geométrica se recibe el primer término, la razón y la cantidad de términos. La cantidad debe estar entre 1 y 100.



El primer término y la diferencia no pueden superar 1000000 en valor absoluto. La razón no puede superar 10 en valor absoluto.



Los resultados se redondean a dos decimales utilizando HALF\_UP.



Si los valores están fuera del rango permitido, se devuelve FUERA\_DE\_RANGO. Si faltan datos o son incorrectos, se devuelve SOLICITUD\_INVALIDA. Ambos errores tienen estado HTTP 400.



\## 2. Reglas del contrato del simulador (con mis palabras)



Pendiente.



\## 3. Prompts usados (herramienta, prompt, qué acepté y qué rechacé)



Herramienta: ChatGPT.



Utilicé la IA como guía para configurar Java 17, crear el repositorio y configurar los dos proyectos Spring Boot.



También solicité ayuda para implementar el servicio de sucesiones, realizar las validaciones, probar los endpoints y crear las pruebas automáticas con JUnit 5 y MockMvc.



Acepté las soluciones que funcionaron correctamente y que respetaban las reglas del contrato.



\## 4. Errores o excesos de la IA y cómo los detecté



Spring Initializr no mostraba versiones de Spring Boot 3. Se ajustaron los archivos pom.xml para utilizar Spring Boot 3.5.0.



Durante la creación de las pruebas, el archivo SucesionesControllerTest.java quedó en la carpeta principal. Maven mostró errores relacionados con JUnit y MockMvc. Se solucionó moviendo el archivo a src/test/java.



También se presentaron errores al agregar nuevas pruebas. Se reorganizó el código completo de la clase y se ejecutaron nuevamente las pruebas.



\## 5. Pruebas: qué error introduje a propósito y qué prueba lo detectó



Cambié intencionalmente la fórmula de la suma aritmética para que devolviera cero.



Las pruebas que detectaron el error fueron:



\- aritmeticaCorrecta

\- aritmeticaLimiteMinimo

\- aritmeticaRedondeo



Se obtuvo BUILD FAILURE con tres pruebas fallidas.



Después restauré la fórmula original y ejecuté nuevamente las pruebas, obteniendo BUILD SUCCESS.



También agregué pruebas para comprobar los límites, los tipos de datos incorrectos, los valores negativos y el redondeo.



\## 6. Integración con el compañero (fecha, dirección, resultado, problemas)



Pendiente.



\## 7. Reflexión: ¿qué haría distinto la próxima vez?



Pendiente.

