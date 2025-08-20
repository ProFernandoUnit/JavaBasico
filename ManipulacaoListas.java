
package trindade.fernando.prof;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ManipulacaoListas {

    
    public static void main(String[] args) {

        

        String[] nomes1 = new String[3];
        nomes1[0] = "Ana";
        nomes1[1] = "João";
        nomes1[2] = "Maria";

        // nomes[3] = "Pedro"; // ERRO: fora do limite

        boolean[] flags = new boolean[3];
        System.out.println(flags[0]);  // false


        ArrayList<String> nomes2 = new ArrayList<>();
        nomes2.add("Ana");
        nomes2.add("João");
        System.out.println(nomes2.get(0)); // Ana

        List<String> lista = new ArrayList<>();
        lista.add("Ana");
        lista.add("João");
        lista.remove("Ana");



        String[] nomesObj = {"Ana", "Pedro", "Maria"};
       

        List<Double> medias = new ArrayList<>();
        Collections.addAll(medias, 10.0, 7.5, 8.0, 6.0, 9.0);

        // Percorrendo lista com for-each
        for (double media : medias) {
            System.out.println(media);
        }

        // Acesso por índice
        System.out.println(medias.get(0));                // Primeiro elemento (índice 0)
        System.out.println(medias.get(medias.size() - 1));// Último elemento


       


        // ------------------------------------------------------------
        // Fatiamento (em Java usamos subList para simular slicing)
        // ------------------------------------------------------------
        List<String> nomes = new ArrayList<>();
        Collections.addAll(nomes, "Antonio", "Eduardo", "João", "Ana Claudia", "Lara", "Miguel");

        System.out.println("nomes[1:3] " + nomes.subList(1, 3));   // Do índice 1 até 2
        System.out.println("nomes[1:-1] " + nomes.subList(1, nomes.size() - 1));
        System.out.println("nomes[2:] " + nomes.subList(2, nomes.size()));
        System.out.println("nomes[:2] " + nomes.subList(0, 2));

        // Não existe passo (::2) nativo, precisamos iterar manualmente:
        List<String> salto2 = new ArrayList<>();
        for (int i = 0; i < nomes.size(); i += 2) {
            salto2.add(nomes.get(i));
        }
        System.out.println("nomes[::2] " + salto2);

        // Inversão de lista
        List<String> invertida = new ArrayList<>(nomes);
        Collections.reverse(invertida);
        System.out.println("nomes[::-1] " + invertida);

        // Deletando elementos por índice
        nomes.remove(2);
        System.out.println("Índice 2 deletado: " + nomes);


       
        System.out.println(medias);
        System.out.println(medias.size());  // Tamanho da lista

        medias.add(6.5);                    // Adiciona elemento no final
        System.out.println(medias);
        System.out.println(medias.size());


       
        listaMista.remove("Ana");           // Remove o elemento "Ana" (por valor)
        System.out.println(listaMista);

        Collections.reverse(listaMista);    // Inverte a lista (altera a lista original)
        System.out.println(listaMista);

        listaMista.remove(listaMista.size() - 1); // Remove último elemento (equivalente a pop())
        System.out.println(listaMista);


        
        Collections.sort(medias);           // Ordena em ordem crescente
        System.out.println(medias);

        Collections.sort(medias, Collections.reverseOrder()); // Ordena em ordem decrescente
        System.out.println(medias);

       
    }
}
