package model;

public class Cliente {
    private String nome;
    private String cpf;
    private String email;
    private double bonus; 
    private Conta conta; 

    public Cliente(String nome, String cpf, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.bonus = 0.0;
        this.conta = new Conta(); 
    }

    // Métodos específicos exigidos pela classe Conta (Lógica de fechar conta)
    public float getBonusAcumulado() {
        return (float) this.bonus;
    }

    public void setBonusAcumulado(float bonus) {
        this.bonus = (double) bonus;
    }

    // Métodos originais mantidos para a TelaConta.java
    public double getBonus() {
        return this.bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    // Gerenciamento da Conta
    public Conta getConta() {
        return this.conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }

    // Demais Getters e Setters
    public String getNome() { return this.nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return this.cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }
}