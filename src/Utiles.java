import java.util.Scanner;
public class Utiles {
    public static int verificarEntero(Scanner s, String mensaje) {
        int valor = 0;
        boolean error;
        do {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(s.nextLine());
                error = false;
            } catch (Exception e) {
                System.out.println("Ingrese un numero valido");
                error = true;
            }
        } while (error);
        return valor;
    }
}
