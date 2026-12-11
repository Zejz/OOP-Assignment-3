public class SaabFactory implements CarFactory {
    @Override
    public Car createCar(int x, int y) {
        return new Saab95(x, y);
    }
}
