import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        List<String> firstClients = List.of(
                "Anya", "Sveta", "Olya",
                "Alexandra", "Ruslana", "Olesya", "Vika"
        );

        Queue<String> queue = new ArrayDeque<>(firstClients);

        while (!queue.isEmpty()) {
            String client = queue.poll();

            System.out.println(client + " сделала новый маникюр");

            if (Math.random() < 0.5) {
                String friend = "a friend of " + client;
                queue.add(friend);
                System.out.println("Записался новый клиент: " + friend);
            }
        }
    }
}
