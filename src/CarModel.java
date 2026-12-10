import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class CarModel {
    private static final int CAR_WIDTH = 115;
    private static final int CAR_HEIGHT = 55;

    private final List<Car> cars = new ArrayList<>();
    private final int panelWidth;
    private final int panelHeight;

    private UpdateView updateView;

    public CarModel(int panelWidth, int panelHeight) {
        this.panelWidth = panelWidth;
        this.panelHeight = panelHeight;
    }

    public void setUpdateView(UpdateView updateView) {
        this.updateView = updateView;
        notifyView();
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(new ArrayList<>(cars));
    }

    public void addCar(Car car) {
        cars.add(Objects.requireNonNull(car));
        notifyView();
    }

    public void moveCars() {
        for (Car car : cars) {
            car.move();

            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            int direction = car.getDirection();

            boolean hitBoundary =
                    (x < 0 && direction == 180)
                    || (x > panelWidth - CAR_WIDTH && direction == 0)
                    || (y < 0 && direction == 270)
                    || (y > panelHeight - CAR_HEIGHT && direction == 90);

            if (hitBoundary) {
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                car.startEngine();
            }
        }

        notifyView();
    }

    public void gas(int amount) {
        double gasAmount = amount / 100.0;

        for (Car car : cars) {
            car.gas(gasAmount);
        }

        notifyView();
    }

    public void brake(int amount) {
        double brakeAmount = amount / 100.0;

        for (Car car : cars) {
            car.brake(brakeAmount);
        }

        notifyView();
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }

        notifyView();
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }

        notifyView();
    }

    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }

        notifyView();
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }

        notifyView();
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOn();
            }
        }

        notifyView();
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOff();
            }
        }

        notifyView();
    }

    private void notifyView() {
        if (updateView != null) {
            updateView.updateView(getCars());
        }
    }
}