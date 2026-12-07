package polimorfismo.animal;

import java.util.Set;

public class Ave extends Animal {
    private String corPena;
    private static final Set<String> CORES_PENA_VALIDAS =
    Set.of("branco", "preto", "vermelho", "azul", "amarelo");

    // Construtor
    Ave(float peso, int idade, int membros, String corPena) {
        super(peso, idade, membros);
        setCorPena(corPena);
    }

    // Metodo da classe
    protected void fazerNinho() {
        System.out.println("Fazendo ninho");
    }

    // Metodos abstratos
    @Override
    protected void locomover() {
        System.out.println("Voando");
    }

    @Override
    protected void alimentar() {
        System.out.println("Comendo frutas");
    }

    @Override 
    protected void emitirSom() {
        System.out.println("Som de ave");
    }

    // Getters
    public String getCorPena() {
        return corPena;
    }

    // Setters
    private void setCorPena(String corPena) {
        if (corPena == null || corPena.isBlank()) {
            erro("Cor da pena inválida. A cor da pena não pode ser nula ou vazia.");

        } else if (!CORES_PENA_VALIDAS.contains(corPena.trim().toLowerCase())) {
            erro("Cor da pena inválida. A cor da pena deve ser branco, preto, vermelho, azul ou amarelo.");

        }

        this.corPena = corPena;
    }
}
