# Herencia POO · Persona

Ejercicio de laboratorio en Java sobre la herencia de `persona` en `cliente` y `trabajador`. La aplicación de consola permite agregar, buscar, listar, editar y eliminar registros de ambos tipos.

Los registros se guardan en memoria durante la sesión. Cada tipo admite IDs positivos únicos y la edición conserva el ID original.

## Ejecutar

Descarga `herencia-persona.jar` desde [GitHub Releases](https://github.com/James20i789/Herencia-POO.Persona/releases/latest). Requiere Java 21 o posterior.

```bash
java -jar herencia-persona.jar
```

## Compilar y probar

Con JDK 21 y Apache Ant 1.10.3 o posterior, ejecuta desde la raíz del repositorio.

```bash
ant -f aplicacion.xml verificar
java -jar dist/aplicacion/herencia-persona.jar
```

La compilación genera el JAR y verifica las operaciones de registro y el flujo de consola. GitHub Actions ejecuta el mismo proceso y publica el JAR verificado al subir una etiqueta `vX.Y.Z`.

## Autor

<table>
  <tr>
    <td align="center" valign="middle" width="120">
      <a href="https://github.com/James20i789"><img src="https://avatars.githubusercontent.com/u/197356014?v=4" width="92" height="92" alt="Avatar de James Rios"></a>
    </td>
    <td valign="middle">
      <strong>James Rios</strong> · <code>@author JamesRios</code><br>
      Programador en formación | Autor | Práctica de laboratorio - POO .<br><br>
      <a href="https://github.com/James20i789">@James20i789</a> · <a href="https://www.instagram.com/jamechouu.rs__/">Instagram</a> · <a href="https://web.facebook.com/james.alfredo.3979489/">Facebook</a>
    </td>
  </tr>
</table>

<sub>© 2026 James Rios</sub>

---

<div align="center">

⭐ Si este proyecto te resulta útil, no olvides dejar una estrella en el repositorio.

</div>
