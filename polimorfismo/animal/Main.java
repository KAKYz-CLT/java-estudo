package polimorfismo.animal;

public class Main {
    public static void main(String[] args) {
        Mamifero m = new Mamifero(5.0f, 3, 4, "preto");
        Reptil r = new Reptil(2.5f, 2, 4, "verde");
        Peixe p = new Peixe(1.0f, 1, 0, "azul");
        Ave a = new Ave(0.5f, 1, 2, "vermelho");

        m.locomover();
        r.locomover();
        p.locomover();
        a.locomover();
    }
}