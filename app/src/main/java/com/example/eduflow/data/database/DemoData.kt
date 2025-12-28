package com.example.eduflow.data.database

import com.example.eduflow.data.entities.*

object DemoData {

    val students = listOf(
        Student(1, "STD-001", "Arta", "Krasniqi", "049123456", "arta@email.com", "Prishtine"),
        Student(2, "STD-002", "Bleon", "Berisha", "044234567", "bleon@email.com", "Prizren"),
        Student(3, "STD-003", "Drita", "Gashi", "045345678", "drita@email.com", "Peje"),
        Student(4, "STD-004", "Erion", "Hoxha", "046456789", "erion@email.com", "Gjilan"),
        Student(5, "STD-005", "Fiona", "Mustafa", "047567890", "fiona@email.com", "Ferizaj")
    )

    val professors = listOf(
        Professor(1, "PRF-001", "Arben", "Krasniqi", "arben@email.com", "049111222", "Prishtine", "MSc Informatike", "Ekspert ne web development"),
        Professor(2, "PRF-002", "Bukurije", "Dervishi", "bukurije@email.com", "044222333", "Prizren", "PhD Matematike", "Profesoreshe e algoritmeve"),
        Professor(3, "PRF-003", "Driton", "Mema", "driton@email.com", "045333444", "Peje", "MSc Data Science", "Specialist i machine learning")
    )

    val courses = listOf(
        Course(1, "CRS-001", "Programim Web", "Fillestar", 150.0, "HTML, CSS, JavaScript"),
        Course(2, "CRS-002", "Algoritme", "Mesatar", 200.0, "Struktura te dhenash dhe algoritme"),
        Course(3, "CRS-003", "Data Science", "Avancuar", 250.0, "Python, Pandas, Machine Learning")
    )

    val classes = listOf(
        ClassEntity(1, "CLS-001", 1, "Web-A1", "Fillestar", "2025-01-15", "2025-06-15", "[{\"day\":\"mon\",\"start\":\"10:00\",\"end\":\"12:00\"},{\"day\":\"wed\",\"start\":\"10:00\",\"end\":\"12:00\"}]", 150.0),
        ClassEntity(2, "CLS-002", 2, "Algo-B1", "Mesatar", "2025-02-01", "2025-07-01", "[{\"day\":\"tue\",\"start\":\"14:00\",\"end\":\"16:00\"},{\"day\":\"thu\",\"start\":\"14:00\",\"end\":\"16:00\"}]", 200.0),
        ClassEntity(3, "CLS-003", 3, "DS-C1", "Avancuar", "2025-03-01", "2025-08-01", "[{\"day\":\"fri\",\"start\":\"09:00\",\"end\":\"12:00\"}]", 250.0)
    )

    val classStudents = listOf(
        ClassStudent(1, 1, "2025-01-15", "active", 150.0),
        ClassStudent(1, 2, "2025-01-15", "active", 150.0),
        ClassStudent(2, 1, "2025-02-01", "active", 200.0),
        ClassStudent(2, 3, "2025-02-01", "active", 200.0),
        ClassStudent(3, 4, "2025-03-01", "active", 250.0),
        ClassStudent(3, 5, "2025-03-01", "active", 250.0),
        ClassStudent(3, 1, "2025-03-01", "active", 250.0) ,
        ClassStudent(1, 5, "2025-03-01", "active", 250.0)
    )

    val classProfessors = listOf(
        ClassProfessor(1, 1, 500.0),
        ClassProfessor(2, 2, 600.0),
        ClassProfessor(3, 3, 700.0),
        ClassProfessor(2, 1, 500.0),
        ClassProfessor(3, 1, 500.0)
    )

    val invoices = listOf(
        StudentInvoice(1, "INV-001", 1, 1, "2025-01", 150.0, 150.0, "paid"),
        StudentInvoice(2, "INV-002", 1, 1, "2025-02", 150.0, 75.0, "partial"),
        StudentInvoice(3, "INV-003", 1, 2, "2025-01", 150.0, 0.0, "due"),
        StudentInvoice(4, "INV-004", 2, 1, "2025-02", 200.0, 200.0, "paid"),
        StudentInvoice(5, "INV-005", 2, 3, "2025-02", 200.0, 100.0, "partial"),
        StudentInvoice(6, "INV-006", 3, 4, "2025-03", 250.0, 250.0, "paid"),
        StudentInvoice(7, "INV-007", 3, 5, "2025-03", 250.0, 0.0, "due")
    )

    val users = listOf(
        User(1, "arta@email.com", "123456", "student", 1),
        User(2, "bleon@email.com", "123456", "student", 2),
        User(3, "drita@email.com", "123456", "student", 3),
        User(4, "erion@email.com", "123456", "student", 4),
        User(5, "fiona@email.com", "123456", "student", 5),
        User(6, "arben@email.com", "123456", "professor", 1),
        User(7, "bukurije@email.com", "123456", "professor", 2),
        User(8, "driton@email.com", "123456", "professor", 3)
    )

    val notifications = listOf(
        Notification(1, "Provimi i Web", "Provimi do mbahet me 20 Janar.", 1, 1, "2025-01-10", false),
        Notification(2, "Ligjerata e anuluar", "Ligjerata e dates 15 Janar eshte anuluar.", 1, 1, "2025-01-14", false),
        Notification(3, "Rezultatet gati", "Rezultatet e testit te pare jane publikuar.", 2, 2, "2025-02-15", false),
        Notification(4, "Materiali i ri", "Materiali i ri per Data Science eshte ngarkuar.", 3, 3, "2025-03-05", false)
    )

    val exams = listOf(
        Exam(1, 1, "Testi i Pare", "2025-02-15", "10:00", "Salla A1"),
        Exam(2, 1, "Provimi Final", "2025-06-10", "09:00", "Salla A2"),
        Exam(3, 2, "Testi i Pare", "2025-03-01", "14:00", "Salla B1"),
        Exam(4, 2, "Provimi Final", "2025-06-25", "10:00", "Salla B2"),
        Exam(5, 3, "Projekti Final", "2025-07-20", "09:00", "Salla C1")
    )

    val grades = listOf(
        Grade(1, 1, 1, 1, 8.0, 85, "provim", "Pune shume e mire!", "2025-02-16"),
        Grade(2, 2, 1, 1, 7.0, 72, "provim", "Mire, por mund te permiresohesh.", "2025-02-16"),
        Grade(3, 1, 2, 3, 9.0, 92, "provim", "Shkelqyeshem!", "2025-03-02"),
        Grade(4, 3, 2, 3, 4.0, 45, "provim", "Duhet te punosh me shume.", "2025-03-02"),
        Grade(5, 4, 3, null, 10.0, 98, "vleresim", "Projekt i shkelqyer!", "2025-03-10"),
        Grade(6, 5, 3, null, 8.0, 78, "vleresim", "Pune e mire.", "2025-03-10")
    )
}