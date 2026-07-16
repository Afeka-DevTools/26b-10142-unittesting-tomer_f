# LEARNING LOG - Learning how to write unit tests in Java (JUnit 5)

> **Purpose of this file.** This log documents the **learning phase** of the
> assignment - the conversation in which I learned *how* to write unit tests in
> Java before applying it to `App.java`.
>
> **How to use this file:** paste your learning-phase conversation transcript
> into the "Conversation transcript" section below. The headings above it give
> the file a clear structure and summarize the key concepts covered, so it can
> be read on its own.

---

## 1. Learning goals

- [ ] Understand what a unit test is and why we write them.
- [ ] Learn the JUnit 5 (Jupiter) framework: annotations, assertions, lifecycle.
- [ ] Understand the **Arrange-Act-Assert** structure.
- [ ] Learn how to test exceptions and edge cases.
- [ ] Understand **branch coverage** vs **path coverage** and how to measure them.

---

## 2. Key concepts learned

### 2.1 What is a unit test?
A unit test verifies a **single unit of behavior** (usually one method) in
isolation, with a known input and an asserted expected output. Good unit tests
are fast, deterministic, and independent of each other.

### 2.2 JUnit 5 essentials
| Element | Purpose |
|---------|---------|
| `@Test` | Marks a method as a test. |
| `@DisplayName` | Human-readable test name in reports. |
| `@Nested` | Groups related tests into inner classes. |
| `@BeforeEach` / `@AfterEach` | Setup / teardown run around each test. |
| `@BeforeAll` / `@AfterAll` | Setup / teardown run once per class. |

### 2.3 Common assertions
`assertEquals`, `assertNotEquals`, `assertTrue`, `assertFalse`, `assertNull`,
`assertNotNull`, `assertThrows`, `assertArrayEquals`. Choose the assertion that
best expresses the intent of the check.

### 2.4 Arrange-Act-Assert (AAA)
1. **Arrange** - set up inputs and preconditions.
2. **Act** - call the method under test.
3. **Assert** - verify the result / exception.

### 2.5 Testing exceptions
```java
assertThrows(IllegalArgumentException.class, () -> App.factorial(-1));
```

### 2.6 Edge cases & boundaries to always consider
Empty / null inputs, zero, negative numbers, min/max values, overflow,
single-element collections, and values exactly on a boundary (e.g. a limit that
is inclusive vs exclusive).

### 2.7 Coverage
- **Branch coverage** - every `if`/`else`, loop condition, and boolean decision
  is exercised in both its true and false directions.
- **Path coverage** - every independent route through the method is exercised
  (stronger than branch coverage).
- Measured in this project with **JaCoCo** (`./gradlew jacocoTestReport`).

---

## 3. Conversation transcript (learning phase)

> Raw learning-phase conversation:

```
------------------------------------------------------------------------
USER:
------------------------------------------------------------------------
Explain to me about writing unit testing in Java


------------------------------------------------------------------------
GEMINI:
------------------------------------------------------------------------
Writing unit tests in Java can initially feel like an extra chore, but it is
one of the most effective ways to guarantee your code works exactly as
intended, prevent future bugs, and confidently refactor your work.

Here is a straightforward guide to understanding and writing unit tests in
Java.

WHAT IS A UNIT TEST?
A unit test is a piece of code written to verify that a small, isolated "unit"
of your application - usually a single method or class - behaves correctly. To
be a true unit test, it should run completely in memory and NOT rely on
external systems like databases, file systems, or network calls.

THE INDUSTRY STANDARD: THE "AAA" PATTERN
When writing a test, it is highly recommended to structure it using the
Arrange, Act, Assert pattern. This makes your tests readable and predictable:
  1. Arrange: Set up the initial state and prepare the inputs (e.g.,
     instantiate the class, define variables).
  2. Act: Execute the specific method you are testing.
  3. Assert: Verify that the output or the resulting state matches your
     expectations.

THE JAVA TESTING ECOSYSTEM
To write unit tests in Java, you typically rely on two primary libraries:
  - JUnit (specifically JUnit 5 / Jupiter): This is the foundation. It provides
    the annotations (like @Test) to define tests and the assertion methods
    (like assertEquals) to check results.
  - Mockito: Often used alongside JUnit. If your class depends on another
    complex class (like a database repository), Mockito allows you to create a
    "mock" (a fake version) of that dependency so you can test your code in
    absolute isolation.

A BASIC EXAMPLE USING JUnit 5

Given a simple Calculator class:

    public class Calculator {
        public int add(int a, int b) {
            return a + b;
        }

        public double divide(double a, double b) {
            if (b == 0) {
                throw new IllegalArgumentException("Cannot divide by zero");
            }
            return a / b;
        }
    }

Here is how you would write unit tests for it using JUnit 5:

    import org.junit.jupiter.api.Test;
    import static org.junit.jupiter.api.Assertions.*;

    public class CalculatorTest {

        @Test
        public void testAdd() {
            // Arrange
            Calculator calculator = new Calculator();

            // Act
            int result = calculator.add(2, 3);

            // Assert
            assertEquals(5, result, "2 + 3 should equal 5");
        }

        @Test
        public void testDivide_ByZero_ThrowsException() {
            // Arrange
            Calculator calculator = new Calculator();

            // Act & Assert combined (expecting an exception)
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                calculator.divide(10, 0);
            });

            assertEquals("Cannot divide by zero", exception.getMessage());
        }
    }

BEST PRACTICES FOR WRITING GREAT TESTS
  - Test Edge Cases: Don't just test the "happy path" where everything goes
    right. Test what happens with null inputs, negative numbers, empty strings,
    or extreme values.
  - Keep them Fast: Unit tests should execute in milliseconds. If they take too
    long, developers will stop running them.
  - Make them Independent: Test A should not rely on the result of Test B. They
    should be able to run in any order.
  - Use Descriptive Names: A test name should explain exactly what is being
    tested and what the expected outcome is (e.g.,
    calculateDiscount_whenUserIsPremium_returnsTwentyPercent).

Are you currently setting up tests for a new Java project, or are you looking
to add tests to an existing codebase?


------------------------------------------------------------------------
USER:
------------------------------------------------------------------------
compile our chat history in a .md file with my messages and yours separated
properly to show who is talking
```

---

## 4. Takeaways I applied to the assignment

- Structured every test with Arrange-Act-Assert and a descriptive name.
- Wrote dedicated tests for each branch (true/false) of every decision.
- Added boundary tests (0, 1, empty, max-int, inclusive limits).
- Used `assertThrows` for all documented and observed exceptions.
- Verified coverage objectively with JaCoCo instead of assuming it.
