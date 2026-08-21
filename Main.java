import java.util.*;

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
    }

    public static ArrayList<Integer> listRepeat(ArrayList<Integer> l) {
        ArrayList<Integer> rep = new ArrayList<>();
        for (int i = 0; i < l.size(); i++) {
            Integer atual = l.get(i);
            if (rep.contains(atual)) continue;
            for (int j = i + 1; j < l.size(); j++) {
                if (atual.equals(l.get(j))) {
                    rep.add(atual);
                    break;
                }
            }
        }
        return rep;
    }

    public static ArrayList<Integer> intersect(ArrayList<Integer> l1, ArrayList<Integer> l2) {
        ArrayList<Integer> inter = new ArrayList<>();
        for (Integer x : l1) {
            if (l2.contains(x) && !inter.contains(x)) {
                inter.add(x);
            }
        }
        return inter;
    }

}

