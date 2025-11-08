public class ExportarDocumento {
    private Documento documento;
    public ExportarDocumento(Documento documento) {
        this.documento = documento;
    }

    public String getDocumento(String contenido) {
        return documento.exportarDocumento(contenido);
    }
}
