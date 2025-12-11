# 🏧 ATM Machine CLI Application (Java – Core Java, OOP)

A fully functional **ATM Machine Application** built using **Core Java (JDK 8+)**, following **Object-Oriented Programming (OOP)** principles.  
Runs entirely in a **Command Line Interface (CLI)** on **Windows**, developed and tested using **Visual Studio Code + PowerShell Terminal**.

---

## 📌 Features
- 🔐 Login using Card Number & PIN  
- 💰 Check Balance  
- 💵 Withdraw Money  
- 💳 Deposit Money  
- 📄 Mini Statement (last 10 transactions)  
- 🔑 Change PIN  
- 🧠 Fully based on Core Java OOP concepts  
- ⚙ Uses Collections (HashMap, ArrayDeque, ArrayList)

---

## 📁 Project Structure
atm-app/
│
├── Account.java # Manages user account, balance, PIN, transactions
├── ATM.java # Handles ATM operations and menus
└── ATMApp.java # Main program entry point

yaml
Copy code

---

## 🛠 Technologies Used
- Core Java (JDK 8+)
- OOP (Encapsulation, Abstraction, Classes)
- VS Code
- PowerShell Terminal (Windows)
- Collections Framework

---

# 🚀 How to Run the Project (Step-by-Step)

### ✔ 1. Verify Java Installation
java -version
javac -version

shell
Copy code

### ✔ 2. Open Project in VS Code  
File → Open Folder → atm-app

### ✔ 3. Open VS Code Terminal
Terminal → New Terminal

shell
Copy code

### ✔ 4. Compile All Files
javac *.java

shell
Copy code

### ✔ 5. Run the App
java ATMApp

yaml
Copy code

---

# 📌 Sample Output (Demo)
=== Welcome to CLI ATM (Java) ===

Please choose an option:

Insert card (Login)

Exit
Enter choice: 1

Enter card number: 1111222233334444
Enter PIN: 1234
Login successful. Welcome!

--- ATM Menu ---

Check balance

Withdraw

Deposit

Mini-statement

Change PIN

Logout
Enter choice: 1
Current balance: 5000.00

yaml
Copy code

---

# 🧪 Demo Accounts
| Card Number        | PIN  | Balance |
|-------------------|------|---------|
| 1111222233334444  | 1234 | 5000.00 |
| 9999888877776666  | 0000 | 1500.50 |

---

# 🌟 Future Enhancements (Roadmap)
- PIN Retry Limit + Account Lock  
- Money Transfer Between Accounts  
- File Storage / Database (Persistence)  
- Admin Mode (Add/Delete Accounts)  
- Color CLI (ANSI colors)  
- ATM Receipt Generator (Text File)

---

# 🙌 Author
**Amit Kumar Pati**  
Java Developer | Full Stack Developer  
📧 Email: apati9587@gmail.com  
🔗 GitHub: https://github.com/sanuamit

---

# ⭐ Support  
If this project helped you, please **⭐ star the repository on GitHub!**
