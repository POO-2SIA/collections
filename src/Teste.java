import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
        List<Aluno> lista = new ArrayList<>();
        lista.add(new Aluno(1, "Zenilda", "Cyber Security"));
        lista.add(new Aluno(2, "Matheus", "Analise e Desenvolvimento de Sistemas"));
        lista.add(new Aluno(3, "Matheus", "Redes de Computadores"));

        // Impressão da lista usando lambda
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });

        System.out.println();

        //Ordenação dos alunos
        lista.sort(Comparator.comparing(Aluno::getNome).thenComparing(Aluno::getCurso));
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });
    }
}
