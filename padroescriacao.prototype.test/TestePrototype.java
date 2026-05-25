package padroescriacao.prototype.test;

import padroescriacao.prototype.Arma;
import padroescriacao.prototype.Personagem;

public class TestePrototype {

    public static void main(String[] args) throws CloneNotSupportedException {

        Arma espada = new Arma("Espada Longa", 50);

        Personagem p1 = new Personagem("Guerreiro", 10, espada);

        Personagem p2 = p1.clone();

        p2.setNome("Mago Sombrio");
        p2.setNivel(20);
        p2.getArma().setNome("Cajado Místico");
        p2.getArma().setDano(80);

        System.out.println("Personagem 1: " + p1);
        System.out.println("Personagem 2: " + p2);
    }
}