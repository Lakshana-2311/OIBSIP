# ATM Interface

## Objective
A console-based Java simulation of an ATM machine that allows users to authenticate with a User ID and PIN, then perform standard banking transactions such as withdrawals, deposits, and transfers.

## Tech Stack
- Java (Console Application, Object-Oriented Design)

## Features
- User authentication with User ID and PIN (access denied after 3 incorrect attempts)
- Main menu with 5 options: Transaction History, Withdraw, Deposit, Transfer, Quit
- Balance check before withdrawal or transfer (displays "Insufficient Funds" if balance is too low)
- All transactions stored and displayed in Transaction History with timestamps
- 5 distinct Java classes: ATM, Account, Transaction, Bank, Main

## Demo Accounts
- User ID: user1, PIN: 1234 (starting balance: 5000)
- User ID: user2, PIN: 5678 (starting balance: 3000)

## How to Run
1. Compile all files: `javac *.java`
2. Run: `java Main`

## Screenshots
![ATM Output](screenshot.png)

## Author
Lakshana V — Java Development Intern @ Oasis Infobyte