package fitness;


public class FitnessApp {
    public static void main(String[] args) {
        FitnessTracker tracker = new FitnessTracker();

        // Create observers
        WorkoutLogger logger = new WorkoutLogger();
        CalorieGoalNotifier notifier = new CalorieGoalNotifier(tracker, 300);
        AchievementTracker achievements = new AchievementTracker();

        // Subscribe observers
        tracker.attach(logger);
        tracker.attach(notifier);
        tracker.attach(achievements);

        System.out.println("Starting fitness tracking session...\n");

        // Log workouts
        tracker.logWorkout("Morning Run", 25, 280);
        tracker.logWorkout("Cycling", 40, 320);
        tracker.logWorkout("Swimming", 30, 250);
        tracker.logWorkout("Strength Training", 45, 180);
        tracker.logWorkout("Yoga", 60, 150);

        System.out.println("\nSession complete.");
        System.out.println("Total workouts: " + tracker.getWorkoutCount());
        System.out.println("Total calories burned: " + tracker.getTotalCaloriesBurned() + " kcal");
    }
}