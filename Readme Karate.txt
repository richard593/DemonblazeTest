Este proyecto ejecuta la prueba automatizada de servicios REST (APIs) para las funcionalidades de registro (signup) y login en la plataforma Demonblaze. El script evalúa de forma secuencial la creación de un nuevo usuario único, la restricción al intentar duplicar un usuario existente, la validación de credenciales correctas con generación de token de autenticación y el bloqueo controlado ante contraseñas o usuarios erróneos.

1. Empezamos verificando la versión de Java que tenemos instalado escribiendo en la terminal: java -version, y en caso de no tenerlo, instalar el JDK (versión 17 o superior recomendada).

2. El siguiente paso es verificar de igual manera qué versión de Maven tenemos con mvn -version. En caso de no tenerlo, descargar Maven desde https://maven.apache.org/download.cgi, instalarlo y finalmente agregar la ruta de la carpeta bin a las variables de entorno del sistema (PATH).

3. Instalar un IDE, en este caso instalamos IntelliJ IDEA Community. Lo descargamos desde https://www.jetbrains.com/idea/download/ y lo ejecutamos siguiendo los pasos del asistente de instalación de Windows.

4. Para poner a correr única y exclusivamente las pruebas de la API rest sin mezclar la automatización web, ejecute el siguiente comando especializado en la terminal: mvn clean test -Dtest=ApiIT

5. Verificar que la ejecución se realice con éxito. Observará en la consola de IntelliJ cómo el motor de Karate se activa en milisegundos, levanta el hilo de ejecución y dispara de forma secuencial las 4 peticiones POST hacia los servidores de la página web, mostrando en tiempo real los JSON enviados y las respuestas recibidas.

7. Para la revisión del reporte gráfico interactivo generado por Karate, ingresar a la carpeta del proyecto desde su explorador de archivos, navegue a la ruta interna: target/karate-reports/ y abra el archivo 'karate-summary.html' en cualquier navegador web. Este le mostrará un dashboard limpio con el estado detallado de aprobación de cada escenario HTTP.