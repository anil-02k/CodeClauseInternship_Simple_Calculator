## Basic Java Console Calculator

A simple console-based calculator in Java supporting addition, subtraction, multiplication, and division.

### Requirements
- Java JDK 8+ installed and available on PATH
- Windows PowerShell (preinstalled on Windows 10+)

### How to run

1) Compile the program:

```powershell
javac -d bin src\Calculator.java
```

2) Run in interactive mode (prompts for input):

```powershell
java -cp bin Calculator
```

3) Run with CLI arguments (non-interactive):

```powershell
java -cp bin Calculator 5 + 3    # 8.0
java -cp bin Calculator 10 - 4   # 6.0
java -cp bin Calculator 8 / 2    # 4.0
java -cp bin Calculator 7 x 6    # 42.0  (use x/X/× for multiply)
```

Alternative: use the helper script (compiles then runs interactive mode):

```powershell
scripts\run.ps1
```

### Build and Run

#### Interactive mode
Run and follow the prompts:

```bash
javac -d bin src/Calculator.java
java -cp bin Calculator
```

#### CLI arguments mode
Provide two numbers and an operator:

```bash
java -cp bin Calculator 5 + 3    # 8
java -cp bin Calculator 10 - 4   # 6
java -cp bin Calculator 7 x 6    # 42   (use x/X/× in PowerShell)
java -cp bin Calculator 8 / 2    # 4
```

#### Windows helper script
Run the helper PowerShell script to compile and run interactive mode:

```powershell
scripts\run.ps1
```

This script will compile `src/Calculator.java` to `bin` and then run `Calculator`.

### Notes
- Division by zero is handled with an error message.
- Operators supported: `+ - * / x X ×` (all map to multiply).
- PowerShell treats `*` as a wildcard; prefer `x`/`X`/`×` for multiplication when using CLI args.

