import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CarController {
    private static final int DELAY = 50;

    private final CarModel model;
    private final Timer timer = new Timer(DELAY, new TimerListener());

    public CarController(CarModel model) {
        this.model = model;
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

    public void addRandomCar() {
        model.addRandomCar();
    }

    public void removeCar() {
        model.removeCar();
    }

    private class TimerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            model.moveCars();
        }
    }
}
