package oops;

public class EducationalEndowment extends Endowment {
	private String educationalInstitution;
	private String educationalDivision;
	public String getEducationalInstitution() {
		return educationalInstitution;
	}
	public void setEducationalInstitution(String educationalInstitution) {
		this.educationalInstitution = educationalInstitution;
	}
	public String getEducationalDivision() {
		return educationalDivision;
	}
	public void setEducationalDivision(String educationalDivision) {
		this.educationalDivision = educationalDivision;
	}
	public EducationalEndowment(String endowmentId, String holderName, String endowmentType, String registrationDate,
			String educationalInstitution, String educationalDivision) {
		super(endowmentId, holderName, endowmentType, registrationDate);
		this.educationalInstitution = educationalInstitution;
		this.educationalDivision = educationalDivision;
	}
	public double calculateEndowment() {
		double endowmentAmount = 0.0;
		if(educationalDivision.equals("School")) {
			endowmentAmount=30000;
		}
		if(educationalDivision.equals("UnderGraduate")){
			endowmentAmount=60000;
		}
		if(educationalDivision.equals("PostGraduate")){
			endowmentAmount=90000;
		}
		return endowmentAmount;
	}
}
