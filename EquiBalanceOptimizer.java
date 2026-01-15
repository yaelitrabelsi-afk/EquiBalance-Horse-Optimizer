import java.util.*;
import java.util.stream.Collectors;

class Horse {
    String name;
    int weightCapacity;
    int stamina; // 1-100
    int sessionsThisWeek;

    Horse(String name, int capacity, int stamina, int sessions) {
        this.name = name;
        this.weightCapacity = capacity;
        this.stamina = stamina;
        this.sessionsThisWeek = sessions;
    }

    // פונקציית ניקוד גאונית: שקלול סיבולת מול עומס
    public double getFitnessScore() {
        return stamina - (sessionsThisWeek * 5.5);
    }
}

public class EquiBalanceOptimizer {
    public static void main(String[] args) {
        List<Horse> stable = Arrays.asList(
            new Horse("Thunder", 100, 90, 10), // חזק אבל עייף
            new Horse("Daisy", 70, 95, 2),    // קטנה אבל רעננה
            new Horse("Spirit", 85, 80, 5)     // מאוזן
        );

        int patientWeight = 65;
        
        System.out.println("--- EquiBalance AI Optimizer 2026 ---");
        findBestHorse(stable, patientWeight);
    }

    public static void findBestHorse(List<Horse> horses, int weight) {
        // שימוש ב-Streams ו-Lambda Expressions (זה מה שמגייסים אוהבים לראות)
        Optional<Horse> bestMatch = horses.stream()
            .filter(h -> h.weightCapacity >= weight) // סינון ראשוני: יכול לשאת?
            .max(Comparator.comparingDouble(Horse::getFitnessScore)); // אופטימיזציה: מי הכי מתאים?

        if (bestMatch.isPresent()) {
            Horse h = bestMatch.get();
            System.out.println("Optimal Match Found: " + h.name + " (Score: " + h.getFitnessScore() + ")");
        } else {
            System.out.println("No suitable horse found for this patient.");
        }
    }
}
