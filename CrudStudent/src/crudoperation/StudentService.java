package crudoperation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentService {

	private final List<StudentDetail> students = new ArrayList<>();
	private int nextId = 1;

	public StudentDetail addStudent(String name, int age, String course) {
		// ✅ This matches the constructor above
		StudentDetail s = new StudentDetail(nextId++, name, age, course);
		students.add(s);
		return s;
	}

	public List<StudentDetail> getAllStudents() {
		return new ArrayList<>(students);
	}

	public StudentDetail getStudentById(int id) {
		Optional<StudentDetail> opt = students.stream().filter(s -> s.getId() == id).findFirst();
		return opt.orElse(null);
	}

	public boolean updateStudent(int id, String name, int age, String course) {
		StudentDetail s = getStudentById(id);
		if (s == null) {
			return false;
		}
		s.setName(name);
		s.setAge(age);
		s.setCourse(course);
		return true;
	}

	public boolean deleteStudent(int id) {
		return students.removeIf(s -> s.getId() == id);
	}
}
