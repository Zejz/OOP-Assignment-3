import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TimerListener implements ActionListener {
    private final CarModel model;

    public TimerListener(CarModel model) {
        this.model = model;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        model.moveCars();
    }
}