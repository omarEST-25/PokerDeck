import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {

    ArrayList<Card> deck = new ArrayList<>();
    ArrayList<Card> discarded = new ArrayList<>();

    public Deck() {

        String[] palos = {"Corazones", "Diamantes", "Picas", "Treboles"};

        String[] valores = {
                "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "J", "Q", "K", "A"
        };

        for (String palo : palos) {

            String color;

            if (palo.equals("Corazones") || palo.equals("Diamantes")) {
                color = "Rojo";
            } else {
                color = "Negro";
            }

            for (String valor : valores) {

                Card carta = new Card(palo, color, valor);

                deck.add(carta);
            }
        }
    }

    public void shuffle() {

        Collections.shuffle(deck);

        System.out.println("Se mezcló el Deck.");
    }
    public void head() {

        if (deck.isEmpty()) {
            System.out.println("No hay cartas.");
            return;
        }

        Card carta = deck.remove(0);

        discarded.add(carta);

        System.out.println(carta);

        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
    public void pick() {

        if (deck.isEmpty()) {
            System.out.println("No hay cartas.");
            return;
        }

        Random random = new Random();

        int indice = random.nextInt(deck.size());

        Card carta = deck.remove(indice);

        discarded.add(carta);

        System.out.println(carta);

        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
    public void hand() {

        if (deck.size() < 5) {
            System.out.println("No hay suficientes cartas.");
            return;
        }

        for (int i = 0; i < 5; i++) {

            Card carta = deck.remove(0);

            discarded.add(carta);

            System.out.println(carta);
        }

        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }
}