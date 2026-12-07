package polimorfismo.animal;

import java.util.Set;

public class Reptil extends Animal {
    private String corEscama;
    private static Set<String> CORES_ESCAMA_VALIDAS = Set.of("verde", "vermelho", "amarelo");

    // Construtor
    Reptil(
        float peso, int idade,
        int membros, String corEscama
    ) {
        super(peso, idade, membros);
        setCorEscama(corEscama);
    }

    // Metodos abstratos
    @Override
    protected void locomover() {
        System.out.println("Rastejando");
    }

    @Override
    protected void alimentar() {
        System.out.println("Comendo vegetais");
    }

    @Override 
    protected void emitirSom() {
        System.out.println("Som de reptil");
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
            erro("Cor da escama inválida. A cor da escama deve ser verde, vermelho ou amarelo.");

        }

        this.corEscama = corEscama;
    }
    
}
