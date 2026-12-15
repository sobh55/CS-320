# CS 320 Software Testing, Automation, and Quality Assurance

## Java Contact Management and Automated Testing

A Java-based contact management service developed to demonstrate object-oriented programming, automated unit testing, input validation, and software quality assurance.

## Technologies Used

- Java
- JUnit 5
- Eclipse IDE
- Git and GitHub
- HashMap Data Structure

## Key Features

- Add, retrieve, update, and delete contact records.
- Store contact records using a HashMap.
- Prevent duplicate contact identifiers.
- Maintain immutable contact IDs.
- Validate names, phone numbers, and addresses.
- Handle invalid inputs through exception handling.

## Automated Testing

The repository contains 22 JUnit 5 test cases covering:

- Contact creation and field validation.
- Contact service operations.
- Duplicate contact detection.
- Invalid and null inputs.
- Phone number format validation.
- Missing contact records.

## Technical Skills Demonstrated

- Object-oriented programming
- Automated unit testing
- Data structures
- Requirements-based testing
- Debugging and troubleshooting
- Exception handling
- Software quality assurance

## How to Run Tests

1. Import the Java files into an Eclipse Java project.
2. Place the files inside the contact package.
3. Add JUnit 5 to the project build path.
4. Run ContactTest.java and ContactServiceTest.java as JUnit tests.

## Future Improvements

- Expand boundary-value testing.
- Implement persistent database storage.
- Add integration testing.
- Measure code coverage using JaCoCo.
- Integrate automated testing with GitHub Actions.

## Author

Helal Sobh
Bachelor of Science in Computer Science
Southern New Hampshire University
Expected Graduation: April 2027

---

## Portfolio Reflection

### How can I ensure that my code, program, or software is functional and secure?

I can ensure that my software is functional and secure by following the project requirements, writing unit tests, and checking for errors throughout development. During this course, I worked with Java and JUnit to test the contact, task, and appointment services. These tests helped me verify that my programs worked as expected and handled invalid inputs correctly. For example, when testing the contact service, I made sure that contact IDs were unique and that fields followed the required character limits. I also tested situations where users might enter invalid or null information. This experience taught me that testing should be performed throughout development rather than waiting until the program is complete. Although unit testing alone does not guarantee security, validating inputs and identifying defects early can help reduce potential vulnerabilities.

### How do I interpret user needs and incorporate them into a program?

I interpret user needs by reviewing the requirements carefully and breaking them down into smaller tasks that can be implemented and tested. Throughout this course, I learned how important it is to understand what a program should accomplish before writing code. For example, the contact service required users to be able to add, update, and delete contacts while following specific rules for each field. I used these requirements to determine how the program should function and what test cases I needed to create. By comparing my code and test results against the requirements, I could verify that I was meeting the expected functionality. This approach helps me develop software that meets user expectations while reducing errors and unnecessary changes.

### How do I approach designing software?

When designing software, I start by understanding the requirements and organizing the program into smaller, manageable components. I prefer to build and test individual sections before moving on to the next part of the project. During this course, I used object-oriented programming principles to separate my classes and service functionality. For example, the Contact class was responsible for storing contact information, while the ContactService class managed operations such as adding, updating, and deleting contacts. I then created separate JUnit test classes to verify that each component worked correctly. This approach made the code easier to understand, maintain, and troubleshoot. Moving forward, I plan to continue using these techniques and improve how I design and test software as I prepare for a career in software engineering.
