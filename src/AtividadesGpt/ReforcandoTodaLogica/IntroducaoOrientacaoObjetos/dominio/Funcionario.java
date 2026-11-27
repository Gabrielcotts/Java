package AtividadesGpt.ReforcandoTodaLogica.IntroducaoOrientacaoObjetos.dominio;

import java.util.Arrays;

public class Funcionario {
    private String nome;
    private int idade;
    private double[] salarios;

    public double calcularMediaSalarial() {
        double soma = 0;

        if (salarios == null || salarios.length == 0) {
            System.out.println("Salário não pode estar vazio!");
            return 0;
        }

        for (double salario : salarios) {
            soma += salario;
        }

        return soma / salarios.length;
    }

    public void imprimirDados() {
        System.out.println("--- DADOS DO FUNCIONÁRIO ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);

        for (int i = 0; i < salarios.length; i++) {
            System.out.println("Salário " + (i + 1) + ": " + salarios[i]);
        }

        System.out.println("----------------------------");
        System.out.printf("Média salarial: %.2f%n", calcularMediaSalarial());
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        if (idade < 0 ){
            System.out.println("Idade deve ser maior que zero!");
            return;
        }
        this.idade = idade;
    }

    public void setSalarios(double[] salarios) {
        this.salarios = salarios;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double[] getSalarios() {
        return salarios;
    }
}