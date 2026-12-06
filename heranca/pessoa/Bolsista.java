package heranca.pessoa;

public class Bolsista extends Aluno {

    // Atributos
    private int bolsa;
    private boolean bolsaAtiva;
    private boolean ativo;

    // Construtor
    Bolsista(
        String nome, int idade, String sexo,
        int matricula, String curso, int bolsa
    ) {
        super(nome, idade, sexo, matricula, curso);
        setBolsa(bolsa);
        this.ativo = false;
        this.bolsaAtiva = false;
    }

    // Metodos herdados
    @Override
    protected void apresentar() {
        System.out.printf("\nOla me chamo %s tenho %d anos, sou %s %s e recebo uma bolsa de %d%%",
            getNome(), getIdade(), getSexo(),
            (isBolsaAtiva() ?
            " matriculado(a) no curso " + getCurso() + " matricula Nº" + getMatricula() + " Com uma bolsa de " + getBolsa()
            :
            " e cancelei minha matricula no curso " + getCurso())
        );
    }

    @Override
    protected void pagarMensalidade() {
        if (this.ativo == false) {
            lancarArgumentoInvalido("Aluno nao esta ativo, matricula cancelada");
        }

        if (this.bolsaAtiva == false) {
            System.out.printf("\n%s pagou a mensalidade do curso %s sem desconto", getNome(), getCurso());
            this.bolsaAtiva = true;

        } else {
            System.out.printf("\n%s pagou a mensalidade do curso %s com um desconto de %d%%", getNome(), getCurso(), getBolsa());
        }
    }

    @Override
    void cancelarMatricula() {
        super.cancelarMatricula();
        this.bolsaAtiva = false;
    }

    // Metodos da classe
    void renovarBolsa() {
        if (this.ativo == false) {
            lancarArgumentoInvalido("Bolsa nao pode ser renovada pois o aluno nao esta ativo");
        }

        if (this.bolsaAtiva == true) {
            lancarArgumentoInvalido("Bolsa ja esta ativa, nao pode ser renovada");

        } else {
            System.out.printf("\n%s renovou a bolsa do curso %s com um desconto de %d%%", getNome(), getCurso(), getBolsa());
        }


        this.bolsaAtiva = true;
    }

    // Getters
    public int getBolsa() {
        return bolsa;
    }

    public boolean isBolsaAtiva() {
        return bolsaAtiva;
    }

    // Setters
    private void setBolsa(int bolsa) {
        if (bolsa <= 0 || bolsa > 100) {
            lancarArgumentoInvalido("Parametro bolsa deve ser positivo e menor que 100%");
        }

        this.bolsa = bolsa;
    }


}
