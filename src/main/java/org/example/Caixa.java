package org.example;

public class Caixa <T>{
    private T conteudo;

    public void guardar(T objeto){
        this.conteudo = objeto;
    }

    public T pegar(){
        return this.conteudo;
    }
}
