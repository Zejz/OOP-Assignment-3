import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class CarView extends JFrame implements UpdateView {
    public static final int X = 800;
    public static final int Y = 800;

    private final DrawPanel drawPanel = new DrawPanel(X, Y - 240);
    private final JPanel controlPanel = new JPanel();
    private final JPanel gasPanel = new JPanel();
    private final JLabel gasLabel = new JLabel("Amount of gas");

    private final JButton gasButton = new JButton("Gas");
    private final JButton brakeButton = new JButton("Brake");
    private final JButton leftButton = new JButton("← Turn left ←");
    private final JButton rightButton = new JButton("→ Turn right →");
    private final JButton turboOnButton = new JButton("Saab Turbo on");
    private final JButton turboOffButton = new JButton("Saab Turbo off");
    private final JButton addCarButton = new JButton("Add car");
    private final JButton removeCarButton = new JButton("Remove car");
    private final JButton startButton = new JButton("Start all cars");
    private final JButton stopButton = new JButton("Stop all cars");

    private int gasAmount = 50;
    private int displayedCarCount;

    public CarView(String frameName) {
        initComponents(frameName);
    }

    private void initComponents(String title) {
        setTitle(title);
        setPreferredSize(new Dimension(X, Y));
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        add(drawPanel);

        JSpinner gasSpinner = new JSpinner(new SpinnerNumberModel(gasAmount, 0, 100, 1));
        gasSpinner.addChangeListener(event ->
                gasAmount = ((Number) gasSpinner.getValue()).intValue());
        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);
        add(gasPanel);

        controlPanel.setLayout(new GridLayout(2, 4));
        controlPanel.add(gasButton);
        controlPanel.add(turboOnButton);
        controlPanel.add(brakeButton);
        controlPanel.add(turboOffButton);
        controlPanel.add(leftButton);
        controlPanel.add(rightButton);
        controlPanel.add(addCarButton);
        controlPanel.add(removeCarButton);
        controlPanel.setPreferredSize(new Dimension((X / 2) + 4, 200));
        controlPanel.setBackground(Color.CYAN);
        add(controlPanel);

        startButton.setBackground(Color.BLUE);
        startButton.setForeground(Color.GREEN);
        startButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        add(startButton);

        stopButton.setBackground(Color.RED);
        stopButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        add(stopButton);

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public int getGasAmount() {
        return gasAmount;
    }

    public void setGasActionListener(ActionListener listener) {
        gasButton.addActionListener(listener);
    }

    public void setBrakeActionListener(ActionListener listener) {
        brakeButton.addActionListener(listener);
    }

    public void setTurnLeftActionListener(ActionListener listener) {
        leftButton.addActionListener(listener);
    }

    public void setTurnRightActionListener(ActionListener listener) {
        rightButton.addActionListener(listener);
    }

    public void setTurboOnActionListener(ActionListener listener) {
        turboOnButton.addActionListener(listener);
    }

    public void setTurboOffActionListener(ActionListener listener) {
        turboOffButton.addActionListener(listener);
    }

    public void setAddCarActionListener(ActionListener listener) {
        addCarButton.addActionListener(listener);
    }

    public void setRemoveCarActionListener(ActionListener listener) {
        removeCarButton.addActionListener(listener);
    }

    public void setStartActionListener(ActionListener listener) {
        startButton.addActionListener(listener);
    }

    public void setStopActionListener(ActionListener listener) {
        stopButton.addActionListener(listener);
    }

    @Override
    public void updateView(List<Car> cars) {
        while (displayedCarCount < cars.size()) {
            drawPanel.addCar(cars.get(displayedCarCount).getModelName());
            displayedCarCount++;
        }
        while (displayedCarCount > cars.size()) {
            drawPanel.removeCar(displayedCarCount - 1);
            displayedCarCount--;
        }
        for (int i = 0; i < cars.size(); i++) {
            drawPanel.moveit(i, (int) Math.round(cars.get(i).getX()),
                    (int) Math.round(cars.get(i).getY()));
        }
        drawPanel.repaint();
    }
}
