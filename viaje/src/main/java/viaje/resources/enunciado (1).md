# 📝 Enunciado: Gestión Logística de Viajes

## Contexto

Una empresa de logística administra distintos **tipos de viajes** para transporte de pasajeros y carga.

Cada viaje puede ser **aéreo, terrestre o marítimo**, y debe registrarse con sus datos generales más los específicos de cada tipo.

## Requisitos del modelo

### 1. Clases

#### `Viaje`

La clase `Viaje` debe ser **abstracta**.

Atributos:

* `String codigo` (alfanumérico, único por viaje).
* `int nroReserva`
* `double precio`
* `int tipo` (1=Aéreo, 2=Terrestre, 3=Marítimo)
* `Cliente cliente`

#### `Aereo`

Debe heredar de `Viaje`.

Atributos:

* `int millasAcumuladas`
* `String codAerolinea`

#### `Terrestre`

Debe heredar de `Viaje`.

Atributos:

* `int provinciasVisitadas`
* `int cantidadPasajeros`

#### `Maritimo`

Debe heredar de `Viaje`.

Atributos:

* `int cantidadContenedores`
* `double costoPorKilo`
* `double pesoTransportado`

#### `Cliente`

Atributos:

* `String nombreEmpresa`
* `String cuit`

---

## 2. Entrada de datos (CSV)

Se recibe un archivo `.csv` ([viajes.csv](https://uv.frc.utn.edu.ar/pluginfile.php/1367374/mod_book/chapter/13920/viajes.csv)) con **N líneas**, donde cada línea representa un viaje.

Cada fila contiene todas las columnas correspondientes a los distintos tipos de viaje.

Los valores de las columnas **no aplicables** a un determinado tipo de viaje se completan con `0`.

---

## 3. Almacenamiento

Los clientes deben almacenarse en un **array de tipo `Cliente[]`**.

Al procesar cada viaje:

* Se debe verificar si el cliente correspondiente ya fue creado.
* Para determinar si un cliente ya existe, se debe utilizar su **CUIT**.
* Si el cliente ya existe, se debe utilizar el objeto `Cliente` previamente creado.
* Si el cliente no existe, se debe crear un nuevo objeto `Cliente` y almacenarlo en el array.
* No debe haber más de un objeto `Cliente` para un mismo CUIT.

Los objetos `Viaje` deberán almacenarse utilizando una estructura basada en **arrays**.

Las clases `Viaje`, `Aereo`, `Terrestre` y `Maritimo` deben implementarse utilizando **herencia**.

La clase `Viaje` debe ser obligatoriamente **abstracta**, por lo que no se deben crear objetos directamente de tipo `Viaje`.

---

# Consignas

Una vez procesados los datos:

### 1. Cantidad de clientes

Mostrar por pantalla la **cantidad única de clientes** cargados.

### 2. Cantidad de cada tipo de viaje

Solicitar y mostrar la cantidad de cada tipo de viaje:

* Aéreo
* Terrestre
* Marítimo

### 3. Totales transportados

Mostrar:

* Cantidad total de pasajeros transportados.
* Cantidad total de millas acumuladas.
* Cantidad total de contenedores transportados.

### 4. Costo total de un viaje marítimo

Implementar un **método de clase** que calcule el costo total de un viaje marítimo mediante:

`costoPorKilo * pesoTransportado`

### 5. Costo acumulado de viajes marítimos

Una vez creado el método anterior, mostrar el **costo acumulado total** de aquellos viajes marítimos que transporten **5 o más contenedores**.
