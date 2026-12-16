class Lecturer extends AcademicStaffMember {
	private String _academicTitle;
	private int _teachingLoadHours;
	private boolean _isActive;
	private java.util.Vector<Course> _courses = new ArrayList<>();

	public Lecturer(String aStaffId, String aFullName, String aAcademicDegree, String aAcademicTitle, int aTeachingLoadHours, boolean aIsActive) {
		throw new UnsupportedOperationException();
	}

	public void assignCourse(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public void recalculateLoad(int aAdditionalHours) {
		throw new UnsupportedOperationException();
	}
}