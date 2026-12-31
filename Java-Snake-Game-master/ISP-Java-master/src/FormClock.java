import java.awt.event.HierarchyEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JTextField;
import javax.swing.Timer;

final class FormClock {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("hh:mm:ss a");

    static void update(JTextField date, JTextField time, LocalDateTime now) {
        String today = now.toLocalDate().toString();
        if (!today.equals(date.getText())) date.setText(today);
        time.setText(now.format(TIME));
    }

    static void attach(JTextField date, JTextField time) {
        Timer timer = new Timer(1000, event -> update(date, time, LocalDateTime.now()));
        time.addHierarchyListener(event -> {
            if ((event.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) == 0) return;
            if (time.isShowing()) {
                update(date, time, LocalDateTime.now());
                timer.start();
            } else {
                timer.stop();
            }
        });
        update(date, time, LocalDateTime.now());
        if (time.isShowing()) timer.start();
    }
}
