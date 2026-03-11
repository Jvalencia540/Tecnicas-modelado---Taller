public class Libro extends MaterialBibliografico {
    private String autor;
    private int numPaginas;

    public Libro(String titulo, String id, String autor, int numPaginas) {
        super(titulo, id);
        this.autor = autor;
        setNumPaginas(numPaginas);
    }

    public void setNumPaginas(int numPaginas) {
        if (numPaginas <= 0) throw new IllegalArgumentException("Páginas deben ser > 0");
        this.numPaginas = numPaginas;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * 5000 : 0;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Tipo: Libro | Autor: " + autor + " | Páginas: " + numPaginas);
    }
}