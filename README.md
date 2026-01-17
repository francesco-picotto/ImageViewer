# Image Viewer

A desktop image viewer application built with Java Swing, featuring intuitive gesture-based navigation and clean architecture following software engineering best practices.

## Features

- **Gesture Navigation**: Drag/swipe images left or right to navigate
- **Button Navigation**: Previous/Next buttons for traditional control
- **Keyboard Shortcuts**: Use arrow keys (← →) for quick navigation
- **Auto-scaling**: Images automatically scale to fit the screen while maintaining aspect ratio
- **Circular Navigation**: Seamlessly loop through images forward and backward
- **Two Modes**: Run with mock data (demo) or real images from file system

## Architecture

This project implements several key software engineering patterns and principles:

### Design Patterns

- **MVP (Model-View-Presenter)**: Separates presentation logic from UI implementation
    - `ImagePresenter`: Coordinates between model and view
    - `ImageDisplay`: View interface for rendering
    - `Image`: Model representing image data

- **Command Pattern**: Encapsulates navigation actions as objects
    - `Command`: Generic command interface
    - `NextImageCommand`, `PreviousImageCommand`: Concrete implementations

- **Strategy Pattern**: Allows different image loading strategies
    - `ImageLoader`: Strategy interface
    - `FileImageLoader`: Loads from file system
    - `MockImageLoader`: Provides test data

- **Null Object Pattern**: Provides safe default behavior
    - `Shift.Null`, `Released.Null`: Default gesture handlers

### SOLID Principles

- **Single Responsibility**: Each class has one clear purpose
- **Open/Closed**: Extensible through interfaces (new image sources, new commands)
- **Liskov Substitution**: ImageLoader implementations are interchangeable
- **Interface Segregation**: Small, focused interfaces (Command, Image, ImageLoader)
- **Dependency Inversion**: High-level modules depend on abstractions, not implementations

### Project Structure

```
src/main/java/software/ulpgc/imageviewer/
├── image/                      # Core domain interfaces
│   ├── Image.java
│   ├── ImageLoader.java
│   └── ImageDisplay.java
├── swing/                      # UI implementation
│   ├── Main.java
│   ├── MainFrame.java
│   ├── PathFrame.java
│   └── SwingImageDisplay.java
├── app/                        # Business logic
│   └── FileImageLoader.java
├── command/                    # Command pattern
│   ├── Command.java
│   ├── NextImageCommand.java
│   └── PreviousImageCommand.java
├── mocks/                      # Test utilities
│   └── MockImageLoader.java
└── ImagePresenter.java         # Presenter (MVP)
```

## Getting Started

### Prerequisites

- Java 11 or higher
- No external dependencies required (uses Java SE only)

### Running the Application

**Demo Mode (No images required):**
```bash
javac software/ulpgc/imageviewer/**/*.java
java software.ulpgc.imageviewer.swing.Main
```

**Real Image Mode:**

1. Set `USE_MOCK_MODE = false` in `Main.java`
2. Compile and run as above
3. Select a folder containing images (JPG, PNG, JPEG, BMP, TIFF, GIF)

**Command Line:**
```bash
# Force mock mode
java software.ulpgc.imageviewer.swing.Main --mock
```

## Supported Image Formats

- JPG / JPEG
- PNG
- BMP
- TIFF
- GIF (static, first frame only)

## Navigation Controls

| Action | Control |
|--------|---------|
| Next Image | Right arrow key, Next button, or drag left |
| Previous Image | Left arrow key, Prev button, or drag right |
| Exit | Close window or Cancel in folder dialog |

## Design Decisions

### Why MVP?
The Model-View-Presenter pattern provides clear separation of concerns, making the code testable and maintainable. The presenter handles all presentation logic without knowing about Swing specifics.

### Why Gesture Navigation?
Drag gestures provide a modern, intuitive interface similar to mobile photo galleries. The implementation shows real-time feedback during dragging and commits to the next image when the drag exceeds 50% of the screen width.

### Why Circular Image Structure?
Each `Image` instance knows its neighbors, creating a circular linked structure. This eliminates the need for index management and provides O(1) navigation in both directions.

### Why Mock Mode?
Mock mode allows immediate testing and demonstration without requiring image files. It's particularly useful for:
- Running the application in educational/demo contexts
- Testing gesture navigation logic
- GitHub repository demonstrations

## Extension Points

The architecture makes it easy to extend the application:

- **New Image Sources**: Implement `ImageLoader` (e.g., network, database)
- **New Commands**: Implement `Command` (e.g., zoom, rotate, delete)
- **New Views**: Implement `ImageDisplay` (e.g., web view, mobile view)
- **New Gestures**: Extend `ImageDisplay` interfaces (e.g., pinch-to-zoom)

## License

This project is available for educational purposes.