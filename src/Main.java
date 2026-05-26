import br.com.Aluno;
import br.com.Professor;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Eder", 25,123);
        aluno.apresentar();
        Professor professor = new Professor("Diego", 35, "POO");
        professor.apresentar();
    }
}