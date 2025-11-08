public class ExportarPDF implements Documento {
    @Override
    public String exportarDocumento(String contenido) {
        System.out.println("Exportando como PDF: " + contenido);
        return contenido;
    }
}
