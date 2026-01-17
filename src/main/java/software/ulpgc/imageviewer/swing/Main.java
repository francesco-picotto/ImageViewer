package software.ulpgc.imageviewer.swing;

import software.ulpgc.imageviewer.ImagePresenter;
import software.ulpgc.imageviewer.app.FileImageLoader;
import software.ulpgc.imageviewer.image.Image;
import software.ulpgc.imageviewer.command.NextImageCommand;
import software.ulpgc.imageviewer.command.PreviousImageCommand;
import software.ulpgc.imageviewer.mocks.MockImageLoader;

import javax.swing.*;
import java.io.File;
import java.net.MalformedURLException;

/**
 * Main entry point for the Image Viewer application.
 *
 * This application supports two modes:
 * 1. Mock Mode: Displays colored rectangles for demonstration purposes (no image files needed)
 * 2. Real Mode: Loads actual images from a user-selected directory
 *
 * Features:
 * - Drag/swipe gesture navigation between images
 * - Previous/Next button navigation
 * - Keyboard arrow key navigation
 * - Automatic image scaling to fit screen
 *
 */
public class Main {
    /**
     * Set to true to run in demonstration mode with colored rectangles.
     * Set to false to load real images from file system.
     *
     * Mock mode is useful for:
     * - Testing the application without image files
     * - Demonstrating gesture navigation
     * - GitHub repository demonstrations
     */
    private static final boolean USE_MOCK_MODE = true;

    /**
     * Application entry point.
     * Checks command line arguments for --mock flag, then launches appropriate mode.
     *
     * @param args Command line arguments. Use --mock to force mock mode.
     */
    public static void main(String[] args) {
        // Check if mock mode is requested via command line argument
        boolean useMock = USE_MOCK_MODE || (args.length > 0 && args[0].equals("--mock"));

        if (useMock) {
            runWithMockImages();
        } else {
            runWithRealImages();
        }
    }

    /**
     * Launches the application in mock mode with colored rectangles.
     * This mode does not require any image files and immediately displays the viewer.
     */
    private static void runWithMockImages() {
        SwingUtilities.invokeLater(() -> {
            try {
                // Load mock images (red, green, blue rectangles)
                Image image = new MockImageLoader().load();

                // Create and display the main frame with mock images
                createAndShowMainFrame(image);
            } catch (MalformedURLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Error initializing application: " + e.getMessage(),
                        "Initialization Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Launches the application in real mode with file system images.
     * Displays a directory selection dialog for the user to choose an image folder.
     */
    private static void runWithRealImages() {
        SwingUtilities.invokeLater(() -> {
            try {
                // Create and show path selection dialog
                PathFrame pathFrame = new PathFrame();
                pathFrame.setOnPathSelected(path -> {
                    try {
                        pathFrame.dispose();
                        loadAndShowImages(path);
                    } catch (MalformedURLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null,
                                "Error loading images: " + e.getMessage(),
                                "Loading Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                });
                pathFrame.setVisible(true);
            } catch (MalformedURLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Error initializing path selector: " + e.getMessage(),
                        "Initialization Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Loads images from the specified directory and displays them.
     * Validates the directory and checks for supported image files.
     *
     * @param path The absolute path to the directory containing images
     * @throws MalformedURLException If there's an error creating the main frame
     */
    private static void loadAndShowImages(String path) throws MalformedURLException {
        System.out.println("Loading images from: " + path);

        // Validate directory exists
        File folder = new File(path);
        if (!folder.exists() || !folder.isDirectory()) {
            JOptionPane.showMessageDialog(null,
                    "Invalid directory: " + path,
                    "Directory Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Load images from directory
        FileImageLoader loader = new FileImageLoader(folder);
        Image image = loader.load();

        // Check if any images were found
        if (image == null) {
            JOptionPane.showMessageDialog(null,
                    "No images found in directory.\n\nSupported formats: JPG, PNG, JPEG, BMP, TIFF, GIF",
                    "No Images Found",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        System.out.println("Images loaded successfully");

        // Create and display the main frame
        createAndShowMainFrame(image);
    }

    /**
     * Creates the main application frame and sets up the image viewer with navigation commands.
     *
     * @param image The first image to display (or mock image in demo mode)
     * @throws MalformedURLException If there's an error loading UI resources
     */
    private static void createAndShowMainFrame(Image image) throws MalformedURLException {
        System.out.println("Creating main frame...");

        // Create main window
        MainFrame mainFrame = new MainFrame();

        // Set up presenter with gesture support
        ImagePresenter presenter = new ImagePresenter(mainFrame.getImageDisplay());
        presenter.show(image);

        // Register navigation commands for buttons and keyboard
        mainFrame.add("Prev", new PreviousImageCommand(presenter));
        mainFrame.add("Next", new NextImageCommand(presenter));

        // Display the window
        mainFrame.setVisible(true);

        System.out.println("Main frame displayed");
    }
}