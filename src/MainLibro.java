void main() {
    Libro Quijote = new Libro();

    Quijote.setTitulo("Quijote");
    Quijote.setAutor("Cervantes");
    Quijote.setNumPaginas(200);
    Quijote.setValoracion(8);

    Quijote.mostrarInfo();

    Libro Programacion = new Libro();

    Programacion.setTitulo("Programación");
    Programacion.setAutor("Jose Abad");
    Programacion.setNumPaginas(-4);

    Programacion.mostrarInfo();
}