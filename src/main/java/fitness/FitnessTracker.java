package fitness;

import java.util.ArrayList;
import java.util.List;


public class FitnessTracker implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private final List<Workout> workoutHistory = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        if (!workoutHistory.isEmpty()) {
            Workout latest = workoutHistory.get(workoutHistory.size() - 1);
            for (Observer observer : observers) {
                observer.update(latest);
            }
        }
    }

    public void logWorkout(String exercise, int durationMinutes, int caloriesBurned) {
        Workout workout = new Workout(exercise, durationMinutes, caloriesBurned);
        workoutHistory.add(workout);
        notifyObservers();
    }

    public int getTotalCaloriesBurned() {
        return workoutHistory.stream().mapToInt(Workout::getCaloriesBurned).sum();
    }

    public int getWorkoutCount() {
        return workoutHistory.size();
    }
}