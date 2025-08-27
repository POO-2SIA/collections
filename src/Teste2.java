import java.util.HashSet;
import java.util.Set;

public class Teste2 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();

        lista.add(new Aluno(1, "Zenilda", "Cyber Security"));
        lista.add(new Aluno(2, "Matheus", "Analise e Desenvolvimento de Sistemas"));
        lista.add(new Aluno(3, "Matheus", "Redes de Computadores"));
        lista.add(new Aluno(3, "Caio", "Redes"));

        // Impressão da lista usando lambda
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });


    }
}
