import java.util.ArrayList;

class Department {
	private String _departmentCode;
	private String _name;
	private String _headOfDepartment;
	private java.util.Vector<AcademicStaffMember> _staffList = new ArrayList<>();
	private java.util.Vector<Course> _courses = new ArrayList<>();

	public Department(String aDepartmentCode, String aName, String aHeadOfDepartment) {
		throw new UnsupportedOperationException();
	}

	public void addCourse(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public void addStaffMember(AcademicStaffMember aMember) {
		throw new UnsupportedOperationException();
	}

	public void appointHead(String aNewHeadName) {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}
}