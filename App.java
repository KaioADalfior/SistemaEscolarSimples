import java.util.Scanner;

public class App { 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BancoAlunos bancoAlunos = new BancoAlunos();

        int opcao = 0;

        while (opcao != 4){
            System.out.println("\n===== JAVAScholar =====");
            System.out.println("1. Cadastrar Novo Aluno");
            System.out.println("2. Registrar Presença/Falta");
            System.out.println("3. Listar Todos os Alunos");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            if(scanner.hasNextInt()){
                opcao = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                System.out.println("Opção Inválida! Digite um número.");
                scanner.nextLine();
                continue;
            }

            switch(opcao){
                case 1:
                    cadastrarAlunos(scanner, bancoAlunos);
                    break;

                case 2:
                    bancoAlunos.InserirPresencaFalta();
                    break;

                case 3:
                    bancoAlunos.listarAlunos();
                    break;       
                    
                case 4:
                    System.out.println("Saindo do programa...");
                    break; 
                    
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        scanner.close();
    }

    public static void cadastrarAlunos(Scanner scanner, BancoAlunos bancoAlunos){
        System.out.println("\n=== CADASTRAR NOVO ALUNO ===");

        System.out.print("Nome do Aluno: ");
        String NomeAluno = scanner.nextLine();

        System.out.print("Número de Matrícula: ");
        String NumeroMatricula = scanner.nextLine();

        System.out.print("Turma: ");
        String Turma = scanner.nextLine();
        
        GerenciarAlunos novoAluno = new GerenciarAlunos(NomeAluno, NumeroMatricula, Turma);

        bancoAlunos.cadastrarAlunos(novoAluno);

        System.out.println("Aluno cadastrado com sucesso!");
    }
}
