### Proyecto
# conciliacion-bancaria

Este proyecto tiene la función de facilitar al cliente comprobar los datos relacionados entre dos hojas de cálculo **.csv**.
De ahí que la distribución de la información sea a través de dos columnas en las que se muestran las tablas de ambos archivos. Como se puede ver, la aplicación está pensada desde un principio para ver la información tanto de un archivo proveniente de la aplicación Séneca y una aplicación bancaria *actualmente* genérica (algo que se modificará a futuro).

La aplicación está pensada para hacer tres acciones:
- Subir al proyecto dos archivos de tipo **.csv**: **localhost:8080/**
- Ver todos los datos clasificados por importe: **localhost:8080/all**
- Ver los datos clasificados por importe, pero solo aquellos que no tengan el mismo número filas en ambas tablas: **localhost:8080/incompletes**
*Actualmente ambos comparten la misma lógica, ya que la acción de mostrar solo los datos desiguales se hace a través del archivo **.html** mediante **thymeleaf**.*

Algo importante también a tener en cuenta, es que al estar pensado específicamente para archivos provenientes de Séneca y de un banco cualquiera, el tipo la cantidad de columnas en estos archivos es bastante estricta, lo que puede resultar limitante para el cliente. Para ayudar en este apartado, se desarrollará la funcionalidad para manejar excepciones más adelante.