# Smartphone

## Descripcion

Este proyecto consiste en la creacion de varias clases e interfaces para practicar la programacion orientada a objetos en Java mediante herencia, implementacion de interfaces, encapsulamiento e instanciacion de objetos.

El objetivo es crear un Smartphone que pueda realizar llamadas, hacer fotografias y activar una alarma.

#### Estructura del proyecto

- Phone.java: contiene la clase Phone, sus atributos, constructor, metodos y getters.
- Smartphone.java: contiene la clase Smartphone, que hereda de Phone e implementa las interfaces Camera y Clock.
- Camera.java: contiene la interfaz Camera con el metodo takePicture().
- Clock.java: contiene la interfaz Clock con el metodo ringAlarm().
- Main.java: contiene el metodo principal para crear una instancia de Smartphone y comprobar su funcionamiento.

#### Conceptos aplicados

- Atributos: variables que representan las caracteristicas de un objeto.
- Constructor: permite inicializar los atributos al crear un objeto.
- Encapsulamiento: permite proteger los atributos mediante el modificador private y acceder a ellos mediante getters.
- Herencia: permite que Smartphone herede los atributos y metodos de Phone.
- Interfaces: permiten definir comportamientos que una clase debe implementar.
- Implementacion de interfaces: Smartphone implementa Camera y Clock para poder hacer fotografias y activar una alarma.
- Instanciacion: creacion de un objeto a partir de una clase.
- Polimorfismo: permite utilizar el mismo objeto Smartphone mediante diferentes tipos de referencia (Phone, Camera y Clock).

#### Comprobacion del funcionamiento

Desde el main se realizan las siguientes operaciones:

1. Se crea una instancia de Smartphone con la marca Samsung y el modelo flip8.
2. Se consultan sus atributos mediante los getters.
3. Se utiliza una referencia de tipo Phone para realizar una llamada.
4. Se utiliza una referencia de tipo Camera para hacer una fotografia.
5. Se utiliza una referencia de tipo Clock para activar una alarma.

Las tres referencias apuntan al mismo objeto Smartphone, sin necesidad de crear diferentes instancias.

#### Resultado de la ejecucion

Se ha ejecutado el programa desde IntelliJ IDEA y el resultado obtenido en consola ha sido:

```text
Smartphone: Samsung flip8
Llamando a: +34456788642
Haciendo una foto
Esta sonando una alarma
```

La ejecucion finaliza correctamente y se comprueba que las tres funcionalidades se ejecutan como se esperaba.

#### Tecnologias

- Java 21
- IntelliJ IDEA