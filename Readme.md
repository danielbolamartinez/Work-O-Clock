# Work O'Clock

Esta es una aplicación de control horario, consta de tres partes: Servidor, interfaz y base de datos.

## Interfaz

Interfaz diseñada en Android Studio. El empleado pulsa el botón cuando entra y esta manda los datos de fecha y hora al servidor mediante sockets.

La secuencia de acciones de la interfaz es:
 1. El empleado pulsa fichar
 2. Introduce su código

Cuando el empleado vuelve a fichar se entiende que sale, por lo que se manda esta información al servidor.

## Servidor

El servidor corre en Java, se conecta con la interfaz mediante Sockets y actúa de intermediario entre la interfaz y la base de datos.

Recibe la información de la interfaz cuando un empleado ficha, entonces recibe la información de fecha y hora, y calcula si entra o sale, guardando los datos cada vez que ficha.

Usando Hibernate, el servidor es capaz de guardar la información que va recibiendo en la base de datos.

## Base de datos

Recibe todos los fichajes de entrada y salida de todos los empleados, guardando la fecha y la hora, el empleado que ficha y si es entrada o salida.


