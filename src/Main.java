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
                new Edificio("Torre Eiffel", "Maravilla", 0, 0, 10, 850000),
                new Edificio("Arco del triunfo", "Maravilla", 0, 0, 9, 700000),
                new Edificio("Pirámide", "Maravilla", 0, 0, 9, 600000),
                new Edificio("Obelisco", "Maravilla", 0, 0, 8, 450000),

                new Edificio("Planta de energia eolica", "Planta energetica", 0, 0, 10, 500000),
                new Edificio("Planta de energía solar", "Planta energética", 0, 0, 9, 400000),
                new Edificio("Planta de energía hidroeléctrica", "Planta energética", 0, 0, 8, 300000),
                new Edificio("Planta de energía de carbón", "Planta energética", 0, 0, 4, 150000),

                new Edificio("Empresa de agua corriente", "Planta de agua", 0, 0, 10, 750000),
                new Edificio("Obras de cañerias para agua potable", "Planta de agua", 0, 0, 9, 500000),
                new Edificio("Tanques de agua por manzana", "Planta de agua", 0, 10, 9, 350000),
                new Edificio("Pozos de agua", "Planta de agua", 0, 0, 7, 200000),

                new Edificio("Mega estacion de policia", "Seguridad", 10, 0, 10, 400000),
                new Edificio("Estación de polocía grande", "Seguridad", 9, 0, 9, 300000),
                new Edificio("Estación de policía mediana", "Seguridad", 7, 0, 5, 200000),
                new Edificio("Estación de polocía chica", "Seguridad", 5, 0, 2, 100000),

                new Edificio("Mega estacion de bomberos", "Incendios", 0, 10, 10, 450000),
                new Edificio("Estación de bomberos grande", "Incendios", 0, 8, 8, 350000),
                new Edificio("Estación de bomberos mediana", "Incendios", 0, 7, 6, 250000),
                new Edificio("Estación de bomberos chica", "Incendios", 0, 6, 5, 150000),

                new Edificio("Rutas", "Caminos", 0, 0, 10, 400000),
                new Edificio("Autopistas", "Caminos", 0, 0, 9, 300000),
                new Edificio("Avenidas", "Caminos", 0, 0, 8, 200000),
                new Edificio("Calles de asfalto", "Caminos", 0, 0, 6, 150000),
                new Edificio("Calles de tierra", "Caminos", 0, 0, 1, 50000),

                new Edificio("Reserva natural", "Ecologia", 0, 0, 10, 500000),
                new Edificio("Parque polideportivo", "Ecología", 0, 0, 9, 300000),
                new Edificio("Parque grande", "Ecología", 0, 0, 8, 200000),
                new Edificio("Plaza", "Ecología", 0, 0, 7, 100000)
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
                        System.out.println("Ya tenes este edificio panflin");
                    }
                } catch (Exception e) {
                    System.out.println("Opcion invalida");
                }
            }
        } while (condicion);
        int menu;
        do {
            System.out.println("Menu");
            System.out.println("1) Datos del alcalde, ciudad y edificios");
            System.out.println("2) Promedio de seguridad");
            System.out.println("3) Promedio de prevencion de incendios");
            System.out.println("4) Promedio de felicidad");
            System.out.println("5) Edificio de mayor y menor valor");
            System.out.println("6) Dinero total invertido");
            System.out.println("7) Edificio que mas y menos aporta");
            System.out.println("8) Salir");

            menu = Utiles.verificarEntero(s, "Seleccione una opcion: ");

            int cantidad = ciudad.edificiosComprados.size();

            switch (menu) {
                case 1:
                    System.out.println("Alcalde: " + alcalde.nombre + " " + alcalde.apellido + " | Dinero: $" + alcalde.dinero);
                    System.out.println("Ciudad: " + ciudad.nombre);
                    System.out.println("Edificios comprados:");
                    for (Edificio e : ciudad.edificiosComprados) {
                        System.out.println("- " + e.nombre + " (" + e.tipo + ")");
                    }
                    break;

                case 2:
                    double sumaSeg = 0;
                    for (Edificio e : ciudad.edificiosComprados) sumaSeg += e.seguridad;
                    System.out.println("Promedio de seguridad: " + (cantidad > 0 ? (sumaSeg / cantidad) : 0));
                    break;

                case 3:
                    double sumaInc = 0;
                    for (Edificio e : ciudad.edificiosComprados) sumaInc += e.prevIncendios;
                    System.out.println("Promedio de prevencion de incendios: " + (cantidad > 0 ? (sumaInc / cantidad) : 0));
                    break;

                case 4:
                    double sumaFel = 0;
                    for (Edificio e : ciudad.edificiosComprados) sumaFel += e.felicidad;
                    System.out.println("Promedio de felicidad: " + (cantidad > 0 ? (sumaFel / cantidad) : 0));
                    break;

                case 5:
                    if (cantidad > 0) {
                        Edificio caro = ciudad.edificiosComprados.get(0);
                        Edificio barato = ciudad.edificiosComprados.get(0);
                        for (Edificio e : ciudad.edificiosComprados) {
                            if (e.precio > caro.precio) caro = e;
                            if (e.precio < barato.precio) barato = e;
                        }
                        System.out.println("Mayor valor: " + caro.nombre + " ($" + caro.precio + ")");
                        System.out.println("Menor valor: " + barato.nombre + " ($" + barato.precio + ")");
                    } else {
                        System.out.println("No hay edificios");
                    }
                    break;

                case 6:
                    double totalInvertido = 0;
                    for (Edificio e : ciudad.edificiosComprados) totalInvertido += e.precio;
                    System.out.println("Total invertido: $" + totalInvertido);
                    break;

                case 7:
                    if (cantidad > 0) {
                        Edificio masAporta = ciudad.edificiosComprados.get(0);
                        Edificio menosAporta = ciudad.edificiosComprados.get(0);

                        for (Edificio e : ciudad.edificiosComprados) {
                            int aporteE = e.seguridad + e.prevIncendios + e.felicidad;
                            int aporteMax = masAporta.seguridad + masAporta.prevIncendios + masAporta.felicidad;
                            int aporteMin = menosAporta.seguridad + menosAporta.prevIncendios + menosAporta.felicidad;

                            if (aporteE > aporteMax) masAporta = e;
                            if (aporteE < aporteMin) menosAporta = e;
                        }
                        System.out.println("Aporta mas: " + masAporta.nombre);
                        System.out.println("Aporta menos: " + menosAporta.nombre);
                    } else
                        System.out.println("No hay edificios");

                    break;
                case 8:
                    System.out.println("Saliste");
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }while (menu != 8) ;
    }
}


