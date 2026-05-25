package padroescriacao.prototype;

public class Personagem implements Cloneable {

    private String nome;
    private int nivel;
    private Arma arma;

    public Personagem(String nome, int nivel, Arma arma) {
        this.nome = nome;
        this.nivel = nivel;
        this.arma = arma;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public Arma getArma() {
        return arma;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    @Override
    public Personagem clone() throws CloneNotSupportedException {
        Personagem clone = (Personagem) super.clone();
        clone.arma = (Arma) arma.clone(); // deep copy
        return clone;
    }

    @Override
    public String toString() {
        return "Personagem{" +
                "nome='" + nome + '\'' +
                ", nivel=" + nivel +
                ", arma=" + arma +
                '}';
    }
}