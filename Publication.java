class Publication {
	private String _doi;
	private String _title;
	private int _publicationYear;
	private Researcher _author;

	public Publication(String aDoi, String aTitle, int aPublicationYear) {
		throw new UnsupportedOperationException();
	}

	public void verifyPublication() {
		throw new UnsupportedOperationException();
	}

	public void updateYear(int aYear) {
		throw new UnsupportedOperationException();
	}

	public String getTitle() {
		return this._title;
	}

	public void setAuthor(Researcher aAuthor) {
		this._author = aAuthor;
	}
}