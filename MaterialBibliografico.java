public abstract class MaterialBibliografico {
    private String titulo;
    private String id;

    public MaterialBibliografico(String titulo, String id) {
        setTitulo(titulo);
        setId(id);
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        this.titulo = titulo;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede estar vacío.");
        }
        this.id = id;
    }

    public String getTitulo() { return titulo; }
    public String getId() { return id; }

    public abstract double calcularMulta(int diasRetraso);
    
    public void mostrarInformacion() {
        System.out.print("ID: " + id + " | Título: " + titulo);
    }
}