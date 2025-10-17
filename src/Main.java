import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> animais = new ArrayList<>();

        animais.add(new Cachorro("Luck"));
        animais.add(new Cachorro("Teddy"));
        animais.add(new Gato("Jasmim"));
        animais.add(new Gato("Polaroid"));

        for (int i = 0; i < animais.size(); i++) {
            Animal animal = animais.get(i);

            // Chamar o animal (mostrar o nome)
            System.out.println("Chamando: " + animal.nome);

            // Mostrar que está dormindo
            animal.dormir();

            // Fazer som
            animal.fazerSom();

            System.out.println(); // Linha em branco para separar
        }
    }
}

