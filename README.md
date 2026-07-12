# 🎮 Number Guessing Game

## 📌 Project Overview

The **Number Guessing Game** is a console-based Java application where the computer generates a random number between **1 and 100**, and the user attempts to guess the correct number.

After every guess, the program provides feedback to help the user:

* **Too High** → The guessed number is greater than the generated number.
* **Too Low** → The guessed number is smaller than the generated number.
* **Correct Guess** → The user successfully finds the number.

The game continues until the user guesses the correct number or reaches the maximum number of attempts.

---

## 🎯 Objective

The main objective of this project is to implement fundamental Java programming concepts and develop an interactive console application.

This project helps in understanding:

* Random number generation
* User input handling
* Conditional statements
* Loops
* Variables and operators
* Basic game logic implementation

---

## ✨ Features

* ✅ Generates a random number between 1 and 100
* ✅ Accepts user guesses through keyboard input
* ✅ Provides hints after every attempt
* ✅ Displays "Too High" or "Too Low" feedback
* ✅ Limits the number of attempts
* ✅ Supports multiple rounds
* ✅ Calculates and displays score
* ✅ Shows final score after completing the game

---

## 🛠️ Technologies Used

* **Programming Language:** Java
* **JDK Version:** Java 8 or above
* **IDE:** VS Code / IntelliJ IDEA / Eclipse
* **Concepts Used:**

  * Random Class
  * Scanner Class
  * Loops
  * Conditional Statements
  * User Input Handling

---

## 📂 Project Structure

```
NumberGame
│
├── NumberGame.java
└── README.md
```

---

## ⚙️ How to Run the Project

### Step 1: Install Java

Make sure Java JDK is installed on your system.

Check Java installation:

```bash
java -version
```

---

### Step 2: Compile the Program

Open the terminal in the project folder and run:

```bash
javac NumberGame.java
```

---

### Step 3: Run the Application

Execute:

```bash
java NumberGame
```

---

## 🖥️ Sample Output

```
==========================================
      WELCOME TO THE NUMBER GAME
==========================================

I have selected a number between 1 and 100.
You have 7 attempts.

Enter your guess: 40
Too Low!

Enter your guess: 75
Too High!

Enter your guess: 62

Congratulations!
You guessed the correct number.

Attempts Used : 3
Round Score : 50

Total Score : 50

Do you want to play again? (Y/N): N

==========================================
        THANK YOU FOR PLAYING
==========================================

Final Score : 50
```

---

## 🧠 Algorithm

1. Start the program.
2. Generate a random number between 1 and 100.
3. Set the maximum number of attempts.
4. Ask the user to enter a guess.
5. Compare the guess with the generated number.
6. Display feedback:

   * Too High
   * Too Low
   * Correct Guess
7. Continue until the user guesses correctly or runs out of attempts.
8. Calculate the score.
9. Display the final score.
10. End the program.

---

## 📚 Learning Outcomes

Through this project, I learned:

* How to generate random numbers using Java.
* How to handle user input using Scanner.
* How to use loops for repeated execution.
* How to implement decision-making using if-else statements.
* How to create an interactive console-based application.
* How to structure and document a Java project professionally.

---

## 🚀 Future Enhancements

Possible improvements:

* Add a graphical user interface (GUI).
* Store player scores permanently.
* Add difficulty levels (Easy, Medium, Hard).
* Add leaderboard functionality.

---

## 👩‍💻 Author

**Sapna Kumari**

---

## 📄 License

This project is created for learning and internship purposes.
