package models;

import java.util.List;
import java.util.ArrayList;

/**
 * SINGLETON PATTERN with POLYMORPHISM demonstration
 * StudyAI provides AI-powered study recommendations based on task types.
 * POLYMORPHISM: Uses instanceof to check task types and provide tailored advice.
 */
public class StudyAI {
    private static StudyAI instance;

    private StudyAI() {}

    public static StudyAI getInstance() {
        if (instance == null) {
            instance = new StudyAI();
        }
        return instance;
    }

    /**
     * Analyzes schedule and provides recommendations based on task types.
     * POLYMORPHISM: Different advice based on actual object type, not reference type.
     */
    public List<String> analyzeSchedule(List<Task> tasks) {
        List<String> recommendations = new ArrayList<>();

        for (Task task : tasks) {
            // POLYMORPHISM: instanceof checks actual object type
            if (task instanceof Assignment) {
                recommendations.add("Deadline mepet! Fokus pada " + task.getTitle());
            } else if (task instanceof Routine) {
                recommendations.add("Jangan lupa istirahat saat " + task.getTitle());
            } else if (task instanceof Meeting) {
                recommendations.add("Persiapkan diri untuk meeting: " + task.getTitle());
            }
        }
        return recommendations;
    }

    public String getOverallAdvice(List<Task> tasks) {
        long assignmentCount = tasks.stream().filter(t -> t instanceof Assignment).count();
        long routineCount = tasks.stream().filter(t -> t instanceof Routine).count();
        long meetingCount = tasks.stream().filter(t -> t instanceof Meeting).count();

        if (assignmentCount > 3) {
            return "Wah, banyak tugas! Yuk prioritaskan yang paling mendesak.";
        } else if (meetingCount > 2) {
            return "Meeting padat! Pastikan koneksi internet stabil.";
        } else if (routineCount > 3) {
            return "Konsisten dengan rutinitas! Pertahankan semangat belajar.";
        }
        return "Semangat belajar! Kamu bisa mencapai target minggu ini!";
    }
}