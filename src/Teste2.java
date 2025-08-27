import java.util.HashSet;
import java.util.Set;

public class Teste2 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();
        lista.add(new Aluno(50000,"Matheus TETEU", "Engenharia"));
        lista.add(new Aluno(90000,"Isaque ZACK", "SI"));
        lista.add(new Aluno(20000,"Dani PANPAN", "ADM"));
        lista.add(new Aluno(10000,"Isa CONS", "SI"));
        lista.add(new Aluno(85000,"Isa CONS", "Engenharia"));
        lista.add(new Aluno(10000,"Geisa RORO", "Engenharia"));



        //impressão da lista usando lambda
        lista.forEach(aluno -> {
            System.out.println(aluno);

        });
    }
}
