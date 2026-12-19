# Student Counter

Assignment 04, Mobile Application Development (CS02310)

## Objective

An Android app that saves students in Firebase Cloud Firestore with IDs in order: Student-01, Student-02, Student-03 and so on. It also shows the saved students.

## Features

- Save a student with name and section
- Message if a field is empty
- IDs continue after the app is closed and opened again
- View all saved students
- Message if there are no students or the data cannot be loaded

## Tools

Android Studio, Java, XML, Firebase Cloud Firestore

## Setup

1. Clone this repository and open it in Android Studio.
2. Create a project in the Firebase Console and turn on Cloud Firestore. Test mode is for development only, not for a real app.
3. Add an Android app in Firebase with the package name `com.example.studentcounter`.
4. Download your own `google-services.json` and put it inside the `app/` folder. This file is in `.gitignore`, so it is not uploaded here.
5. Sync Gradle and run the app.

## How the counter works

The next number is stored in Firestore in `counters/students`. The student and the new counter value are saved in one transaction, so the counter only goes up when the student is saved.

## Screenshots

| Input screen | Students screen |
|---|---|
| ![Input screen](screenshots/input.png) | ![Students screen](screenshots/students.png) |
