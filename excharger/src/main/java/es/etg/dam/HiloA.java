package es.etg.dam;

import java.util.concurrent.Exchanger;


class HiloA extends Thread {
    private Exchanger<String> inter;
    private String cadenaEnviada;
    private String cadenaRecibida;

    private static final String MENSAJE = "Hola";

    public HiloA(Exchanger<String> inter) {
        this.inter = inter;
    }

    @Override
    public void run() {
        try {
            cadenaEnviada = MENSAJE;
            System.out.println("Hilo A envia : " + cadenaEnviada );
            cadenaRecibida = inter.exchange(cadenaEnviada);
            System.out.println("Hilo A ha recibido " + cadenaRecibida);
        } catch (InterruptedException e) {
        }
    }
}
