package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Caixa<String> caixaDeTexto = new Caixa<>();
        caixaDeTexto.guardar("Olá, Generics!");
        String texto = caixaDeTexto.pegar();
        System.out.println("Na caixa de texto tem: " + texto);

        Caixa<Integer> caixaDeNumero = new Caixa<>();
        caixaDeNumero.guardar(100);
        Integer numero = caixaDeNumero.pegar();
        System.out.println("Na caixa de número tem: " + numero);
    }
}
