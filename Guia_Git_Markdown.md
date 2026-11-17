# Guía de Git y Markdown

## 1. ¿Qué es GIT?

Git es un sistema de control de versiones. Te permite guardar el historial de cambios de un proyecto, comparar versiones y colaborar con otras personas. Por ejemplo, si modificas un formulario HTML y deja de funcionar, puedes revisar qué cambió desde la última versión que guardaste.

GitHub es una plataforma donde puedes alojar un repositorio Git en línea y compartirlo. Puedes practicar todo el flujo local de esta guía sin una cuenta de GitHub.
Conceptos básicos


| Concepto | Qué significa |
|---|---|
| **Repositorio** | Carpeta del proyecto cuyo historial administra Git. |
| **Área de preparación** (*staging area*) | Lugar donde Git reúne los cambios que seleccionaste para el próximo commit. |
| **Commit** | Versión registrada en el historial con los cambios que preparaste y un mensaje que los describe. |
| **Rama** (*branch*) | Línea de trabajo del proyecto. `main` suele ser la rama principal. |
| **Remoto** | Repositorio alojado en otro lugar, como GitHub. `origin` es el nombre que se le suele dar. |

1. Verifica Git y configura tu identidad
Si ya configuraste tu nombre y correo, puedes pasar al siguiente paso después de verificar la instalación.
``` bash
git --version
git config --global user.name "Tu Nombre"
git config --global user.email "tu.correo@ejemplo.com"
```

Git registra ese nombre y correo como datos de autor en tus commits. La configuración de main se aplica a los repositorios nuevos.

2. Crea un repositorio local
``` bash
mkdir practica-git
cd practica-git
git init
```

`git init` inicializa el repositorio local.


3. Agregar un archivo al area de preparacion (staggin area)

Para agregar todos:
``` bash
git add .
```

Para agregar uno en individual:

``` bash
git add nombre_del_archivo
```

3. Confirmar cambios
``` bash
git commit -m "Mensaje significativo"
```

4. Subir cambios
``` bash
git push
```

5. La primera vez se debe definir el repositorio remoto y la rama principal
``` bash
git remote add origin <URL-del-repositorio>
git push -u origin main
```

6. Traer cambios cambios
``` bash
git pull
```


7. Clonar repositorio
``` bash
git clone <URL-del-repositorio>
```

## 1. ¿Qué es Markdown?

Markdown es un **lenguaje de marcado ligero** que permite dar formato a documentos usando caracteres sencillos de texto. Los archivos suelen tener la extensión `.md` y pueden leerse incluso sin un programa especializado.

Markdown resulta especialmente útil para:

- Elaborar documentación técnica y manuales.
- Crear archivos `README.md` de proyectos de software.
- Redactar apuntes, guías y reportes.
- Documentar repositorios en GitHub o GitLab.
- Preparar contenidos que pueden convertirse a HTML y otros formatos.

> **Importante:** Markdown no es un lenguaje de programación. Es un formato para estructurar documentos.

## 2. ¿Dónde se puede utilizar?

- **Visual Studio Code:** edita archivos `.md` y permite previsualizarlos.
- **GitHub y GitLab:** muestran archivos Markdown como documentos formateados.
- **Obsidian y otras aplicaciones de notas:** utilizan Markdown para organizar información.
- **Generadores de sitios estáticos:** emplean archivos `.md` como fuente de contenido.

### Primer documento

1. Abre Visual Studio Code.
2. Crea un archivo llamado `README.md`.
3. Escribe el contenido siguiente:

```markdown
# Mi primer documento

Hola, este es mi **primer archivo Markdown**.

## Objetivos

- Aprender sintaxis básica.
- Crear documentación técnica.
```

4. Guarda el archivo.
5. En Visual Studio Code utiliza `Ctrl + Shift + V` para abrir la vista previa.

---

## 3. Encabezados y títulos

Los encabezados organizan el documento por niveles jerárquicos. Se utiliza el símbolo `#` seguido de un espacio.

```markdown
# Título principal (nivel 1)
## Sección (nivel 2)
### Subsección (nivel 3)
#### Encabezado nivel 4
##### Encabezado nivel 5
###### Encabezado nivel 6
```

**Buenas prácticas:** usa un solo título principal `#` por documento y respeta el orden de los niveles.

## 4. Formato de texto

| Formato | Sintaxis Markdown | Resultado esperado |
|---|---|---|
| Negrita | `**texto**` | **texto** |
| Cursiva | `*texto*` | *texto* |
| Negrita y cursiva | `***texto***` | ***texto*** |
| Tachado (extensión común) | `~~texto~~` | ~~texto~~ |
| Código en línea | `` `comando` `` | `comando` |

Ejemplo:

```markdown
El archivo **README.md** contiene la *documentación* del proyecto.

Ejecuta `git status` para consultar los cambios.
```

## 5. Párrafos y saltos de línea

Separa los párrafos dejando una **línea en blanco**.

```markdown
Este es el primer párrafo.

Este es el segundo párrafo.
```

Para forzar un salto de línea dentro de un párrafo, puedes terminar la línea con dos espacios o usar un salto compatible con el procesador Markdown.

## 6. Listas

### Listas sin orden

```markdown
- HTML
- CSS
- JavaScript
  - Variables
  - Funciones
```

### Listas numeradas

```markdown
1. Analizar requerimientos.
2. Diseñar la solución.
3. Programar el sistema.
4. Realizar pruebas.
```

### Listas de tareas (GitHub Flavored Markdown)

```markdown
- [x] Crear el repositorio.
- [x] Agregar README.
- [ ] Documentar la instalación.
- [ ] Publicar la versión final.
```

Resultado:

- [x] Crear el repositorio.
- [ ] Documentar la instalación.

## 7. Enlaces

Un enlace utiliza la estructura `[texto visible](URL)`.

```markdown
[Visitar GitHub](https://github.com)
[Guía oficial de Markdown](https://www.markdownguide.org/)
```

También puedes enlazar archivos locales mediante rutas relativas:

```markdown
[Manual del proyecto](docs/manual.md)
```

## 8. Imágenes

La sintaxis de una imagen es `![texto alternativo](ruta_o_URL)`.

```markdown
![Logotipo del proyecto](imagenes/logo.png)
```

El texto alternativo describe la imagen y mejora la accesibilidad. La ruta debe apuntar a una imagen existente.

## 9. Citas

Las citas se escriben usando `>` al inicio de la línea.

```markdown
> La documentación es parte fundamental del desarrollo de software.
>
> Una buena guía facilita el mantenimiento del proyecto.
```

## 10. Líneas horizontales

Utiliza tres guiones para separar secciones:

```markdown
---
```

## 11. Bloques de código

Para incluir código de varias líneas, utiliza tres acentos graves al principio y al final. Puedes indicar el lenguaje para activar el resaltado de sintaxis.

**Ejemplo HTML:**

````markdown
```html
<h1>Bienvenido</h1>
<p>Hola desde HTML.</p>
```
````

**Ejemplo JavaScript:**

````markdown
```javascript
function saludar(nombre) {
  return `Hola, ${nombre}`;
}

console.log(saludar("Ana"));
```
````

**Ejemplo SQL:**

````markdown
```sql
SELECT id, nombre, precio
FROM productos
WHERE precio > 100;
```
````

**Ejemplo Bash:**

````markdown
```bash
git clone https://github.com/usuario/proyecto.git
cd proyecto
git status
```
````

> Los nombres de lenguaje después de los tres acentos graves dependen del editor o plataforma, pero `html`, `javascript`, `sql` y `bash` suelen estar soportados.

## 12. Tablas

Las tablas son una extensión ampliamente soportada (por ejemplo, en GitHub Flavored Markdown).

```markdown
| ID | Producto | Precio |
|---:|---|---:|
| 1 | Teclado | 15000 |
| 2 | Mouse | 8000 |
| 3 | Monitor | 95000 |
```

Resultado:

| ID | Producto | Precio |
|---:|---|---:|
| 1 | Teclado | 15000 |
| 2 | Mouse | 8000 |
| 3 | Monitor | 95000 |

**Alineación:** `:---` izquierda, `:---:` centrado, `---:` derecha.

## 13. Caracteres especiales

Si deseas mostrar un símbolo de Markdown sin aplicarle formato, antepón una barra invertida `\`.

```markdown
\*Este texto no estará en cursiva\*
\# Esto no será un encabezado
```

## 14. Índice y enlaces internos

En plataformas como GitHub puedes enlazar encabezados mediante anclas generadas automáticamente:

```markdown
## Instalación

Consulta [Instalación](#instalación).
```

Las reglas exactas para generar anclas pueden variar entre plataformas, especialmente en títulos con acentos, signos o símbolos.

## 15. README.md de un proyecto de software

Un `README.md` explica el propósito de un proyecto, cómo utilizarlo y cómo contribuir.

**Ejemplo de estructura recomendada:**

````markdown
# Sistema de Gestión de Productos

## Descripción
Aplicación para administrar productos de una tienda.

## Tecnologías
- ASP.NET Core MVC
- C#
- Entity Framework Core
- PostgreSQL

## Requisitos previos
- SDK de .NET instalado.
- Servidor PostgreSQL disponible.

## Instalación
1. Clonar el repositorio.
2. Configurar la cadena de conexión.
3. Restaurar dependencias.
4. Ejecutar las migraciones.
5. Iniciar la aplicación.

## Comandos
```bash
dotnet restore
dotnet ef database update
dotnet run
```

## Funcionalidades
- [x] Listar productos.
- [x] Registrar productos.
- [ ] Generar reportes.

## Autoría
Proyecto académico de Ingeniería en Sistemas.
````

---

## 16. Buenas prácticas

1. Emplea nombres de archivo claros como `README.md`, `INSTALACION.md` o `GUIA_USUARIO.md`.
2. Utiliza encabezados jerárquicos en vez de escribir todo en negrita.
3. Separa secciones y párrafos mediante líneas en blanco.
4. Especifica el lenguaje en los bloques de código.
5. Prefiere enlaces relativos para documentación interna del repositorio.
6. Incluye textos alternativos descriptivos en las imágenes.
7. Verifica el documento en la plataforma donde será publicado.
8. Nunca incluyas contraseñas, claves privadas o datos sensibles en archivos públicos.


## 17. Recursos de consulta

- [CommonMark — especificación](https://spec.commonmark.org/)
- [GitHub — Basic writing and formatting syntax](https://docs.github.com/en/get-started/writing-on-github/getting-started-with-writing-and-formatting-on-github/basic-writing-and-formatting-syntax)
- [Markdown Guide](https://www.markdownguide.org/)
- [Visual Studio Code — Markdown and Visual Studio Code](https://code.visualstudio.com/docs/languages/markdown)

