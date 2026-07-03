package Model;

import Interface.Jogabilidade;

public class Mago extends Personagem implements Jogabilidade {
    public void status(){
        System.out.println("---Status do Mago---");
        System.out.println("HP:2600");
        System.out.println("MP:3500");
        System.out.println("ATQ:2000");
        System.out.println("DEF:1000");
    }

    @Override
    public void atq() {
        System.out.println("--Ataque--");
        System.out.println("skill1: bola de magia");
        System.out.println("skill2: onda de magia");
        System.out.println("Ultimate: carregado");
        System.out.println("Ultimate: cajadada abençoada");

    }

    @Override
    public void defender() {
        System.out.println("--defender--");
        System.out.println("Barreira de magia");

    }
}
