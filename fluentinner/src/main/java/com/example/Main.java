package com.example;

public class Main {
    public static void main(String[] args) {
        Notebook meuNotebook = Notebook.builder()
                .comProcessador("Intel Core i7 13700H")
                .comMemoriaRam("32GB DDR5")
                .comUnidadeArmazenamento("1TB NVMe SSD")
                .comPlacaVideo("NVIDIA RTX 4060 8GB")
                .comSistemaOperacional("Windows 11 Pro")
                .construir();

        System.out.println("Notebook montado com sucesso:");
        System.out.println(meuNotebook);
    }
}