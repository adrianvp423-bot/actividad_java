import java.util.Scanner;

public class Menu {

    static Scanner sc = new Scanner(System.in);

    static String[] pedidos = new String[50];
    static double[] precios = new double[50];

    static int totalPedidos = 0;
    static double totalCompra = 0;

    public static void main(String[] args) {
        opcionesMenu();
    }

    public static void opcionesMenu() {

        boolean salir = false;

        while (!salir) {

            int opcion = menu();

            switch (opcion) {

                case 1:
                    pequeñosBocados();
                    break;

                case 2:
                    platosFuertes();
                    break;

                case 3:
                    bebidas();
                    break;

                case 4:
                    postres();
                    break;

                case 0:
                    salir = true;
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        }

        mostrarResumen();
    }

    public static int menu() {

        System.out.println("--------------------------------------------------");
        System.out.println("Bienvenido al Restaurante BobSponja\n");

        System.out.println("1. Pequeños Bocados");
        System.out.println("2. Platos Fuertes");
        System.out.println("3. Bebidas");
        System.out.println("4. Postres");
        System.out.println("0. Salir y ver total");

        System.out.print("Seleccione una opcion: ");

        return sc.nextInt();
    }

    public static void pequeñosBocados() {

        String[] nombres = {
            "Palitos de queso",
            "Patacones",
            "Empanadas",
            "Camarones"
        };

        double[] costos = {
            8000,
            6500,
            5000,
            12000
        };

        System.out.println("\n--- Pequeños Bocados ---");

        for (int i = 0; i < nombres.length; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + "   $" + costos[i]);
        }

        System.out.println("0. Volver");
        System.out.print("Seleccione un plato: ");

        int op = sc.nextInt();

        if (op >= 1 && op <= nombres.length) {

            agregarPedido(nombres[op - 1], costos[op - 1]);

        } else if (op != 0) {

            System.out.println("Opcion invalida.");
        }
    }

    public static void platosFuertes() {

        String[] nombres = {
            "Sancocho",
            "Frijoles",
            "Changua",
            "Sancocho de pescado"
        };

        double[] costos = {
            18000,
            14000,
            10000,
            22000
        };

        System.out.println("\n--- Platos Fuertes ---");

        for (int i = 0; i < nombres.length; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + "   $" + costos[i]);
        }

        System.out.println("0. Volver");
        System.out.print("Seleccione un plato: ");

        int op = sc.nextInt();

        if (op >= 1 && op <= nombres.length) {

            agregarPedido(nombres[op - 1], costos[op - 1]);

        } else if (op != 0) {

            System.out.println("Opcion invalida.");
        }
    }

    public static void bebidas() {

        String[] nombres = {
            "Limonada de cereza",
            "Limonada de coco",
            "Ron",
            "Jugos Naturales"
        };

        double[] costos = {
            7000,
            7000,
            15000,
            6000
        };

        System.out.println("\n--- Bebidas ---");

        for (int i = 0; i < nombres.length; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + "   $" + costos[i]);
        }

        System.out.println("0. Volver");
        System.out.print("Seleccione una bebida: ");

        int op = sc.nextInt();

        if (op >= 1 && op <= nombres.length) {

            agregarPedido(nombres[op - 1], costos[op - 1]);

        } else if (op != 0) {

            System.out.println("Opcion invalida.");
        }
    }

    public static void postres() {

        String[] nombres = {
            "Tiramisu",
            "Torta de Chocolate",
            "Galleta Cuca",
            "Brownie con Helado"
        };

        double[] costos = {
            9000,
            8500,
            4000,
            11000
        };

        System.out.println("\n--- Postres ---");

        for (int i = 0; i < nombres.length; i++) {
            System.out.println((i + 1) + ". " + nombres[i] + "   $" + costos[i]);
        }

        System.out.println("0. Volver");
        System.out.print("Seleccione un postre: ");

        int op = sc.nextInt();

        if (op >= 1 && op <= nombres.length) {

            agregarPedido(nombres[op - 1], costos[op - 1]);

        } else if (op != 0) {

            System.out.println("Opcion invalida.");
        }
    }

    public static void agregarPedido(String plato, double precio) {

        pedidos[totalPedidos] = plato;
        precios[totalPedidos] = precio;

        totalPedidos++;
        totalCompra += precio;

        System.out.println("✓ " + plato + " agregado! Subtotal: $" + totalCompra);
    }

    public static void mostrarResumen() {

        System.out.println("\n==========================================");
        System.out.println("        RESUMEN DE TU PEDIDO");
        System.out.println("==========================================");

        if (totalPedidos == 0) {

            System.out.println("No realizaste ningun pedido.");

        } else {

            for (int i = 0; i < totalPedidos; i++) {

                System.out.println((i + 1) + ". " +
                        pedidos[i] + "  -  $" + precios[i]);
            }

            System.out.println("------------------------------------------");
            System.out.println("Total de platos: " + totalPedidos);
            System.out.println("TOTAL A PAGAR: $" + totalCompra);
            System.out.println("==========================================");
            System.out.println("Gracias por visitar el Restaurante BobSponja!");
        }
    }
}