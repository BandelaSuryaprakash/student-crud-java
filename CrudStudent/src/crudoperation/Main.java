package crudoperation;

import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		StudentService service = new StudentService();
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\n===== Student CRUD Menu =====");
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
			System.out.println("3. Update Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");

			int choice;
			try {
				choice = Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException ex) {
				System.out.println("Invalid input. Please enter a number between 1 and 5.");
				continue;
			}

			switch (choice) {
			case 1:
				// Add
				System.out.print("Enter name: ");
				String name = scanner.nextLine();

				System.out.print("Enter age: ");
				int age;
				try {
					age = Integer.parseInt(scanner.nextLine());
				} catch (NumberFormatException ex) {
					System.out.println("Invalid age.");
					break;
				}

				System.out.print("Enter course: ");
				String course = scanner.nextLine();

				StudentDetail created = service.addStudent(name, age, course);
				System.out.println("Student added: " + created);
				break;

			case 2:
				// View all
				List<StudentDetail> all = service.getAllStudents();
				if (all.isEmpty()) {
					System.out.println("No students found.");
				} else {
					System.out.println("=== Student List ===");
					for (StudentDetail s : all) {
						System.out.println(s);
					}
				}
				break;

			case 3:
				// Update
				System.out.print("Enter student id to update: ");
				int updateId;
				try {
					updateId = Integer.parseInt(scanner.nextLine());
				} catch (NumberFormatException ex) {
					System.out.println("Invalid id.");
					break;
				}

				StudentDetail existing = service.getStudentById(updateId);
				if (existing == null) {
					System.out.println("Student not found for id: " + updateId);
					break;
				}

				System.out.print("Enter new name (current: " + existing.getName() + "): ");
				String newName = scanner.nextLine();
				if (newName.isBlank()) {
					newName = existing.getName();
				}

				System.out.print("Enter new age (current: " + existing.getAge() + "): ");
				String ageInput = scanner.nextLine();
				int newAge = existing.getAge();
				if (!ageInput.isBlank()) {
					try {
						newAge = Integer.parseInt(ageInput);
					} catch (NumberFormatException ex) {
						System.out.println("Invalid age. Keeping previous value.");
					}
				}

				System.out.print("Enter new course (current: " + existing.getCourse() + "): ");
				String newCourse = scanner.nextLine();
				if (newCourse.isBlank()) {
					newCourse = existing.getCourse();
				}

				boolean updated = service.updateStudent(updateId, newName, newAge, newCourse);
				if (updated) {
					System.out.println("Student updated: " + service.getStudentById(updateId));
				} else {
					System.out.println("Update failed.");
				}
				break;

			case 4:
				// Delete
				System.out.print("Enter student id to delete: ");
				int deleteId;
				try {
					deleteId = Integer.parseInt(scanner.nextLine());
				} catch (NumberFormatException ex) {
					System.out.println("Invalid id.");
					break;
				}

				boolean deleted = service.deleteStudent(deleteId);
				if (deleted) {
					System.out.println("Student deleted successfully.");
				} else {
					System.out.println("Student not found for id: " + deleteId);
				}
				break;

			case 5:
				System.out.println("Exiting application. Goodbye!");
				scanner.close();
				return;

			default:
				System.out.println("Please choose a valid option (1–5).");
			}
		}
	}
}
