package fitness;


public class Workout {
    private final String exercise;
    private final int durationMinutes;
    private final int caloriesBurned;

    public Workout(String exercise, int durationMinutes, int caloriesBurned) {
        this.exercise = exercise;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
    }

    // Getters
    public String getExercise() { return exercise; }
    public int getDurationMinutes() { return durationMinutes; }
    public int getCaloriesBurned() { return caloriesBurned; }

    @Override
    public String toString() {
        return String.format("'%s' – %d min, %d kcal", exercise, durationMinutes, caloriesBurned);
    }
}