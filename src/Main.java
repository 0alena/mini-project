import ru.vsu.oop.emtseva.task.HashMultiSet;
import ru.vsu.oop.emtseva.task.HashSet;
import ru.vsu.oop.emtseva.task.MultiSet;
import ru.vsu.oop.emtseva.task.Set;


import java.util.Random;

public class Main {
    public static void main(String[] args) {
        String[] candidates = {"Вася", "Митя", "Коля", "Маша"};

        MultiSet<String> votes = new HashMultiSet<>();  // счётчик голосов по кандидатам
        Set<String> participants = new HashSet<>();     // кто уже голосовал (уникальные)

        Random rnd = new Random();
        int attempts = 50 + rnd.nextInt(51);

        System.out.println("--- Школьные выборы президента ---");
        System.out.println("Кандидаты: Вася, Митя, Коля, Маша");
        System.out.println("Собираем " + attempts + " голоса(ов) участников\n");

        for (int i = 0; i < attempts; i++) {
            String voterId = "ученик-" + (1 + rnd.nextInt(80));
            String chosen = candidates[rnd.nextInt(candidates.length)];

            // учитываем только первый голос участника
            if (participants.add(voterId)) {
                votes.add(chosen);
            }
        }

        System.out.println("--- Результаты (только уникальные голоса) ---");
        for (String name : candidates) {
            System.out.println(name + ": " + votes.count(name) + " гол.");
        }

        System.out.println("Всего засчитанных голосов: " + votes.size());

        // победитель + ничья
        String winner = null;
        int maxVotes = -1;
        boolean tie = false;
        for (String name : candidates) {
            int c = votes.count(name);
            if (c > maxVotes) {
                maxVotes = c;
                winner = name;
                tie = false;
            } else if (c == maxVotes) {
                tie = true;
            }
        }

        System.out.println("\n--- итоги ---");
        if (tie) {
            System.out.println("Ничья. Нужен второй тур.");
        } else {
            System.out.println("Победитель: " + winner + " (" + maxVotes + " гол.)");
        }
    }
}
