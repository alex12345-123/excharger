package es.etg.dam;

import java.util.concurrent.Exchanger;

class HiloB extends Thread {
    private Exchanger<String> inter;
    private String cadenaEnviada;
    private String cadenaRecibida;

    private static final String MENSAJE = "Adiós";

    public HiloB(Exchanger<String> inter) {
        this.inter = inter;
    }

    @Override
    public void run() {
        try {
            cadenaEnviada = MENSAJE;
            System.out.println("Hilo B envia: " + cadenaEnviada); 
            cadenaRecibida = inter.exchange(cadenaEnviada);
            System.out.println("Hilo B recibe: " + cadenaRecibida);
        } catch (InterruptedException e) {
        }
    }
}
