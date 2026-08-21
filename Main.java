import java.util.ArrayList;

public class Main {
    public int nOcorrencias(ArrayList<Integer> l, Integer el){
        int count = 0;
        for (Integer i : l) {
            if (i.equals(el)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        

        }
    }

