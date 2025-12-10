public class GerenciarAlunos {

    private String NomeAluno;
    private String NumeroMatricula;
    private String Turma;
    private int QntPresenca = 0;
    private int QntFaltas = 0;
    
    public GerenciarAlunos(String NomeAluno, String NumeroMatricula, String Turma){
        this.NomeAluno = NomeAluno;
        this.NumeroMatricula = NumeroMatricula;
        this.Turma = Turma;
    }

    public void InserirPresenca(int presenca){
        if(presenca == 1){
            QntPresenca++;
            System.out.println("Presença registrada! Total: " + QntPresenca);
        } else {
            System.out.println("Valor inválido para presença.");
        }
    }

    public void InserirFalta(){
        QntFaltas++;
        System.out.println("Falta registrada! Total: " + QntFaltas);
    }

    public String getNomeAluno(){
        return NomeAluno;
    }
    public String getNumMatricula(){
        return NumeroMatricula;
    }
    public String getTurma(){
        return Turma;
    }
}
