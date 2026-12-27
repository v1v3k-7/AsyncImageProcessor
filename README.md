# AsyncImageProcessor

A Java & JavaFX desktop application built to explore and visually demonstrate **multithreading and concurrency** by splitting an image into tiles, processing them in parallel, and rendering each completed tile live onto a JavaFX `Canvas`.

## Features
- **Parallel Tile Processing:** Divides an input image into grid tiles and processes them concurrently using an `ExecutorService` thread pool (`Callable` / `Future`).
- **Producer–Consumer Architecture:** Worker threads push processed tiles into a thread-safe `LinkedBlockingDeque`, while JavaFX's `AnimationTimer` consumes and paints them onto the `Canvas` on the JavaFX Application Thread.
- **Extensible Filter Design:** Uses an `ImageFilter` interface (with a `GrayScale` implementation) so new filters can be added cleanly.
- **Auto-Scaled Viewport:** Scales large images to fit inside the application window while preserving aspect ratio.

## Preview
https://github.com/user-attachments/assets/86290179-04dd-4299-95d3-ac360a8f79a6




## Project Structure
```text
src/
├── Application/
│   └── Main.java              # JavaFX entry point, loads image, starts processor & handles shutdown
├── filter/
│   ├── ImageFilter.java       # Filter interface
│   └── GrayScale.java         # Grayscale filter using BufferedImage & Graphics2D
├── image/
│   ├── DrawImgOnCanvas.java   # Singleton Canvas renderer using AnimationTimer & LinkedBlockingDeque
│   └── ImgData.java           # Tile model holding FX Image and coordinates/dimensions
├── io/
│   ├── ImgReadInf.java        # Image reader interface
│   └── ImgRead.java           # Reads images from disk via ImageIO
└── processor/
    └── ImgProcess.java        # Splits image into tiles and submits filter tasks to ExecutorService
```

## Tech Stack
- **Language:** Java (JDK 8+)
- **UI:** JavaFX (`Application`, `Stage`, `Scene`, `Canvas`, `AnimationTimer`, `SwingFXUtils`)
- **Image Processing:** `java.awt.image.BufferedImage`, `javax.imageio.ImageIO`
- **Concurrency:** `ExecutorService`, `Callable`, `Future`, `LinkedBlockingDeque`

## Running the Project
1. Ensure you have a JDK with JavaFX configured (e.g., JDK 8 or OpenJFX).
2. Update the image path in `src/Application/Main.java` (or point it to your own image).
3. Compile and run `Application.Main` from your IDE (Eclipse / IntelliJ) or terminal.

## What I Learned
- Separating **CPU-bound background work** (tile filtering) from **single-threaded UI rendering** (JavaFX Application Thread).
- Using thread-safe queues (`LinkedBlockingDeque`) to pass data safely between worker threads and the UI thread.
- Understanding OS thread limits, context-switching overhead, and why thread pools for CPU-bound work should scale with `Runtime.getRuntime().availableProcessors()`.
- Proper `ExecutorService` lifecycle management (`shutdownNow()` on application `stop()`).
