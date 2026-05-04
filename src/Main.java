import java.util.*;


public class Main{
    public static void main(String[] args) {
        var consola = new Scanner(System.in);
        var cuadro = new Instrucciones();
        System.out.println("****CRIPTOCHESS****");
        //La finalidad de este programa es cifrar tus mensajes
        //dando como resultado un mensaje en nomenclatura de ajedrez.
        System.out.println("ejemplo: Hola Mundo = h8g2d2a1h7e2e3f2d1g2");

        cuadro.mostrarTablero();

        System.out.print("Ingresa el texto que deseas cifrar: ");
        var textoOcultar = consola.nextLine();
        System.out.println("Texto original: "+textoOcultar);
        System.out.println("Texto cifrado: "+cuadro.cifrarTexto(textoOcultar));
        consola.close();
    }
}