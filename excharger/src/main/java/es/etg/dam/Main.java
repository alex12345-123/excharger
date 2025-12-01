
package es.etg.dam;

import java.util.concurrent.Exchanger;

public class Main {
    public static void main(String[] args) {
        Exchanger<String> exchanger = new Exchanger<>();

        Thread hiloA = new HiloA(exchanger);
        Thread hiloB = new HiloB(exchanger);

        hiloA.start();
        hiloB.start();
    }
}
