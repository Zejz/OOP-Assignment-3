import javax.swing.SwingUtilities;

public class CarApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CarModel model = new CarModel(
                    CarView.X,
                    CarView.Y - 240
            );

            model.addCar(new Volvo240(100, 200));
            model.addCar(new Saab95(100, 300));

            CarController controller = new CarController(model);
            CarView view = new CarView("CarSim 1.0");

            model.setUpdateView(view);

            view.setGasActionListener(
                    event -> controller.gas(view.getGasAmount())
            );
            view.setBrakeActionListener(
                    event -> controller.brake(view.getGasAmount())
            );
            view.setTurnLeftActionListener(
                    event -> controller.turnleft()
            );
            view.setTurnRightActionListener(
                    event -> controller.turnright()
            );
            view.setTurboOnActionListener(
                    event -> controller.turboOn()
            );
            view.setTurboOffActionListener(
                    event -> controller.turboOff()
            );
            view.setStartActionListener(
                    event -> controller.startAllCars()
            );
            view.setStopActionListener(
                    event -> controller.stopAllCars()
            );

            controller.startTimer();
        });
    }
}