# Student Management System (Swing)

## Features
- Unique Student ID auto-generation using `static` (`STU1001`, `STU1002`, ...)
- Add student details (Name, Age, Course)
- View all students in a table
- Search student by ID
- Delete student by ID

## Project Structure
- `src/sms/model/Student.java`
- `src/sms/service/StudentManager.java`
- `src/sms/ui/StudentManagementUI.java`

## Compile
```bash
javac -d out src/sms/model/Student.java src/sms/service/StudentManager.java src/sms/ui/StudentManagementUI.java
```

## Run
```bash
java -cp out sms.ui.StudentManagementUI
```
