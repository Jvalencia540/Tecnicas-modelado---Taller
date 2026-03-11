public class Revista extends MaterialBibliografico {
    private String periodicidad;
    private int edicion;

    public Revista(String titulo, String id, String periodicidad, int edicion) {
        super(titulo, id);
        this.periodicidad = periodicidad;
        this.edicion = edicion;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * 3000 : 0;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Tipo: Revista | Edición: " + edicion + " | Periodicidad: " + periodicidad);
    }
}