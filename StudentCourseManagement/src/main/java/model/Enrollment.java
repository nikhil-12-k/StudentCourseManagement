package model;

public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public int getId() {
		return id;
	}
	public Enrollment(int id, int studentId, int courseId) {
		super();
		this.id = id;
		this.studentId = studentId;
		this.courseId = courseId;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getCourseId() {
		return courseId;
	}
	@Override
	public String toString() {
		return "Enrollment [id=" + id + ", studentId=" + studentId + ", courseId=" + courseId + "]";
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

    // Constructors, Getters, Setters
}
