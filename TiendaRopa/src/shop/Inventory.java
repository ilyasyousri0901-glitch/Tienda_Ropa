package shop;

public class Inventory {
    private ClothingItem[] lista;
    private int nDePrendas =0;
    private int tallaLista;

    public Inventory(int tallaLista){
        this.tallaLista = tallaLista;
        this.lista = new ClothingItem[tallaLista];

    }
    public int getnDePrendas(){
        return  nDePrendas;
    }
    public boolean puedeAnyadir(){
        return nDePrendas < tallaLista;
    }
    public boolean anyadirPrenda(ClothingItem prenda1){
        if (puedeAnyadir() == false){
            return false;
        }
        lista[nDePrendas] = prenda1;
        nDePrendas++;
        return  true;
    }
    public int verificaStock(String name, char size){
        int contador = 0;
        for (int i = 0; i < nDePrendas; i++) {
            if (lista[i].getName().equals(name) && lista[i].getSize() == size) {
                contador++;
            }
        }
        return contador;
    }
    public ClothingItem buscaPrenda(String name, char size){
        for (int i = 0; i < nDePrendas; i++) {
            if (lista[i].getName().equals(name) && lista[i].getSize() == size) {
                return lista[i];
            }
        }
        return null;
    }
    public void eliminarPrenda(String name, char size){
        for (int i = 0; i < nDePrendas; i++) {
            if (lista[i].getName().equals(name) && lista[i].getSize() == size) {
                for (int j = i; j < nDePrendas - 1; j++) {
                    lista[j] = lista[j + 1];
                }
                lista[nDePrendas - 1] = null;
                nDePrendas--;

            }
        }

    }
    public ClothingItem extractItem(String name, char size) {
        if (verificaStock(name, size) == 0) {
            return null;
        }
        for (int i = 0; i < nDePrendas; i++) {
            if (lista[i].getName().equals(name) && lista[i].getSize() == size) {
                ClothingItem found = lista[i];
                for (int j = i; j < nDePrendas - 1; j++) {
                    lista[j] = lista[j + 1];
                }
                lista[nDePrendas - 1] = null;
                nDePrendas--;
                return found;
            }
        }
        return null;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Inventario: ").append(nDePrendas).append("/").append(tallaLista).append(" prendas\n");
        if (nDePrendas == 0) {
            sb.append("No hay prendas en stock\n");
        } else {
            sb.append("Nombre               Precio     Talla\n");
            sb.append("-------------------------------\n");
            for (int i = 0; i < nDePrendas; i++) {
                ClothingItem c = lista[i];
                sb.append(c.getName()).append("     ")
                        .append(c.getPrice()).append("     ")
                        .append(c.getSize()).append("\n");
            }
        }
        return sb.toString();
    }
}
