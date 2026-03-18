# Tarea 3

## Descripción del Proyecto
Esta aplicación fue desarrollada en Android Nativo (Kotlin) con el objetivo de demostrar la integración de servicios backend mediante una arquitectura cliente-servidor profesional.

La app permite el registro y autenticación de usuarios consumiendo una API REST desarrollada en Flask, con persistencia de datos en PostgreSQL mediante contenedores de Docker.

La interfaz presenta una estética personalizada en tonos lila y una pantalla de bienvenida temática con Cinnamoroll.

---

## Arquitectura y Componentes

Para cumplir con los requerimientos técnicos de comunicación y persistencia, se implementó la siguiente pila tecnológica:

| Elemento Requerido | Implementación Tecnológica |
|-------------------|--------------------------|
| Lenguaje Base     | Kotlin (Android SDK)     |
| Cliente HTTP      | Retrofit 2 + Gson Converter |
| Backend REST      | Python Flask (Dockerized) |
| Base de Datos     | PostgreSQL (Dockerized)  |
| IP de Conexión    | http://10.0.2.2:5000 (Puente AVD) |

---

## Estructura de la Aplicación

La aplicación se compone de 4 cosas funcionales:

- Verificación: Petición GET automática al endpoint raíz para validar el túnel de conexión.
- Registro: Envío de credenciales vía POST al endpoint /register.
- Autenticación: Validación de usuario y navegación mediante Intents.
- Resiliencia: Captura de excepciones de red para evitar cierres inesperados.

---

## Instrucciones de Ejecución

### 1. Levantamiento del Backend
elegir una ubicación para clonar el repo, en mi caso dentro de "C:\MovilesNativasEstef"

Clonar el repositorio:
```bash
git clone https://github.com/gabrielhuav/Flask-Compose-Login-API.git

```
---
### 2. Navegar a la carpeta 
na vegar hacia donde esta ubicado "C:\MovilesNativasEstef\moviles_backend\Flask-Compose-Login-API\Docker-Flask\ORM"
```bash
cd "C:\MovilesNativasEstef\moviles_backend\Flask-Compose-Login-API\Docker-Flask\ORM"
```
---
### 3. Ejecutar el contenedor
```bash
docker compose up --build
```
---
### 4. El servidor esta activo cuando se visualice:
```bash
* Running on http://0.0.0.0:5000
```
---
### 5. Ejecución de la App Android

- Crear un nuevo proyecto en Android Studio.

- Sincronizar Gradle para instalar Retrofit y Gson.

- Asegurar que el AndroidManifest.xml incluya:

- Permiso de Internet

- usesCleartextTraffic="true"

- Ejecutar en el emulador (AVD).