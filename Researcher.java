class Researcher extends AcademicStaffMember {
	private String _researchArea;
	private int _hIndex;
	private int _activeGrantsCount;

	public Researcher(String aStaffId, String aFullName, String aAcademicDegree, String aResearchArea, int aHIndex, int aActiveGrantsCount) {
		throw new UnsupportedOperationException();
	}

	public void submitPublication(Publication aPublication) {
		throw new UnsupportedOperationException();
	}

	public void registerGrant(String aGrantTitle) {
		throw new UnsupportedOperationException();
	}
}