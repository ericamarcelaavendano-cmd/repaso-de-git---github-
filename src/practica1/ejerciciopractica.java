package practica1;

import java.util.Scanner;

public class ejerciciopractica {
    public static void main(String[] args) {
        // aqui creo el lector de datos
        Scanner lector = new Scanner(System.in);
        //Saludo inicial
        System.out.println("Bienvenida al portal de los secretos");
        System.out.println("Por favor dinos tu nombre para comenzar ");
        String nombre = lector.nextLine();

        //Aqui se aplica la lògica
        System.out.println("Del 1 al 10 que tan grande es tu deseo de aprender hoy?");

        //Estructura de decision lògica
        System.out.println("Resultado para" + nombre.toUpperCase() + "----");
        int curiosidad = lector.nextInt();

        //Estructura de logica prura
        if (curiosidad >= 8) {
            System.out.println("¡El secreto es: la constancia que la dicha no alcanza!, tienes alma de programadora...");
        } else if (curiosidad >= 5) {
            System.out.println("El secreto es: el paso a paso se llega a lejos, vas por un buen camino ");
        } else {
            System.out.println("El secreto es: descansar, hace parte del proceso, Mañana sera un gran dìa.");

            //Aqui cerramos el lector

            lector.close();

        }

    }


}


