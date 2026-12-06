package heranca.pessoa;

public class Aluno extends Pessoa {

    // Atributos
    private int matricula;
    private boolean ativo;
    private String curso;

    // Construtor
    Aluno(String nome, int idade, String sexo, int matricula, String curso) {
        super(nome, idade, sexo);
        this.ativo = true;
        setMatricula(matricula);
        setCurso(curso);
    }

    // Metodos da classe
    @Override
    protected void apresentar() {
        System.out.printf("\nOla me chamo %s tenho %d anos, sou %s %s",
            getNome(), getIdade(), getSexo(), (ativo ? " matriculado(a) no curso " + curso + " matricula Nº" + matricula : " e cancelei minha matricula no curso " + curso)
        );
    }

    protected void pagarMensalidade() {
        if (this.ativo == true) {
            lancarArgumentoInvalido("Aluno ja esta ativo, nao pode pagar mensalidade");
        }

        if (this.ativo == false) {
            System.out.printf("\n%s pagou a mensalidade do curso %s", getNome(), curso);
            this. ativo = true;
        }
 
    }

    void cancelarMatricula() {
        if (this.ativo == false) {
            lancarArgumentoInvalido("Aluno ja esta inativo, nao pode cancelar matricula");
        }

        this.ativo = false;
    }

    // Getters
    public int getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }

    protected boolean isAtivo() {
        return ativo;
    }

    // Setters
    private void setMatricula(int matricula) {
        if (matricula <= 0 ) {
            lancarArgumentoInvalido("Parametro matricula deve ser positivo");
        }
    
        this.matricula = matricula;
    }
    
    private void setCurso(String curso) {
        if (curso == null || curso.isBlank()) {
            lancarArgumentoInvalido("Parametro curso vazio ou null");
        }
    
        this.curso = curso;
    }

}
