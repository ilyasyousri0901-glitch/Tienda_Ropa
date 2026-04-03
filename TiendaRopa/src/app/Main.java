package app;

import shop.Inventory;
import shop.ClothingItem;
import sales.SalesRegister;
import java.util.Scanner;

public class Main {

    private static Scanner scanner;

    public static void main(String[] args) {

        Inventory inventory = new Inventory(100);
        scanner = new Scanner(System.in);

        // Pruebas iniciales automáticas
        ClothingItem c1 = new ClothingItem("Camiseta", 15.5, 'M');
        ClothingItem c2 = new ClothingItem("Pantalon", 25.0, 'L');
        ClothingItem c3 = new ClothingItem("Gorra", 10.0, 'S');

        inventory.anyadirPrenda(c1);
        inventory.anyadirPrenda(c2);
        inventory.anyadirPrenda(c3);

        System.out.println("Inventario inicial:");
        System.out.println(inventory);

        System.out.println("Stock Camiseta M: " + inventory.verificaStock("Camiseta", 'M'));

        inventory.eliminarPrenda("Pantalon", 'L');
        System.out.println("Inventario tras eliminar Pantalon L:");
        System.out.println(inventory);

        ClothingItem extraido = inventory.extractItem("Camiseta", 'M');
        System.out.println("Prenda extraida: " + extraido);
        System.out.println("Inventario tras extraer Camiseta M:");
        System.out.println(inventory);

        System.out.println("Intentando añadir hasta el máximo:");
        for (int i = 0; i < 105; i++) {
            boolean añadido = inventory.anyadirPrenda(new ClothingItem("Calcetines", 5.0, 'M'));
            if (!añadido) {
                System.out.println("Máximo alcanzado en: " + i);
                break;
            }
        }
        System.out.println("Inventario final tras pruebas automáticas:");
        System.out.println(inventory);

        // --- Menú interactivo ---
        int opcion;
        do {
            opcion = mostrarMenu();
            switch (opcion) {
                case 1:
                    agregarPrenda(inventory);
                    break;
                case 2:
                    mostrarInventario(inventory);
                    break;
                case 3:
                    procesarVenta(inventory);
                    break;
                case 4:
                    mostrarVentas();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcion != 5);
    }

    private static int mostrarMenu() {
        System.out.println("\n--- Menú de Inventario ---");
        System.out.println("1. Añadir prenda");
        System.out.println("2. Mostrar inventario");
        System.out.println("3. Vender prenda");
        System.out.println("4. Mostrar ventas");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");

        String linea = scanner.nextLine();
        try {
            int opcion = Integer.parseInt(linea);
            if (opcion >= 1 && opcion <= 5) {
                return opcion;
            }
        } catch (NumberFormatException e) {
        }
        return -1;
    }

    private static void agregarPrenda(Inventory inventory) {
        System.out.print("Nombre de la prenda: ");
        String name = scanner.nextLine();
        System.out.print("Precio: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Talla (carácter): ");
        char size = scanner.nextLine().charAt(0);

        ClothingItem prenda = new ClothingItem(name, price, size);
        if (inventory.anyadirPrenda(prenda)) {
            System.out.println("Prenda añadida al inventario.");
        } else {
            System.out.println("No se pudo añadir. Inventario lleno.");
        }
    }

    private static void mostrarInventario(Inventory inventory) {
        System.out.println(inventory);
    }

    private static void procesarVenta(Inventory inventory) {
        System.out.print("Nombre de la prenda a vender: ");
        String name = scanner.nextLine();
        System.out.print("Talla de la prenda: ");
        char size = scanner.nextLine().charAt(0);

        ClothingItem vendido = SalesRegister.processSale(inventory, name, size);
        if (vendido != null) {
            System.out.println("Venta realizada: " + vendido.getName() + " " + vendido.getSize());
        } else {
            System.out.println("Venta no realizada. La prenda no existe en el inventario.");
        }
    }

    private static void mostrarVentas() {
        System.out.println(SalesRegister.getBalance());
    }
}