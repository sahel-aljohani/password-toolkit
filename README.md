**English** | [العربية](README.ar.md)

# Password Toolkit

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Console](https://img.shields.io/badge/App-Console-lightgrey?style=flat)

A console program that generates random passwords and rates how strong a password is.

## Features
| Option | What it does |
|---|---|
| 1 | Generates three random passwords of the length you choose |
| 2 | Checks the strength of a password you type |
| 3 | Generates three passwords and shows the strength of each |
| 0 | Exits the program |

## How the strength score works
One point for each rule the password meets:
- contains an uppercase letter
- contains a lowercase letter
- contains a digit
- contains a symbol
- is at least 8 characters long

| Score | Rating |
|---|---|
| 5 | Very good |
| 4 | Good |
| 3 | Medium |
| 1–2 | Weak |

## Skills shown
- Menu-driven program with `do-while` and `switch`
- Methods and **method overloading** (`printPasswords` has two versions)
- `StringBuilder`, `String` and `Character` methods
- Random numbers with `Math.random()`
- Input validation

## Project structure
```
password-toolkit/
├── src/
│   └── PasswordServices.java   # menu + all password methods
└── docs/
    ├── WALKTHROUGH.md          # step-by-step code explanation
    └── WALKTHROUGH.ar.md
```

## Team and my role
This was a **team project** for a university course.

- **My role:** I wrote the `checkStrength` method, which analyses a password character by character and calculates its strength score.

## How to run
```bash
javac src/PasswordServices.java
java -cp src PasswordServices
```

## Example
```
To generate passwords, please enter 1.
...
1
Enter the password length
12
Here are a few options:
eNnv>&IqhG<%
KXjx*oAZMBPT
eMO<PmkDLFI1
```

## Code explanation
Read the full step-by-step explanation in **[docs/WALKTHROUGH.md](docs/WALKTHROUGH.md)**.

## Ideas for improvement
- Show a message for a score of 0 (for example an empty password)
- Let the user choose how many passwords to generate
- Use `SecureRandom` instead of `Math.random()` for stronger randomness
- Add `+` to the symbols that `checkStrength` recognises (the generator already uses it)

---
*Team project — Information Systems, Taibah University.*
