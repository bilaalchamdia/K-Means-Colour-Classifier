# K-Means Colour Classifier

A Java-based machine learning application that uses the K-means clustering
algorithm to group RGB colours and classify them according to their
nearest cluster centroid.

## Features

- K-means clustering.
- Euclidean distance calculations.
- Configurable number of clusters.
- Interactive JavaFX graphical interface.
- RGB colour visualisation.
- CSV dataset processing using OpenCSV.

## Requirements

- Java JDK 25
- Apache Maven

## Running the Application

Download or clone the repository and open its root directory.

Run the following command:

```bash
mvn clean javafx:run
```

Maven automatically downloads the required dependencies and launches
the application.

## Usage

1. Enter the desired number of clusters.
2. Click Run to execute the K-means algorithm.
3. Navigate through the test colours using the provided buttons.
4. Compare each original colour with its assigned cluster centroid.

## Attribution

Developed by Bilaal Chamdia, building upon educational starter code
provided by Jeffery Raphael at King's College London.