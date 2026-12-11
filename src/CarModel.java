import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class CarModel {
    public static final int MAX_CARS = 10;

    private final List<Car> cars = new ArrayList<>();
    private final int panelWidth;
    private final int panelHeight;
    private final Random random = new Random();
    private final CarFactory[] factories = {new VolvoFactory(), new SaabFactory()};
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
        if (cars.size() < MAX_CARS) {
            cars.add(Objects.requireNonNull(car));            car.startEngine();
            notifyView();
        }
    }

    public void addRandomCar() {
        int x = random.nextInt(Math.max(1, panelWidth - 115));
        int y = random.nextInt(Math.max(1, panelHeight - 55));
        addCar(factories[random.nextInt(factories.length)].createCar(x, y));
    }

    public void removeCar() {
        if (!cars.isEmpty()) {
            cars.remove(cars.size() - 1);
            notifyView();
        }
    }

    public void moveCars() {
        for (Car car : cars) {
            car.move();
            car.hitBorder(panelWidth, panelHeight);
        }
        notifyView();
    }

    public void gas(int amount) {
        for (Car car : cars) {
            car.gas(amount / 100.0);
        }
        notifyView();
    }

    public void brake(int amount) {
        for (Car car : cars) {
            car.brake(amount / 100.0);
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
