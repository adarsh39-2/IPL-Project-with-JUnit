# IPL Project with JUnit

This is a Java project where I worked with IPL match and delivery data. I used CSV files to find different statistics about IPL teams and players. I also used JUnit to test my methods.

## What I Did in This Project

- Counted matches played in each season.
- Found matches won by each team.
- Calculated extra runs given by teams in 2016.
- Found the most economical bowlers in 2015.
- Found the top run scorer in 2016.
- Worked on different IPL statistics related to teams and players.

## Technologies Used

- Java 21
- Maven
- JUnit 5
- CSV Files

## Project Structure

```text
src/
├── main/
│   ├── java/
│   └── resources/
│       ├── matches.csv
│       └── deliveries.csv
└── test/
    └── java/
        ├── MatchCountTest.java
        ├── WinAcrossAllSeasonTest.java
        ├── ExtraRunsConceded2016Test.java
        ├── EconomicalBowler2015Test.java
        └── TopScorer2016Test.java

```

## How to Run

Clone the repository:

```bash
git clone https://github.com/adarsh39-2/IPL-Project-with-JUnit.git
```

Go to the project folder:

```bash
cd IPL-Project-with-JUnit
```

Run all tests:

```bash
mvn test
```

To run a particular test class:

```bash
mvn -Dtest=MatchCountTest test
```

## What I Learned

- Reading CSV files in Java.
- Using ArrayList and HashMap.
- Working with classes and objects.
- Processing and filtering data.
- Writing unit tests using JUnit.
- Using Maven to manage dependencies and run tests.
