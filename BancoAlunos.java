import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class BancoAlunos {
    
    private List<GerenciarAlunos> alunos;

    public BancoAlunos(){
        this.alunos = new ArrayList<>();
    }

    public void cadastrarAlunos(GerenciarAlunos novoAluno){
        this.alunos.add(novoAluno);
    }

    public void listarAlunos(){
        if(alunos.isEmpty()){
            System.out.println("\nLISTA DE ALUNOS");
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("\nLISTA DE ALUNOS:");
        for(GerenciarAlunos aluno : alunos){
            System.out.printf("NOME: %s | MATRÍCULA: %s | TURMA: %s%n", 
                aluno.getNomeAluno(), aluno.getNumMatricula(), aluno.getTurma());
        }
    }

    private GerenciarAlunos buscarAlunoPorMatricula(String matricula) {
        for (GerenciarAlunos aluno : alunos) {
            if (aluno.getNumMatricula().equals(matricula)) {
                return aluno;
            }
        }
        return null;
    }

    public void InserirPresencaFalta(){
        if(alunos.isEmpty()){
            System.out.println("Nenhum aluno cadastrado!");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número da matrícula: ");
        String matricula = scanner.nextLine();

        GerenciarAlunos aluno = buscarAlunoPorMatricula(matricula);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        System.out.print("Insira 1 para Presente ou 0 para Ausente: ");

        if(!scanner.hasNextInt()){
            System.out.println("Opção inválida! Digite um número.");
            scanner.nextLine();
            return;
        }

        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao){
            case 1:
                aluno.InserirPresenca(1);
                break;

            case 0:
                aluno.InserirFalta();
                break;

            default:
                System.out.println("Opção inválida!");
        }
    }
}
