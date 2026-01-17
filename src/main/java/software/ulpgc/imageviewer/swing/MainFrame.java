package software.ulpgc.imageviewer.swing;

import software.ulpgc.imageviewer.image.ImageDisplay;
import software.ulpgc.imageviewer.command.Command;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Main application window.
 * Creates the UI with navigation buttons and keyboard controls.
 * Uses BorderLayout with buttons on the sides and image display in the center.
 */
public class MainFrame extends JFrame {
    private ImageDisplay imageDisplay;
    private final Map<String, Command> commands;

    public MainFrame() throws MalformedURLException {
        URL url = new URL("https://sunrust.org/wiki/images/a/a9/Gallery_icon.png");
        ImageIcon icon = new ImageIcon(url);
        this.commands = new HashMap<>();
        this.setTitle("Image Viewer (Desktop version)");
        this.setIconImage(icon.getImage());
        this.setSize(Toolkit.getDefaultToolkit().getScreenSize());
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.add(createImageDisplay());
        this.add(createWestToolbar(), BorderLayout.WEST);
        this.add(createEastToolbar(), BorderLayout.EAST);
        this.addKeyListener(createArrowKeyListener());
    }

    /**
     * Creates the west toolbar containing the Previous button.
     */
    private Component createWestToolbar() throws MalformedURLException {
        JPanel panel = new JPanel();
        panel.setBackground(Color.DARK_GRAY);
        panel.setLayout(new BoxLayout(panel, BoxLayout.LINE_AXIS));
        panel.add(createButton("Prev"));
        return panel;
    }

    /**
     * Creates the east toolbar containing the Next button.
     */
    private Component createEastToolbar() throws MalformedURLException {
        JPanel panel = new JPanel();
        panel.setBackground(Color.DARK_GRAY);
        panel.setLayout(new BoxLayout(panel, BoxLayout.LINE_AXIS));
        panel.add(createButton("Next"));
        return panel;
    }

    /**
     * Creates a navigation button with icon and command binding.
     * @param label Button label ("Prev" or "Next")
     */
    private Component createButton(String label) throws MalformedURLException {
        JButton button = new JButton(label);
        URL url;
        if (Objects.equals(label, "Prev")) {
            url = new URL("https://cdn2.iconfinder.com/data/icons/deus/24/chevron-left-32.png");
        } else {
            url = new URL("https://cdn2.iconfinder.com/data/icons/deus/24/chevron-right-32.png");
        }
        ImageIcon icon = new ImageIcon(url);
        button.setIcon(icon);
        button.setText("");
        button.setBackground(Color.DARK_GRAY);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        // Execute command when button is clicked
        button.addActionListener(e -> commands.get(label).execute());
        return button;
    }

    /**
     * Creates keyboard listener for arrow key navigation.
     */
    private KeyListener createArrowKeyListener() {
        return new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    commands.get("Prev").execute();
                } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    commands.get("Next").execute();
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {}

            @Override
            public void keyReleased(KeyEvent e) {}
        };
    }

    /**
     * Creates the central image display component.
     */
    private Component createImageDisplay() {
        SwingImageDisplay display = new SwingImageDisplay();
        this.imageDisplay = display;
        return display;
    }

    /**
     * Registers a command with a name.
     * Commands are executed when buttons are clicked or keys are pressed.
     * @param name Command name ("Prev" or "Next")
     * @param command The command to execute
     */
    public void add(String name, Command command) {
        commands.put(name, command);
    }

    public ImageDisplay getImageDisplay() {
        return imageDisplay;
    }
}