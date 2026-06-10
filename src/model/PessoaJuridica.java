package model;

public class PessoaJuridica extends Pessoa {
    private String cnpj;

    // Construtor padrão
    public PessoaJuridica() {
        super();
    }

    // Construtor completo
    public PessoaJuridica(int id, String nome, String cnpj) {
        super(id, nome); // Envia ID e Nome para a classe mãe
        this.cnpj = cnpj;
    }

    // Getter e Setter
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    // Sobrescreve o método exibir() para incluir o CNPJ
    @Override
    public void exibir() {
        super.exibir(); // Mostra ID e Nome
        System.out.println("CNPJ: " + cnpj);
    }
}