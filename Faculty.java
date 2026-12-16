import java.util.ArrayList;

class Faculty {
	private String _facultyCode;
	private String _title;
	private String _deanName;
	private java.util.Vector<Department> _departments = new ArrayList<>();

	public Faculty(String aFacultyCode, String aTitle, String aDeanName) {
		throw new UnsupportedOperationException();
	}

	public void registerDepartment(Department aDepartment) {
		throw new UnsupportedOperationException();
	}

	public void updateDean(String aNewDean) {
		throw new UnsupportedOperationException();
	}
}