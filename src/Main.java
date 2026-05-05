import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);


        System.out.println("SIM CITY");
        System.out.print("Ingrese nombre del alcalde: ");
        String nom = s.nextLine();
        System.out.print("Ingrese apellido del alcalde: ");
        String ape = s.nextLine();
        Alcalde alcalde = new Alcalde(nom, ape);

        System.out.print("Ingrese nombre de la ciudad: ");
        String nombreCiudad = s.nextLine();
        Ciudad ciudad = new Ciudad(nombreCiudad, alcalde);

        Edificio[] catalogo = {
                new Edificio("Rascascielos", "Maravilla", 0, 0, 10, 900000),
                new Edificio("Mega estacion de policia", "Seguridad", 10, 0, 10, 400000),
                new Edificio("Planta de energia eolica", "Planta energetica", 0, 0, 10, 500000),
                new Edificio("Empresa de agua corriente", "Planta de agua", 0, 0, 10, 750000),
                new Edificio("Mega estacion de bomberos", "Incendios", 0, 10, 10, 450000),
                new Edificio("Rutas", "Caminos", 0, 0, 10, 400000),
                new Edificio("Reserva natural", "Ecologia", 0, 0, 10, 500000)
        };

        boolean condicion = true;
        do {
            System.out.println("\nDinero: $" + alcalde.dinero);
            System.out.println("Elegi un edificio (o escribi 'TORG' para dinero, o '0' para finalizar):");

            for (int i = 0; i < catalogo.length; i++) {
                System.out.println((i + 1) + "- " + catalogo[i].nombre + " (" + catalogo[i].tipo + ") $" + catalogo[i].precio);
            }

            String opcion = s.nextLine();

            if (opcion.equalsIgnoreCase("TORG")) {
                alcalde.dinero += 1000000;
                System.out.println("+$1.000.000");
            } else if (opcion.equals("0")) {
                condicion = false;
            } else {
                try {
                    int indice = Integer.parseInt(opcion) - 1;
                    Edificio elegido = catalogo[indice];

                    if (!ciudad.yaTieneTipo(elegido.tipo)) {
                        ciudad.comprarEdificio(elegido);
                    } else {
                        System.out.println("Ya tenes este edificio");
                    }
                } catch (Exception e) {
                    System.out.println("Opcion invalida.");
                }
            }
        } while (condicion);

        int menu;
        do {
            System.out.println("Menu");
            System.out.println("1- Datos Ciudad/Alcalde\n6- Total Invertido\n8- Terminar");
            menu = Utiles.verificarEntero(s, "Seleccione: ");

            switch (menu) {
                case 1:
                    System.out.println("Ciudad: " + ciudad.nombre);
                    System.out.println("Alcalde: " + alcalde.nombre);
                    for (Edificio e : ciudad.edificiosComprados) {
                        System.out.println("- " + e.nombre);
                    }
                    break;
                case 6:
                    double total = 0;
                    for (Edificio e : ciudad.edificiosComprados) total += e.precio;
                    System.out.println("Inversion total: $" + total);
                    break;
            }
        } while (menu != 8);
    }
}
