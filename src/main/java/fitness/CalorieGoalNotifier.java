package fitness;

public class CalorieGoalNotifier implements Observer {
    private final FitnessTracker tracker;
    private final int dailyGoal;
    private boolean goalReached = false;

    public CalorieGoalNotifier(FitnessTracker tracker, int dailyGoal) {
        this.tracker = tracker;
        this.dailyGoal = dailyGoal;
    }

    @Override
    public void update(Workout workout) {
        if (goalReached) return;

        int total = tracker.getTotalCaloriesBurned();
        if (total >= dailyGoal) {
            System.out.println("[CalorieGoalNotifier] 🎉 Goal achieved! You've burned " +
                    total + " kcal (goal: " + dailyGoal + " kcal).");
            goalReached = true;
        }
    }
}