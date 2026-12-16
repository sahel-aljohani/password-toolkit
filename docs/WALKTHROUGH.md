**English** | [العربية](WALKTHROUGH.ar.md)

# Code Walkthrough — Password Toolkit

This document explains `src/PasswordServices.java` method by method.

| Method | Job |
|---|---|
| `main` | Shows the menu and runs the chosen option |
| `generatePasswords` | Creates 3 random passwords |
| `printPasswords(String[])` | Prints the passwords |
| `printPasswords(String[], int[])` | Prints each password with its strength |
| `checkStrength` | Calculates a score from 0 to 5 *(my part of the team project)* |
| `printStrength` | Turns the score into a message |

---

## 1. `main` — the menu
```java
do {
    System.out.println("To generate passwords, please enter 1.");
    ...
    menu = input.nextInt();
    switch (menu){
        case 0: ...
        case 1: ...
        case 2: ...
        case 3: ...
        default:
            System.out.println("Error: Invalid entry");
    }
} while (menu != 0);
```
- A **`do-while`** loop runs at least once, so the menu always appears, and repeats until the user enters `0`.
- **`switch`** jumps to the `case` that matches the number. `default` handles any other number.

### Option 1 — generate passwords
```java
lenght = input.nextDouble();
if(lenght<=0 || lenght%1 !=0){
    System.out.println("Length must be a positive whole number.");
}
else{
    pass = generatePasswords(lenght);
    printPasswords(pass);
}
```
The length is read as a `double` so the program can check two things:
- `lenght <= 0` → not positive
- `lenght % 1 != 0` → has a decimal part (for example `7.5 % 1` is `0.5`)

If either is true the length is rejected; otherwise the passwords are generated and printed.

### Option 2 — check a password
```java
input.nextLine();
String userPass = input.nextLine();
userPassStrenght = checkStrength(userPass);
printStrength(userPassStrenght);
```
The first `nextLine()` is important: after `nextInt()` the Enter key is still waiting in the input, so this line clears it. Without it, the program would read an empty password. Using `nextLine()` also allows passwords that contain spaces.

### Option 3 — generate and check
```java
pass = generatePasswords(lenght);
passStrenght = new int[pass.length];
for (int i = 0; i < pass.length; i++) {
    passStrenght[i] = checkStrength(pass[i]);
}
printPasswords(pass, passStrenght);
```
Two **parallel arrays**: `pass[i]` is a password and `passStrenght[i]` is its score. Then the second version of `printPasswords` prints them together.

---

## 2. `generatePasswords`
```java
public static String[] generatePasswords(double len){
    String possibleCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"+"abcdefghijklmnopqrstuvwxyz"+"0123456789"+"!@#$%^&*()-_+=<>?/";
    String[] passwords = new String[3];

    for (int i = 0; i < 3; i++) {
        StringBuilder password = new StringBuilder();
        for (int j = 0; j < len; j++) {
            int index = (int) (Math.random() * possibleCharacters.length());
            password.append(possibleCharacters.charAt(index));
        }
        passwords[i] = password.toString();
    }
    return passwords;
}
```
Step by step:
1. `possibleCharacters` holds every allowed character (80 in total).
2. The **outer loop** runs 3 times — one loop per password.
3. The **inner loop** adds one character per step until the length is reached.
4. `Math.random()` gives a number from 0.0 up to (not including) 1.0. Multiplying by the length and casting to `int` gives a random index from 0 to 79.
5. `charAt(index)` picks that character, and `append` adds it to the password.
6. **`StringBuilder`** is used because adding to a normal `String` in a loop creates a new string every time; `StringBuilder` changes the same object, which is faster.

---

## 3. `printPasswords` — method overloading
```java
public static void printPasswords(String[] passwords){
    System.out.println("Here are a few options:");
    for (String password : passwords) {
        System.out.println(password);
    }
}

public static void printPasswords(String[] passwords, int[] scores){
    for (int i = 0; i < passwords.length; i++) {
        System.out.println(passwords[i] + " ");
        printStrength(scores[i]);
    }
}
```
Two methods with the **same name but different parameters** — this is **overloading**. Java picks the right one based on the arguments:
- `printPasswords(pass)` → first version (option 1)
- `printPasswords(pass, passStrenght)` → second version (option 3)

The first uses an **enhanced for loop** (`for (String password : passwords)`), which visits every element without an index.

---

## 4. `checkStrength` — my part
```java
public static int checkStrength(String password) {
    int score = 0;
    boolean hasUppercase = false, hasLowercase = false, hasNumber = false, hasSymbol = false;

    for (char ch : password.toCharArray()){
        if (Character.isUpperCase(ch))
            hasUppercase = true;
        else if (Character.isLowerCase(ch))
            hasLowercase = true;
        else if (Character.isDigit(ch))
            hasNumber = true;
        else if ("!@#$%^&*()-_=<>?/".indexOf(ch) != -1)
            hasSymbol = true;
    }

    if (hasUppercase) score++;
    if (hasLowercase) score++;
    if (hasNumber) score++;
    if (hasSymbol) score++;
    if (password.length() >= 8) score++;

    return score;
}
```
**Part 1 — scan every character.**
- `toCharArray()` turns the password into an array of characters so the loop can check them one by one.
- Four `boolean` **flags** start as `false`. When a character of a type is found, its flag becomes `true`.
- `Character.isUpperCase`, `isLowerCase` and `isDigit` are built-in Java checks.
- For symbols, `indexOf(ch)` searches for the character inside the symbol list; it returns `-1` if it is not there.

**Part 2 — count the score.** Each flag that is `true` adds one point, and a length of 8 or more adds one more. Maximum score: 5.

**Why flags instead of counting directly?** A password like `AAAA` has four uppercase letters, but it should get only **one** point for uppercase. The flag only records *whether* the type exists, not how many times.

**Example:** `Hello123!`
| Rule | Result |
|---|---|
| Uppercase (`H`) | ✔ +1 |
| Lowercase (`ello`) | ✔ +1 |
| Digit (`123`) | ✔ +1 |
| Symbol (`!`) | ✔ +1 |
| Length ≥ 8 (9 characters) | ✔ +1 |
| **Total** | **5 — very good** |

---

## 5. `printStrength`
```java
public static void printStrength(int score){
    if (score == 1 || score ==2)
        System.out.println("This is a weak password, you should find a new one!");
    else if (score == 3)
        System.out.println("This is a medium password, try making it better");
    else if (score == 4)
        System.out.println("This is a good password, but you can still do better.");
    else if(score ==5)
        System.out.println("This is a very good password!");
}
```
An `if / else if` chain converts the number into a message. A score of 0 (for example an empty password) prints nothing — one of the ideas for improvement in the README.

---

## 6. Program flow
```
Start ──► show menu ──► read choice
              ▲              │
              │    ┌─────────┼──────────┬─────────────┐
              │    1         2          3             0
              │    │         │          │             │
              │ validate   read      validate       End
              │ length    password   length
              │    │         │          │
              │ generate  checkStrength generate + checkStrength each
              │    │         │          │
              └── print ◄── print ◄── print
```
