import javax.swing.Timer;

public class CarController {
    private static final int DELAY = 50;

    private final CarModel model;
    private final Timer timer;

    public CarController(CarModel model) {
        this.model = model;
        this.timer = new Timer(DELAY, new TimerListener(model));
    }

    public void startTimer() {
        timer.start();
    }

    public void gas(int amount) {
        model.gas(amount);
    }

    public void brake(int amount) {
        model.brake(amount);
    }

    public void turnleft() {
        model.turnLeft();
    }

    public void turnright() {
        model.turnRight();
    }

    public void startAllCars() {
        model.startAllCars();
    }

    public void stopAllCars() {
        model.stopAllCars();
    }

    public void turboOn() {
        model.turboOn();
    }

    public void turboOff() {
        model.turboOff();
    }
}