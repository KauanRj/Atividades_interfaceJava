package Model;

import Interface.Jogabilidade;

import java.sql.SQLOutput;

public class Arqueiro  extends Personagem implements Jogabilidade {

    public void status(){
        System.out.println("---Status do Arqueiro---");
        System.out.println("HP:2500");
        System.out.println("MP:2800");
        System.out.println("ATQ:1500");
        System.out.println("DEF:900");
    }

    @Override
    public void atq() {
        System.out.println("---Ataques---");
        System.out.println("Skill1: tirar flecha");
        System.out.println("Skill2: 3 flechas");
        System.out.println("Ultimate: Carregado");
        System.out.println("Ultimate: Flecha bank");

    }

    @Override
    public void defender() {
        System.out.println("--defender--");
        System.out.println("Cruzar os punhos");

    }
}
