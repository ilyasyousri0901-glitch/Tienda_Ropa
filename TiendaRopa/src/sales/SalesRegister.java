package sales;

import shop.Inventory;
import shop.ClothingItem;

public class SalesRegister {
    private static long totalSalesCount = 0;
    private static double totalSalesAmount = 0.0;

    public static ClothingItem processSale(Inventory inventory, String name, char size) {
        if (inventory.verificaStock(name, size) == 0) {
            System.out.println("El producto " + name + " talla " + size + " no existe en el inventario.");
            return null;
        }
        ClothingItem vendido = inventory.extractItem(name, size);
        if (vendido != null) {
            totalSalesCount++;
            totalSalesAmount += vendido.getPrice();
        }
        return vendido;
    }

    public static long getTotalSalesCount() {
        return totalSalesCount;
    }

    public static double getTotalSalesAmount() {
        return totalSalesAmount;
    }

    public static void resetTotalSalesCount() {
        totalSalesCount = 0;
    }

    public static void resetTotalSalesAmount() {
        totalSalesAmount = 0.0;
    }

    public static String getBalance() {
        return "Artículos vendidos: " + totalSalesCount + "\nVentas totales: $" + totalSalesAmount;
    }
}
