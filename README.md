# Java XML Reader

A Java application that reads and processes XML recipe files, supporting both local and remote sources. Built with Maven and Java 17.

## Features

- Load XML recipe files from local and remote sources
- Process recipe data and extract information
- Generate formatted output files (.out)
- Exception handling and error reporting
- Unit testing with JUnit 5

## Project Structure

```
src/
├── main/
│   ├── java/za/co/dante/
│   │   ├── App.java              # Main entry point
│   │   ├── FileHandler.java      # Handles file I/O operations
│   │   ├── Recipe.java           # Recipe data model
│   │   ├── RecipeProcessor.java  # Processes recipe data
│   │   └── OutputWriter.java     # Writes output files
│   └── resources/
│       ├── recipeFile1.xml       # Sample recipe files
│       └── recipeFile2.xml
└── test/
    └── java/za/co/dante/
        └── AppTest.java          # Unit tests
```

## Requirements

- Java 17+
- Maven 3.6+

## Building

```bash
mvn clean build
```

## Running

```bash
java -cp target/classes za.co.dante.App <local_recipe_file> <remote_recipe_file>
```

The application generates `.out` files for each processed recipe.

## Testing

```bash
mvn test
```

## License

MIT
