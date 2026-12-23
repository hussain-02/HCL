# Day 32 - Interview Questions and Answers

## JUnit 5

### 1. What is JUnit?
JUnit is a Java testing framework used to write and execute automated tests.

### 2. What is @Test?
It identifies a method as a test method.

### 3. What is @BeforeEach?
It executes before every test method.

### 4. What is @BeforeAll?
It executes once before all test methods.

### 5. What is @AfterEach?
It executes after every test method.

### 6. What is @AfterAll?
It executes once after all test methods.

### 7. What is assertEquals()?
It verifies that expected and actual values are equal.

### 8. What is assertThrows()?
It verifies that executing code throws the expected exception.

### 9. What is parameterized testing?
It executes the same test with multiple input values.

## Mockito

### 10. What is Mockito?
Mockito is a framework used to create and configure mock dependencies.

### 11. What is @Mock?
It creates a mock object.

### 12. What is @InjectMocks?
It creates the class under test and injects its mock dependencies.

### 13. What is stubbing?
Stubbing defines the behavior or return value of a mock method.

### 14. What is verify()?
It checks whether a method on a mock was invoked.

### 15. What is ArgumentCaptor?
It captures arguments passed to a mock method for further assertions.

### 16. What is the difference between JUnit and Mockito?
JUnit runs tests and checks results. Mockito simulates dependencies and verifies interactions.

### 17. Why mock repositories?
To test service logic without connecting to an actual database.

### 18. What is unit testing?
Testing an individual unit of application logic in isolation.

### 19. What is integration testing?
Testing whether multiple application components work together.

### 20. What is the Arrange-Act-Assert pattern?
Arrange prepares inputs, Act executes the operation, and Assert verifies the result.
