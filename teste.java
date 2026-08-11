public class teste {
    public static void main (String[] args) {
        gerente coord = new gerente();
        coord.nome = "Araci da Silva";
        coord.salario = 10000;
        coord.numeroDeFuncionariosGerenciados =  10;
        System.out.println(coord);

        gerente coord1 = new gerente();
        coord1.nome = "Jose teixeira";
        coord1.salario = 8000;
        coord1.numeroDeFuncionariosGerenciados = 5;

        operador porteiro new operador();
        porteiro.nome = "Escobar";
        porteiro.salario = 1500;
        fin.computa_bonus(coord);
        fin.computa_bonus(coord1);
        fin.computa_bonus(porteiro);

        System.out.println(fin.get_total_bonus());
    }
}
