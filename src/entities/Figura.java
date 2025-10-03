package entities;

import enums.Cor;

public abstract class Figura {
    private Cor cor;
    private String nome;

    public Figura(Cor cor, String nome) {
        this.cor = cor;
        this.nome = nome;
    }

    public Cor getCor() {
        return cor;
    }

    public void setCor(Cor cor) {
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract double area();

}
