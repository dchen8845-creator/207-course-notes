import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class RegistrationForm {

    public static JPanel buildForm() {
        // Two rows, two columns: each label sits next to its text field.
        JPanel fields = new JPanel(new GridLayout(2, 2, 5, 5));
        fields.add(new JLabel("First name:"));
        fields.add(new JTextField(12));
        fields.add(new JLabel("Last name:"));
        fields.add(new JTextField(12));

        // Buttons side by side, centred.
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(new JButton("Submit"));
        buttons.add(new JButton("Cancel"));

        // Fields on top, buttons underneath.
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(fields, BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return panel;
    }

    // main unchanged
}