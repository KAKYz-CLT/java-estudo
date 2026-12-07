package polimorfismo.animal;

import java.util.Set;

public class Mamifero extends Animal {
    private String corPelo;
    private static Set<String> CORES_PELO_VALIDAS = Set.of("preto", "branco", "caramelo");

    // Construtor
    Mamifero(
        float peso, int idade,
        int membros, String corPelo
    ) {
        super(peso, idade, membros);
        setCorPelo(corPelo);
    }

    

    // Metodos abstratos
    @Override
    protected void locomover() {
        System.out.println("Correndo");
    }

    @Override
    protected void alimentar() {
        System.out.println("Mamando");
    }

    @Override 
    protected void emitirSom() {
        System.out.println("Som de mamifero");
    }
    
    // Getters
    public String getCorPelo() {
        return corPelo;
    }

    // Setters
    private void setCorPelo(String corPelo) {
        if (corPelo == null || corPelo.isBlank()) {
            erro("Cor do pelo inválida. A cor do pelo não pode ser nula ou vazia.");

        } else if (!CORES_PELO_VALIDAS.contains(corPelo.trim().toLowerCase())) {
            erro("Cor do pelo inválida. A cor do pelo deve ser preto, branco ou caramelo.");

        }

        this.corPelo = corPelo.trim().toLowerCase();
    }
}
