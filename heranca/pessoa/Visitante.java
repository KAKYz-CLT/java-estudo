package heranca.pessoa;

public class Visitante extends Pessoa {

    // Construtor
    Visitante(String nome, int idade, String sexo) {
        super(nome, idade, sexo);
    }

    // Metodo herdado
    @Override
    protected void apresentar() {
        System.out.printf("\nOla me chamo %s tenho %d anos, sou %s", getNome(), getIdade(), getSexo());
    }
    
}
