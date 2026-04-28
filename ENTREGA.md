# Documento de entrega - Google Books Bookshelf

## a) Link de Git (público)
- Repositorio: _completar_
- Rama evaluada: `main`
- Commit sugerido para entrega: _completar_

## b) Capturas de pantalla del código
Adjuntar como evidencia, al menos, estas secciones:
1. `app/src/main/java/com/example/marsphotos/network/MarsApiService.kt` - endpoint Retrofit de Google Books.
2. `app/src/main/java/com/example/marsphotos/data/MarsPhotosRepository.kt` - repositorio que separa la capa de datos de la UI.
3. `app/src/main/java/com/example/marsphotos/ui/screens/MarsViewModel.kt` - estado de UI con corrutinas y manejo de carga/error.
4. `app/src/main/java/com/example/marsphotos/ui/screens/HomeScreen.kt` - `LazyVerticalGrid` con portadas y títulos.
5. `app/src/main/java/com/example/marsphotos/model/book.kt` - DTOs de Google Books y mapeo base.

## c) Capturas de pantalla del funcionamiento
Adjuntar como mínimo estas evidencias:
1. Pantalla de carga al iniciar la app.
2. Pantalla principal con la cuadrícula vertical de libros.
3. Tarjeta de libro mostrando portada, título y autor.
4. Pantalla de error y botón de reintento cuando no hay conexión.

## Checklist rápido
- [ ] La app consulta Google Books con Retrofit.
- [ ] Se muestran portadas descargadas de forma asíncrona.
- [ ] Se muestran títulos y autores en una cuadrícula vertical.
- [ ] La UI y la capa de datos están separadas por un repositorio.
- [ ] El repositorio Git es público.
- [ ] Las capturas de código están incluidas.
- [ ] Las capturas de funcionamiento están incluidas.

## Observaciones
- Consulta utilizada: `https://www.googleapis.com/books/v1/volumes?q=jazz+history`
- La app usa `Coil` para cargar imágenes de portada de forma asíncrona.
- Si el profesor pide más detalle, también se pueden adjuntar las pruebas unitarias de `NetworkBooksRepositoryTest` y `MarsViewModelTest`.

