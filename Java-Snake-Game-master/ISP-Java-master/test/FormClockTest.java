import java.time.LocalDateTime;
import java.util.Locale;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FormClockTest {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        SwingUtilities.invokeAndWait(() -> {
            JTextField date = new JTextField();
            JTextField time = new JTextField();
            LocalDateTime end = LocalDateTime.of(2024, 12, 31, 23, 59, 59);
            FormClock.update(date, time, end);
            if (!"2024-12-31".equals(date.getText()) || !"11:59:59 PM".equals(time.getText()))
                throw new AssertionError("Incorrect calendar year or time before midnight");
            FormClock.update(date, time, end.plusSeconds(1));
            if (!"2025-01-01".equals(date.getText()) || !"12:00:00 AM".equals(time.getText()))
                throw new AssertionError("Clock failed to cross midnight");
        });
    }
}
