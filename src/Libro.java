public class Libro {

    private String titulo;
    private String autor;
    private int numPaginas = -1;
    private int valoracion = -1;

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
    public String getAutor() {
        return autor;
    }

    public void setNumPaginas(int numPaginas) {
        if (numPaginas >0){
            this.numPaginas = numPaginas;
        } else {
            System.out.println("No se puede introducir un número de páginas negativo.");
        }
    }
    public int getNumPaginas() {
        return numPaginas;
    }

    public void setValoracion(int valoracion) {
        if (valoracion >0){
            this.valoracion = valoracion;
        } else {
            System.out.println("No se puede introducir una valoración negativa.");
        }
    }
    public int getValoracion() {
        return valoracion;
    }

    public void mostrarInfo(){
        if ((titulo != null) && (autor != null) && (numPaginas > 0)) {
            System.out.println("El libro " + "'" + titulo + "'" + " de " + autor + " tiene " + numPaginas + " páginas.");

            if (valoracion > -1){
                System.out.println("Además tiene una valoración de " + valoracion + "/10.");
            } else {
                System.out.println("Además decir que este libro no tiene ninguna valoración. Podrías ser el primero.");
            }

        } else {
            System.out.println("No se puede mostrar la información porque no se han introducido todos los datos.");
        }
    }

}
