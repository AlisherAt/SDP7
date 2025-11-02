package fitness;


public class WorkoutLogger implements Observer {
    @Override
    public void update(Workout workout) {
        System.out.println("[WorkoutLogger] Logged: " + workout);
    }
}