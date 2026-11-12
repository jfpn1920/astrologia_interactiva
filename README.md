<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Astrolog%C3%ADa%20interactiva&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>astrología interactiva</b>, fue desarrollado en <b>java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de perfiles astrológicos desde la consola. El programa cuenta con un menú principal de siete opciones que permite <b>registrar, editar, listar, buscar, eliminar y consultar estadísticas</b> de los perfiles registrados. Cada perfil almacena datos como el nombre, la fecha de nacimiento, el signo zodiacal, el elemento, la modalidad, el planeta regente, la compatibilidad, el nivel de compatibilidad, las características y el estado, utilizando diez arreglos con una capacidad máxima de <b>10 perfiles durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y organizar registros. También se implementaron análisis estadísticos para identificar los valores más frecuentes y clasificar los estados de los perfiles. Este proyecto permite poner en práctica los conocimientos adquiridos en java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar perfil

<p align="justify">La opción <b>1) registrar perfil</b> permite almacenar un nuevo perfil astrológico en el sistema. Antes de realizar el registro, el programa comprueba que la cantidad de perfiles almacenados sea menor a <b>10</b>, utilizando la condición <b>total &lt; nombres.length</b>. Si existe espacio disponible, genera el identificador mediante la variable <b>id</b>, utilizando la operación <b>total + 1</b>, y muestra el número correspondiente al nuevo perfil. Después, solicita el <b>nombre, fecha de nacimiento, signo zodiacal, elemento, modalidad, planeta regente, compatibilidad, nivel de compatibilidad, característica y estado</b>. Los datos se almacenan en la posición correspondiente de sus respectivos arreglos. Finalmente, incrementa la variable <b>total</b> en uno y muestra el mensaje <b>"perfil registrado correctamente."</b>. Si se alcanza la capacidad máxima, presenta el mensaje <b>"no hay espacio para registrar más perfiles."</b>, impidiendo almacenar otro registro.</p>

### ✏️ Editar perfil

<p align="justify">La opción <b>2) editar perfil</b> permite modificar la información de un perfil astrológico registrado. Primero, el programa comprueba si existen perfiles almacenados mediante la variable <b>total</b>. Si no hay registros, muestra el mensaje <b>"no existen perfiles registrados."</b>. En caso contrario, presenta una lista con el ID, nombre, fecha de nacimiento, signo, elemento, modalidad, planeta regente, compatibilidad, nivel de compatibilidad, característica y estado de cada perfil. Después, solicita el ID del perfil que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idEditar &gt;= 1 y idEditar &lt;= total</b>. Si la selección es válida, calcula la posición correspondiente utilizando <b>idEditar - 1</b> y solicita el nuevo nombre, fecha de nacimiento, signo zodiacal, elemento, modalidad, planeta regente, compatibilidad, nivel de compatibilidad, característica y estado. Los nuevos datos se almacenan directamente en los diez arreglos correspondientes. Finalmente, muestra el mensaje <b>"perfil actualizado correctamente."</b>. Si el ID introducido no corresponde a un perfil registrado, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar perfiles

<p align="justify">La opción <b>3) listar perfiles</b> permite visualizar todos los perfiles astrológicos registrados actualmente en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"no existen perfiles registrados."</b>. Si hay perfiles disponibles, muestra el título <b>"lista de perfiles astrológicos"</b> y utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta la cantidad total de perfiles registrados. Durante el recorrido, muestra el ID calculado mediante <b>i + 1</b>, junto con el nombre, fecha de nacimiento, signo, elemento, modalidad, planeta regente, compatibilidad, nivel de compatibilidad, característica y estado de cada perfil. Esta función facilita consultar los registros existentes sin necesidad de buscar cada perfil individualmente.</p>

### 🔎 Buscar perfil

<p align="justify">La opción <b>4) buscar perfil</b> permite localizar un perfil astrológico mediante su identificador. Primero, el programa comprueba si existen perfiles registrados. Si no hay información almacenada, muestra el mensaje <b>"no existen perfiles registrados."</b>. En caso contrario, presenta el apartado <b>"búsqueda de perfil"</b> y solicita el ID que se desea buscar. Después, comprueba que el identificador esté dentro del rango permitido mediante la condición <b>idBusqueda &gt;= 1 y idBusqueda &lt;= total</b>. Si el ID es válido, calcula la posición utilizando <b>idBusqueda - 1</b> y muestra la información completa del perfil encontrado, incluyendo el nombre, fecha de nacimiento, signo, elemento, modalidad, planeta regente, compatibilidad, nivel de compatibilidad, característica y estado. Si el identificador no corresponde a un perfil registrado, presenta el mensaje <b>"ID no encontrada."</b>. La búsqueda se realiza mediante el acceso directo a la posición del arreglo, sin utilizar un ciclo para recorrer los registros.</p>

### 🗑️ Eliminar perfil

<p align="justify">La opción <b>5) eliminar perfil</b> permite eliminar un perfil astrológico registrado mediante su identificador. Antes de comenzar, el programa comprueba que existan perfiles almacenados. Si no hay registros, muestra el mensaje <b>"no existen perfiles registrados."</b>. Si existen perfiles disponibles, presenta una lista con sus respectivos datos e identificadores. Después, solicita el ID del perfil que se desea eliminar y comprueba que esté dentro del rango permitido mediante la condición <b>idEliminar &gt;= 1 y idEliminar &lt;= total</b>. Si el identificador es válido, calcula la posición correspondiente utilizando <b>idEliminar - 1</b> y comienza el proceso de eliminación. Para mantener los registros organizados, utiliza un ciclo <b>for</b> controlado por la variable <b>i</b>, que desplaza una posición hacia atrás los datos de los perfiles posteriores en los diez arreglos: <b>nombres, fechasNacimiento, signos, elementos, modalidades, planetasRegentes, compatibilidades, nivelesCompatibilidad, caracteristicas y estados</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"perfil eliminado correctamente."</b>. Si el ID introducido no corresponde a un perfil registrado, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 📊 Mostrar resumen

<p align="justify">La opción <b>6) mostrar resumen</b> permite consultar estadísticas generales sobre los perfiles astrológicos registrados. Primero, el programa comprueba si existen registros mediante la variable <b>total</b>. Si no hay perfiles almacenados, muestra el mensaje <b>"no existen perfiles registrados."</b>. En caso contrario, inicializa cinco contadores para clasificar los estados de los perfiles: <b>activos, inactivos, consultados, pendientes y otrosEstados</b>. Mediante un ciclo <b>for</b>, recorre el arreglo <b>estados</b> y utiliza las condiciones <b>if</b> y <b>else if</b> junto con el método <b>equalsIgnoreCase()</b> para identificar cada categoría sin distinguir entre mayúsculas y minúsculas. Después, realiza seis análisis estadísticos para determinar el <b>signo zodiacal, elemento, modalidad, planeta regente, compatibilidad y nivel de compatibilidad más frecuentes</b>. Para cada análisis utiliza ciclos <b>for</b> anidados, contadores individuales y comparaciones mediante <b>equalsIgnoreCase()</b>, actualizando el resultado cuando encuentra una cantidad de coincidencias mayor a la registrada anteriormente. Finalmente, muestra el total de perfiles registrados, los seis resultados de frecuencia y los cinco contadores de estados. Cuando existen valores con la misma frecuencia máxima, conserva el primero que encuentra durante el recorrido, debido a que la actualización se realiza únicamente cuando la nueva cantidad es mayor.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>7) salir</b> está destinada a finalizar la ejecución del programa y muestra el mensaje <b>"gracias por utilizar astrología interactiva."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras la opción seleccionada sea diferente de <b>7</b>, mediante la condición <b>opcion != 7</b>. Cuando el usuario selecciona esta opción, el ciclo termina y el programa ejecuta la instrucción <b>entrada.close()</b>, que cierra el objeto <b>Scanner</b> utilizado para recibir los datos introducidos por el usuario.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de perfiles registrados, generar y consultar identificadores, seleccionar las posiciones de los arreglos, recorrer los registros y realizar los diferentes análisis estadísticos. También se utilizan variables para contar las coincidencias de cada categoría y almacenar los resultados más frecuentes. Cada variable cumple una función específica dentro de las operaciones de gestión de perfiles astrológicos.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **total:** Almacena la cantidad actual de perfiles registrados.

🆔 **id:** Genera el identificador del nuevo perfil mediante la operación `total + 1`.

✏️ **idEditar:** Almacena el identificador del perfil que se desea modificar.

🔎 **idBusqueda:** Almacena el identificador del perfil que se desea buscar.

🗑️ **idEliminar:** Almacena el identificador del perfil que se desea eliminar.

📍 **posicion:** Almacena la posición del arreglo correspondiente al identificador seleccionado.

🔄 **i:** Funciona como contador para recorrer los arreglos y participar en los análisis estadísticos.

🔁 **j:** Controla los ciclos internos utilizados para comparar los valores de los perfiles y calcular sus frecuencias.

📈 **activos, inactivos, consultados, pendientes y otrosEstados:** Almacenan las cantidades de perfiles correspondientes a cada categoría de estado.

⭐ **signoMayor, elementoMayor, modalidadMayor, planetaMayor, compatibilidadMayor y nivelMayor:** Almacenan los valores que presentan la mayor frecuencia en sus respectivos análisis.

🔢 **cantidadSignoMayor, cantidadElementoMayor, cantidadModalidadMayor, cantidadPlanetaMayor, cantidadCompatibilidadMayor y cantidadNivelMayor:** Almacenan las cantidades máximas de coincidencias encontradas durante los análisis estadísticos.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan diez arreglos relacionados con la información de cada perfil astrológico. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar los datos correspondientes a una misma persona. Por ejemplo, la información de un perfil almacenado en la posición <b>0</b> se encuentra distribuida entre <b>nombres[0], fechasNacimiento[0], signos[0], elementos[0], modalidades[0], planetasRegentes[0], compatibilidades[0], nivelesCompatibilidad[0], caracteristicas[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los perfiles de manera ordenada.</p>

📝 **nombres[10]:** Almacena los nombres de las personas registradas.

📅 **fechasNacimiento[10]:** Almacena las fechas de nacimiento de los perfiles.

♈ **signos[10]:** Almacena los signos zodiacales correspondientes a cada perfil.

🌍 **elementos[10]:** Almacena los elementos astrológicos.

🔄 **modalidades[10]:** Almacena las modalidades de los signos zodiacales.

🪐 **planetasRegentes[10]:** Almacena los planetas regentes de cada perfil.

🤝 **compatibilidades[10]:** Almacena la información sobre las compatibilidades astrológicas.

📊 **nivelesCompatibilidad[10]:** Almacena los niveles de compatibilidad de los perfiles.

📖 **caracteristicas[10]:** Almacena las características correspondientes a cada perfil.

📌 **estados[10]:** Almacena los estados actuales de los perfiles registrados.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b>, <b>else if</b> y <b>else</b> para comprobar si existe espacio disponible antes de registrar un perfil, verificar si hay información almacenada antes de realizar determinadas operaciones, validar los identificadores seleccionados para editar, buscar o eliminar perfiles y clasificar los estados durante la generación del resumen. También se utilizan condiciones para determinar si un valor presenta una frecuencia mayor que la cantidad registrada anteriormente. Estas estructuras permiten que el programa ejecute diferentes instrucciones según las condiciones y los resultados de cada operación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do-while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar los perfiles registrados, presentar sus datos antes de editarlos o eliminarlos, y desplazar los registros durante la eliminación. También se utilizan ciclos <b>for</b> anidados en los seis análisis estadísticos para comparar los valores almacenados y calcular cuántas veces aparece cada categoría. Por otro lado, el ciclo <b>do-while</b> mantiene activo el menú principal y permite ejecutar las diferentes operaciones hasta que el usuario selecciona la opción <b>7) salir</b>.</p>

### 🎯 Estructura según

<p align="justify">El programa utiliza la estructura de selección <b>switch</b> para evaluar el valor almacenado en la variable <b>opcion</b> y ejecutar el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar perfil, editar perfil, listar perfiles, buscar perfil, eliminar perfil, mostrar resumen o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"opción no válida."</b> cuando el usuario introduce un número que no coincide con ninguna de las opciones definidas en el menú principal.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la creación de arreglos mediante la instrucción <b>new String[10]</b> para establecer la capacidad de almacenamiento de la información de los perfiles astrológicos. Se definieron <b>10 posiciones</b> para cada uno de los diez arreglos, lo que permite administrar hasta diez perfiles durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la primera posición y la cantidad actual de perfiles registrados. Además, se utiliza <b>nombres.length</b> para consultar la capacidad del arreglo y comprobar si existe espacio disponible antes de realizar un nuevo registro.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un perfil para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y continúa mientras <b>i &lt; total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los diez arreglos: <b>nombres, fechasNacimiento, signos, elementos, modalidades, planetasRegentes, compatibilidades, nivelesCompatibilidad, caracteristicas y estados</b>. Después, la variable <b>total</b> disminuye en uno para actualizar la cantidad de perfiles registrados. De esta manera, los perfiles posteriores ocupan las posiciones anteriores y se mantiene organizado el conjunto de registros activos. La última posición no se limpia explícitamente, pero queda fuera del rango controlado por la variable <b>total</b>.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>crud</b> se implementaron mediante las opciones del menú principal, permitiendo administrar los perfiles astrológicos registrados. La operación <b>crear</b> corresponde a <b>registrar perfil</b>, donde se introducen los datos de una nueva persona; <b>leer</b> se realiza mediante las opciones <b>buscar perfil, listar perfiles y mostrar resumen</b>; <b>actualizar</b> corresponde a <b>editar perfil</b>, donde se modifican los datos de un perfil existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar perfil</b>. Estas operaciones utilizan variables, arreglos, estructuras condicionales y ciclos repetitivos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./astrologia_interactiva.png" alt="diagrama de flujo de astrologia interactiva" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen perfiles registrados

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar, eliminar y mostrar resumen</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen perfiles registrados, muestra el mensaje <b>"no existen perfiles registrados."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema se encuentra vacío.</p>

### ⚠️ Capacidad máxima de perfiles

<p align="justify">Esta validación se utiliza durante el registro de nuevos perfiles para controlar la capacidad máxima de los arreglos. El programa comprueba si <b>total &gt;= nombres.length</b> antes de permitir agregar un nuevo registro. Si existe espacio disponible, genera el identificador, solicita los diez datos del perfil y los almacena en sus respectivos arreglos. En caso contrario, muestra el mensaje <b>"no hay espacio para registrar más perfiles."</b>, impidiendo superar la capacidad máxima de diez perfiles.</p>

### ❌ Identificador no encontrado

<p align="justify">Esta validación se utiliza durante las operaciones de <b>editar, buscar y eliminar perfiles</b>. El programa comprueba que el identificador introducido sea mayor o igual a <b>1</b> y menor o igual a la cantidad de perfiles registrados mediante las condiciones correspondientes a cada operación. Si el ID se encuentra dentro del rango permitido, calcula su posición utilizando <b>ID - 1</b> y realiza la operación solicitada. Si el identificador no corresponde a un perfil registrado, muestra el mensaje <b>"ID no encontrada."</b>. Esta comprobación evita acceder a posiciones que no corresponden a registros activos.</p>

### 🔢 Clasificación de estados

<p align="justify">Esta validación se utiliza durante la generación del resumen estadístico. El programa recorre el arreglo <b>estados</b> y utiliza el método <b>equalsIgnoreCase()</b> para identificar los perfiles clasificados como <b>Activo, Inactivo, Consultado y Pendiente</b>. Si un estado no coincide con ninguna de estas categorías, incrementa el contador <b>otrosEstados</b>. De esta manera, todos los perfiles registrados se incluyen en alguna de las cinco categorías, sin distinguir entre letras mayúsculas y minúsculas.</p>

### ⚠️ Opción no válida

<p align="justify">La estructura <b>switch</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"opción no válida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las siete opciones definidas en el menú principal. Esta condición permite informar al usuario cuando selecciona una opción incorrecta sin ejecutar ninguna de las operaciones disponibles.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de perfiles astrológicos en <b>java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información mediante arreglos paralelos, así como realizar análisis estadísticos utilizando ciclos anidados y comparaciones de cadenas. De esta manera, se establece una base para desarrollar sistemas de gestión más completos utilizando otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20astrolog%C3%ADa%20interactiva&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>