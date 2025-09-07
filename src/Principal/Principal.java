package Principal;

import Empregado.Empregado;
import Pessoa.Pessoa;

public class Principal {
    public static void main(String[] args) {
        Empregado empregado1 = new Empregado("Sebastiao", "Noronha", 1500f);
        Empregado empregado2 = new Empregado("Clara", "Rodrigues", 700f);

        empregado1.mostrar();
        empregado2.mostrar();


         Pessoa p1 = new Pessoa("Samuel", "09056317300", 1.70f, 2005);

         p1.mostrar();


    }
}

