package heranca.pessoa;

public class Main {
    public static void main(String[] args) {

        Visitante p = new Visitante("Jorge", 19, "homem");
        Bolsista p0 = new Bolsista("Maria", 15, "mulher", 243, "Java POO", 50);
        Aluno p1 = new Aluno("Maria", 15, "mulher", 243, "Java POO");
        Funcionario p2 = new Funcionario("Rogerio", 35, "homem", "RH");
        Professor p3 = new Professor("Raimundo", 49, "Homem", "Matematica", 2500f);

        
        p0.pagarMensalidade();
    }
}
