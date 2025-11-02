package fitness;

public class AchievementTracker implements Observer {
    private int workoutCount = 0;

    @Override
    public void update(Workout workout) {
        workoutCount++;
        switch (workoutCount) {
            case 1:
                System.out.println("[AchievementTracker] 🥇 First Workout! You've started your journey!");
                break;
            case 5:
                System.out.println("[AchievementTracker] 🏅 5 Workouts! Consistency is key!");
                break;
            case 10:
                System.out.println("[AchievementTracker] 🔥 10 Workouts! You're on fire!");
                break;
            case 25:
                System.out.println("[AchievementTracker] 💪 25 Workouts! True dedication!");
                break;
            case 50:
                System.out.println("[AchievementTracker] 🏆 50 Workouts! Fitness legend!");
                break;
        }
    }
}