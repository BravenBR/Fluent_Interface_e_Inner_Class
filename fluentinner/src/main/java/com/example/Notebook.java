package com.example;

public class Notebook {
    private final String processador;
    private final String memoriaRam;
    private final String unidadeArmazenamento;
    private final String placaVideo;
    private final String sistemaOperacional;

    private Notebook(NotebookBuilder builder) {
        this.processador = builder.processador;
        this.memoriaRam = builder.memoriaRam;
        this.unidadeArmazenamento = builder.unidadeArmazenamento;
        this.placaVideo = builder.placaVideo;
        this.sistemaOperacional = builder.sistemaOperacional;
    }

    public String getProcessador() { return processador; }
    public String getMemoriaRam() { return memoriaRam; }
    public String getUnidadeArmazenamento() { return unidadeArmazenamento; }
    public String getPlacaVideo() { return placaVideo; }
    public String getSistemaOperacional() { return sistemaOperacional; }

    @Override
    public String toString() {
        return "Notebook [\n" +
                "  Processador='" + processador + "',\n" +
                "  Memória RAM='" + memoriaRam + "',\n" +
                "  Armazenamento='" + unidadeArmazenamento + "',\n" +
                "  Placa de Vídeo='" + placaVideo + "',\n" +
                "  SO='" + sistemaOperacional + "'\n" +
                ']';
    }

    public static NotebookBuilder builder() {
        return new NotebookBuilder();
    }

    public static class NotebookBuilder {
        private String processador;
        private String memoriaRam;
        private String unidadeArmazenamento;
        private String placaVideo;
        private String sistemaOperacional;

        public NotebookBuilder comProcessador(String processador) {
            this.processador = processador;
            return this;
        }

        public NotebookBuilder comMemoriaRam(String memoriaRam) {
            this.memoriaRam = memoriaRam;
            return this;
        }

        public NotebookBuilder comUnidadeArmazenamento(String unidadeArmazenamento) {
            this.unidadeArmazenamento = unidadeArmazenamento;
            return this;
        }

        public NotebookBuilder comPlacaVideo(String placaVideo) {
            this.placaVideo = placaVideo;
            return this;
        }

        public NotebookBuilder comSistemaOperacional(String sistemaOperacional) {
            this.sistemaOperacional = sistemaOperacional;
            return this;
        }

        public Notebook construir() {
            return new Notebook(this);
        }
    }
}