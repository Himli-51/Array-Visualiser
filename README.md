# Array Visualiser

A desktop array-sorting visualiser built with Java Swing. It automatically
shuffles an array of 128 values, runs a selection of sorting algorithms in
sequence, and verifies the result after each algorithm.

## Visualisation

The array is drawn as a column of 128 bars. Colours indicate the current
operation:

| Colour | Meaning |
| --- | --- |
| White | Unchanged value |
| Orange | Value being read |
| Red | Value being written |
| Green | Value in its completed position |

The status text and step count are updated during the run. The window is
resizable, with a minimum size of 800 x 400 pixels.

## Included algorithms

Array Visualiser cycles through these algorithms:

- Bubble Sort
- Cocktail Shaker Sort
- Comb Sort
- Gnome Sort
- Heap Sort
- Insertion Sort
- Merge Sort
- Odd-Even Sort
- Quick Sort
- Radix Sort (Least Significant Digit)
- Selection Sort
- Shell Sort

Shuffle and verification steps are shown as part of each cycle.

## Requirements

- JDK 25
- Apache Maven

## Running from the command line

Build and run the packaged application from the project root:

```sh
mvn clean package
java -jar target/array-visualiser-0.3.0.jar
```

## Running in Visual Studio Code

Open the project root in Visual Studio Code and use the **Run and Debug**
panel to start the **Array Visualiser** launch configuration. The launch task
runs `mvn clean package` before starting the application.

## Development

The main sources are organised as follows:

```text
src/main/java/org/fiveone/arrayvisualiser/
├── Main.java
├── Visualiser.java
├── EventHandler.java
├── algorithm/
└── model/
```

- `Main.java` creates the Swing window and animation timer.
- `Visualiser.java` paints the array and status text.
- `EventHandler.java` runs the shuffle, sort, and verification cycle.
- `algorithm/` contains individual sorting algorithm implementations.
- `model/AlgorithmFrame.java` stores a frame and its highlighted values.

To recompile and run the project:

```sh
mvn clean package
java -jar target/array-visualiser-1.0-SNAPSHOT.jar
```

## Contributing

Contributions are welcome. Bug fixes, additional algorithms, and improvements
to the visualisation are all suitable for pull requests.

## License

This project is licensed under the MIT License. See [LICENSE.md](LICENSE.md)
for the full license text.
