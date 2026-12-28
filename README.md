# Java Console-Based Quiz Application
<img width="367" height="302" alt="image" src="https://github.com/user-attachments/assets/c9acb0ed-8557-48ba-b675-6c1b4a6e7e5b" />
<img width="356" height="259" alt="image" src="https://github.com/user-attachments/assets/87209989-6222-4f59-b760-ec67055c37bf" />


## 1. Project Overview

The **Quiz Console Application** is a simple Java-based application that allows users to participate in a multiple-choice quiz through the command line.

The application displays five predefined questions, collects answers from the player using the Java `Scanner` class, evaluates the submitted answers against the correct answers, and calculates the final score.

This project was developed to strengthen my understanding of Java fundamentals and Object-Oriented Programming (OOP) concepts, particularly classes, objects, constructors, encapsulation, arrays, loops, methods, and user input handling.

## 2. Project Requirements

### Roles

| Role | Responsibility |
|---|---|
| Trainer | Creates and maintains quiz questions. |
| Player | Participates in the quiz by answering questions. |

### Functional Requirements

- Display quiz questions one at a time.
- Provide four multiple-choice options for each question.
- Capture the player's answers through console input.
- Compare submitted answers against the correct answers.
- Calculate and display the player's final score.

## 3. Project Structure

The application consists of three Java source files:

```text
QUIZ-CONSOLE-APP/
│
├── Main.java
├── QuestionService.java
└── Question.java
```

### 3.1 Main.java

**Purpose:** Entry point of the application.

The `Main` class contains the `main()` method, which initializes the `QuestionService` object and invokes the methods responsible for running the quiz and displaying the final score.

Key operations:
- Instantiate `QuestionService`.
- Call `playQuiz()` to start the quiz.
- Call `printScore()` to calculate and display the score.

### 3.2 QuestionService.java

**Purpose:** Handles the core quiz functionality.

This class is responsible for creating the questions, displaying them, capturing player responses, and calculating the final score.

Key responsibilities:

- Create an array of five `Question` objects.
- Initialize the questions using the `QuestionService` constructor.
- Display questions and their multiple-choice options using an enhanced `for` loop.
- Capture user input using the `Scanner` class.
- Store player selections in a String array.
- Compare player answers against the correct answers.
- Calculate and display the final score.

### 3.3 Question.java

**Purpose:** Defines the structure and properties of a quiz question.

The `Question` class acts as a model for individual quiz questions.

It contains the following private attributes:

| Attribute | Data Type | Description |
|---|---|---|
| id | int | Unique question number. |
| question | String | The actual question. |
| opt1 | String | First answer option. |
| opt2 | String | Second answer option. |
| opt3 | String | Third answer option. |
| opt4 | String | Fourth answer option. |
| answer | String | Correct answer. |

**Key concepts implemented:**

- Encapsulation through private fields.
- Getters and setters to access and modify attributes.
- Constructor to initialize question objects.
- Overriding the `toString()` method to provide a readable representation of a question.

## 4. Implementation Walkthrough

### A. Creating and Displaying Hardcoded Questions

The first implementation involved creating predefined questions and displaying them through the console.

Steps followed:

1. Created the `Question` class to define the question properties.
2. Used a constructor to initialize each question with its ID, question text, four options, and correct answer.
3. Created a `QuestionService` constructor to populate an array of five question objects.
4. Used an enhanced `for` loop to iterate through the question array.
5. Retrieved question details using getters.

### B. Playing the Quiz

The next implementation introduced user interaction.

The `playQuiz()` method performs the following operations:

1. Iterates through the array of questions.
2. Displays the question number and question text.
3. Displays all four answer options.
4. Uses the `Scanner` class to capture the player's response.
5. Stores each response in the `selection` String array.
6. Displays the collected answers after the player completes the quiz.

### C. Calculating and Displaying the Score

The `printScore()` method evaluates the player's performance.

Steps followed:

1. Initializes the score to zero.
2. Iterates through the questions array using a standard `for` loop.
3. Retrieves the correct answer using `getAnswer()`.
4. Retrieves the player's submitted answer from the `selection` array.
5. Compares both answers using the `equals()` method.
6. Increments the score whenever the submitted answer matches the correct answer.
7. Displays the final score out of the total number of questions.

## 5. Java Concepts Learned

| Java Concept | Application in This Project |
|---|---|
| Classes and Objects | Created `Question`, `QuestionService`, and `Main` classes. |
| Constructors | Initialized question objects and populated the question array. |
| Encapsulation | Used private attributes in the `Question` class. |
| Getters and Setters | Accessed and modified question attributes. |
| Arrays | Stored question objects and player selections. |
| Enhanced For Loop | Iterated through the questions array. |
| Standard For Loop | Evaluated answers and calculated the score. |
| Methods | Separated quiz execution and score calculation. |
| Scanner | Captured user input from the console. |
| Conditional Statements | Compared answers and determined whether they were correct. |
| Method Overriding | Overrode `toString()` to format question information. |

## 6. Running the Application

### Prerequisites

- Java Development Kit (JDK) installed.
- Java compiler (`javac`) configured.
- Command Prompt or PowerShell.

### Step 1: Clone the Repository

```bash
git clone <your-repository-url>
```

### Step 2: Navigate to the Project Directory

```bash
cd QUIZ-CONSOLE-APP
```

### Step 3: Compile the Java Files

```bash
javac *.java
```

### Step 4: Run the Application

```bash
java Main
```

## 7. Sample Execution Output

The following is an example of the application running in Windows PowerShell:

```text
PS C:\Users\Administrator\Desktop\QUIZ-CONSOLE-APP> javac *.java

PS C:\Users\Administrator\Desktop\QUIZ-CONSOLE-APP> java Main

Question no. : 1
Which planet is the largest in our solar system?
Earth
Jupiter
Mars
Venus
Jupiter

Question no. : 2
What is the chemical symbol for gold?
Ag
Au
Go
Gd
Gd

Question no. : 3
Which is the largest ocean on Earth?
Atlantic
Indian
Arctic
Pacific
Pacific

Question no. : 4
How many legs does a spider have?
Six
Eight
Ten
Twelve
Eight

Question no. : 5
What is the capital of Japan?
Seoul
Beijing
Tokyo
Bangkok
Tokyo

Jupiter
Gd
Pacific
Eight
Tokyo

Your score is: 4/5
```

**Execution Result:** The application successfully compiled and executed. The player answered four out of five questions correctly, achieving a score of **4/5 (80%)**.

## 8. Current Limitations and Future Improvements

The current implementation provides basic quiz functionality. The following improvements can be considered in future versions:

- Display questions one at a time with clearer answer formatting.
- Introduce A, B, C, and D answer selection instead of entering the complete answer text.
- Validate user input to prevent invalid selections.
- Accept answers regardless of uppercase or lowercase formatting.
- Introduce a trainer functionality to add, edit, and delete questions.
- Store questions in a database instead of hardcoding them.
- Introduce player registration and individual score tracking.
- Add a graphical user interface (GUI) or web-based interface.

## 9. Key Takeaway

This project provided practical experience in applying Java Object-Oriented Programming principles to develop a functional console-based application.

It strengthened my understanding of how classes, objects, constructors, encapsulation, arrays, loops, and methods work together to build a simple application with user interaction and business logic.

---

**Technology:** Java

**Project Type:** Console-Based Application

**Focus:** Java Fundamentals and Object-Oriented Programming
