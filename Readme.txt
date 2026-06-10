Este proyecto ejecuta la prueba automatizada del flujo de compra completo 
en la plataforma Demoblaze, seleccionando dos productos específicos 
("Samsung galaxy s6" y "Nokia lumia 1520"), ingresando al carrito, completando 
el formulario de checkout y validando la confirmación de pago exitosa.

1. Empezamos con verificando la versión de Java que tenemos instalado escribiendo en terminal: java -version, y en caso de tener instalar el JDK.

2. El siguiente paso es verificar de igual manera que versión de Maven tenemos con
mvn -version, en caso de tenerlo instalar Maven desde https://maven.apache.org/download.cgi e instalarlo, el paso final es agregar la carpeta bin al PATH.

3. Instalar un IDE, en este caso instalamos Intellij IDEA Community, como cualquier programa, lo descargamos desde https://www.jetbrains.com/idea/download/ y lo ejecutamos como cualquier archivo ejecutable de Windows.

4. Ahora con todo listo en el terminal escribimos mvn clean verify en la terminal del IDE, en este caso IntelliJ IDEA, la cual limpia ejecuciones anteriores y compila el código fuente, ejecutas las pruebas  y verifica la calidad de los paquetes.

5. Para asegurarse de limpiar memorias caché anteriores y compilar el código limpio, ejecute el siguiente comando: mvn clean test-compile.


6. Verificar que la ejecución sea exitosa, para esto nos sale una pantalla en donde debemos dar autorización al IDE abrir el navegador y observamos como se realiza navegación por la tienda, añade secuencialmente el "Samsung galaxy s6" y  el "Nokia lumia 1520" lidiando autónomamente con los pop-ups nativos de la web, ingresa al carrito de compras, digita los campos del formulario y finaliza la orden.

7. Para la revisión del reporte es necesario ingresar a la carpeta del proyecto en su explorador de archivos, navegue a la ruta: target/site/serenity/ y buscar el archivo 'index.html', con este se puede visualizar el dashboard interactivo con gráficos de rendimiento, pasos detallados en lenguaje natural y evidencias/capturas del estado de la prueba.
