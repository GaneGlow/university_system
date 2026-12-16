import java.util.List;

public class AcademicStaffMember {
	private String _staffId;
	private String _fullName;
	private String _academicDegree;
	private java.util.List<PerformanceEvaluation> _evaluations = new ArrayList<>();

	public AcademicStaffMember(String aStaffId, String aFullName, String aAcademicDegree) {
		throw new UnsupportedOperationException();
	}

	public void addEvaluation(PerformanceEvaluation aEvaluation) {
		throw new UnsupportedOperationException();
	}

	public void updateDegree(String aNewDegree) {
		throw new UnsupportedOperationException();
	}

	public String getProfileSummary() {
		throw new UnsupportedOperationException();
	}

	public String getFullName() {
		return this._fullName;
	}
}