public class Pelicula extends MaterialBibliografico {
    private String director;
    private int duracion;

    public Pelicula(String titulo, String id, String director, int duracion) {
        super(titulo, id);
        this.director = director;
        this.duracion = duracion;
    }
    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * 10000 : 0;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Tipo: Pelicula | Director: " + director + " | Duracion: " + duracion);
    }

}