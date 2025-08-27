import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
        List <Aluno> lista = new ArrayList<>();
        lista.add(new Aluno(50000,"Matheus TETEU", "Engenharia"));
        lista.add(new Aluno(90000,"Isaque ZACK", "SI"));
        lista.add(new Aluno(20000,"Dani PANPAN", "ADM"));
        lista.add(new Aluno(10000,"Isa CONS", "SI"));
        lista.add(new Aluno(85000,"Isa CONS", "Engenharia"));

//impressão da lista usando lambda
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });

        //ordenando os alunos
        lista.sort(Comparator.comparing(Aluno::getNome).
                thenComparing(Aluno::getCurso));

        //impressão da lista usando lambda
        System.out.println();
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });
    }


}
