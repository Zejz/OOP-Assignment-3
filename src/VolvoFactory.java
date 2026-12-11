public class VolvoFactory implements CarFactory {
    @Override
    public Car createCar(int x, int y) {
        return new Volvo240(x, y);
    }
}
