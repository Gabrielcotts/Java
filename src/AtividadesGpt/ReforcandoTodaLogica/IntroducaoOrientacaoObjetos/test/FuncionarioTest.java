package AtividadesGpt.ReforcandoTodaLogica.IntroducaoOrientacaoObjetos.test;

import AtividadesGpt.ReforcandoTodaLogica.IntroducaoOrientacaoObjetos.dominio.Funcionario;

public class FuncionarioTest {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.setNome("Gabriel Cotts");
        funcionario.setIdade(21);
        funcionario.setSalarios(new double[]{980.41, 1200.23, 1541.87});

        funcionario.imprimirDados();
        funcionario.calcularMediaSalarial();
    }
}
