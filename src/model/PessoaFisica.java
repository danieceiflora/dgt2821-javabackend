package model;

// O "extends" indica que PessoaFisica herda tudo de Pessoa
public class PessoaFisica extends Pessoa {
    private String cpf;
    private int idade;

    // Construtor padrão
    public PessoaFisica() {
        super(); // Chama o construtor da classe mãe
    }

    // Construtor completo
    public PessoaFisica(int id, String nome, String cpf, int idade) {
        super(id, nome); // Envia o ID e o Nome para o construtor da classe Pessoa
        this.cpf = cpf;
        this.idade = idade;
    }

    // Getters e Setters específicos
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Polimorfismo: Sobrescreve o método exibir() para mostrar também o CPF e Idade
    @Override
    public void exibir() {
        super.exibir(); // Executa o exibir da classe mãe (mostra ID e Nome)
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
    }
}