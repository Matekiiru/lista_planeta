package com.example.listaplanetas;

public class ItemLista {
    private String nome;
    private int imagem;

    public ItemLista(int imagem, String nome) {
        this.imagem = imagem;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "ItemLista{" +
                "nome='" + nome + '\'' +
                '}';
    }

    public int getImagem() {
        return imagem;
    }

    public void setImagem(int imagem) {
        this.imagem = imagem;
    }
}
