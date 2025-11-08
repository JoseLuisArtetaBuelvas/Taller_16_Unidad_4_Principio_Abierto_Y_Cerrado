public class InstanciarExportacionDocumentos {
    public static void main(String[] args) {
        ExportarPDF exportarPDF = new ExportarPDF();
        ExportarDocumento exportarDocumento = new ExportarDocumento(exportarPDF);
        String contenido = "Esto es el contenido del documento";
        String exportarContenido = exportarDocumento.getDocumento(contenido);
        System.out.println("El documento exportado es: " + exportarContenido);
    }
}
