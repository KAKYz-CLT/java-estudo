package polimorfismo.animal;

public abstract class Animal {
    private float peso;
    private int idade;
    private int membros;

    // Construtor
    Animal(float peso, int idade, int membros) {
        setPeso(peso);
        setIdade(idade);
        setMembros(membros);
    }

    // Metodos abstratos
    protected abstract void locomover();
    protected abstract void alimentar();
    protected abstract void emitirSom();

    // Getters
    public float getPeso() {
        return peso;
    }

    public int getIdade() {
        return idade;
    }

    public int getMembros() {
        return membros;
    }

    // Setters
    private void setPeso(float peso) {
        if (peso <= 0 ) {
            erro("Peso inválido. O peso deve ser um valor positivo.");
        } 

        this.peso = peso;
    }

    private void setIdade(int idade) {
        if (idade <= 0) {
            erro("Idade inválida. A idade deve ser um valor positivo.");
        }

        this.idade = idade;
    }

    private void setMembros(int membros) {
        if (membros < 0) {
            erro("Número de membros inválido. O número de membros deve ser um valor não negativo.");
        }

        this.membros = membros;
    }

    // Erros
    protected void erro (String mensagem) {
        throw new IllegalArgumentException("[ERROR] " + mensagem);
    }

    
}
