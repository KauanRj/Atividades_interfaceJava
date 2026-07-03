package Model;


import Interface.Jogabilidade;

public class Guerreiro extends Personagem implements Jogabilidade {

    public void status(){
        System.out.println("---Status do Guerreiro---");
        System.out.println("HP:4000");
        System.out.println("MP:2000");
        System.out.println("ATQ:3000");
        System.out.println("DEF:2800");
    }
    @Override
    public void atq() {
        System.out.println("--Ataque--");
        System.out.println("skill1:espada");
        System.out.println("skill2:investida");
        System.out.println("Ultimate: carregado");
        System.out.println("Ultimate: arrancada de touro");


    }

    @Override
    public void defender() {
        System.out.println("--defender--");
        System.out.println("Escudo");

    }
}
