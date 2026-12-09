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

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. Nested panels and layout managers
 * in {@link #buildForm()} stack the two labelled text fields vertically, with
 * the "Submit" and "Cancel" buttons centred in a row beneath them, matching the
 * target screenshot in the notes.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form with stacked name fields and a centred row of buttons.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel panel = new JPanel(new BorderLayout(0, 8));
    panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 12, 20));

    JPanel fields = new JPanel(new GridLayout(2, 1, 0, 8));
    JPanel firstNameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
    firstNameRow.add(new JLabel("First name:"));
    firstNameRow.add(new JTextField(12));
    JPanel lastNameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
    lastNameRow.add(new JLabel("Last name:"));
    lastNameRow.add(new JTextField(12));
    fields.add(firstNameRow);
    fields.add(lastNameRow);

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    panel.add(fields, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.SOUTH);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
