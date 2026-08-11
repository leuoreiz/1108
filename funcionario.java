public class funcionario{
    protected String nome;
    protected String cpf;
    protected double salario;
    protected String senha; 

    public double getBonificacao(){
        return this.salario * 0.15;
    }

    public boolean autentica (String senha) {
        if (this.senha.equals(senha)) {
            System.out.println("Acesso permitido");
            return true;
        } else {
            System.out.println("Acesso negado!");
            return false;
        }
    }
}