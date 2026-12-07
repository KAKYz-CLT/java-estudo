package polimorfismo.animal;

import java.util.Set;

public class Peixe extends Animal {
    private String corEscama;
    private static final Set<String> CORES_ESCAMA_VALIDAS =
    Set.of("prata", "azul", "amarelo");

    Peixe(float peso, int idade, int membros, String corEscama) {
        super(peso, idade, membros);
        setCorEscama(corEscama);
    }

    // Metodo da classe
    protected void soltarBolha() {
        System.out.println("Blup, BlUP!, BLUP!!");
    }

    // Metodos abstratos
    @Override
    protected void locomover() {
        System.out.println("Nadando");
    }

    @Override
    protected void alimentar() {
        System.out.println("Comendo substâncias");
    }

    @Override
    protected void emitirSom() {
        System.out.println("Som de peixe");
    }

    // Getters 
    public String getCorEscama() {
        return corEscama;
    }

    // Setters
    private void setCorEscama(String corEscama) {
        if (corEscama == null || corEscama.isBlank()) {
            erro("Cor da escama inválida. A cor da escama não pode ser nula ou vazia.");

        } else if (!CORES_ESCAMA_VALIDAS.contains(corEscama.trim().toLowerCase())) {
            erro("Cor da escama inválida. A cor da escama deve ser verde, azul ou amarelo.");

        }

        this.corEscama = corEscama;
    }

    

}
