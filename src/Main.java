import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        // Exemplo de uso dos métodos criados:
        ArrayList<Integer> lista1 = new ArrayList<>();
        lista1.add(1);
        lista1.add(2);

        ArrayList<Integer> lista2 = new ArrayList<>();
        lista2.add(2);
        lista2.add(3);

        ArrayList<Integer> listaUnida = union(lista1, lista2);
        System.out.println("União: " + listaUnida);
        System.out.println("Tem repetidos? " + hasRepeat(listaUnida));
    }

    // Método que retorna true se l tem elementos repetidos
    public static boolean hasRepeat(ArrayList<Integer> l) {
        for (int i = 0; i < l.size(); i++) {
            for (int j = i + 1; j < l.size(); j++) {
                if (l.get(i).equals(l.get(j))) {
                    return true;
                }
            }
        }
        return false;
    }

    // Método para unir duas listas
    public static ArrayList<Integer> union(ArrayList<Integer> l1, ArrayList<Integer> l2) {
        ArrayList<Integer> l3 = new ArrayList<>(l1.size() + l2.size());

        for (int i = 0; i < l1.size(); i++) {
            l3.add(l1.get(i));
        }

        for (int i = 0; i < l2.size(); i++) {
            l3.add(l2.get(i));
        }

        return l3;
    }
}