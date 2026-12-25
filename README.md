# Java Mini Projects

A small collection of beginner-friendly Java projects. This repository currently contains a console-based payroll system that demonstrates object-oriented programming concepts.

## Projects

### Payroll System

The payroll system manages full-time and part-time employees and calculates each employee's salary.

**Features**

- Add employees to the payroll
- Remove an employee by ID
- Display employee details and calculated salaries
- Support for full-time and part-time employees

**Object-oriented concepts demonstrated**

- **Abstraction:** `Employee` is an abstract base class
- **Inheritance:** `FullTimeEmployee` and `PartTimeEmployee` extend `Employee`
- **Polymorphism:** employee salary is calculated through overridden behavior
- **Encapsulation:** employee data is stored in private fields with getter methods
- **Collections:** `ArrayList` stores the employee records

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or newer

Verify the installation:

```bash
java -version
javac -version
```

### Run the project

From the repository root, compile and run `Main.java`:

```bash
javac Main.java
java Main
```

## Example Output

```text
Hello, World!

Initial Employee Details:

Employee Name :Vikas Employee Id :1 salary :50000.0
Employee Name :Rahul Employee Id :2 salary :4000.0
Employee Name :Priya Employee Id :3 salary :3750.0
Employee Name :Priyanka Employee Id :4 salary :3750.0
Removing Employee with Id 1:
Updated Employee Details:

Employee Name :Rahul Employee Id :2 salary :4000.0
Employee Name :Priya Employee Id :3 salary :3750.0
Employee Name :Priyanka Employee Id :4 salary :3750.0
```

## Project Structure

```text
.
├── Main.java
└── README.md
```

## Contributing

Contributions are welcome. Ideas include adding menu-based input, updating employee records, preventing duplicate IDs, or adding new employee types.

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Open a pull request

## License

No license has been specified for this project.