class PerformanceEvaluation {
	private String _evaluationId;
	private String _period;
	private double _score;
	private AcademicStaffMember _evaluatedMember;

	public PerformanceEvaluation(String aEvaluationId, String aPeriod, double aScore) {
		throw new UnsupportedOperationException();
	}

	public void calculateScore(int aPublicationsCount, int aCoursesCount) {
		throw new UnsupportedOperationException();
	}

	public void approveEvaluation(boolean aApproved) {
		throw new UnsupportedOperationException();
	}

	public String getEvaluationId() {
		return this._evaluationId;
	}

	public void setEvaluatedMember(AcademicStaffMember aEvaluatedMember) {
		this._evaluatedMember = aEvaluatedMember;
	}
}