class Course {
	private String _courseCode;
	private String _title;
	private int _credits;
	private Lecturer _lecturer;

	private Department _department;

	public Course(String aCourseCode, String aTitle, int aCredits) {
		throw new UnsupportedOperationException();
	}

	public void updateCredits(int aNewCredits) {
		throw new UnsupportedOperationException();
	}

	public String getSyllabusStatus() {
		throw new UnsupportedOperationException();
	}

	public String getTitle() {
		return this._title;
	}

	public void setLecturer(Lecturer aLecturer) {
		this._lecturer = aLecturer;
	}

	public void setDepartment(Department aDepartment) {
		this._department = aDepartment;
	}
}