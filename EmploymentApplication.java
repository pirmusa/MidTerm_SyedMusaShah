package midterm.sms.model;

/*
 * Syed Musa Shah, SID: 200637189
 * Purpose: Model class to map employment application entity fields.
 */

public class EmploymentApplication {

    private String fullName;
    private String currentAddress;
    private String contactNumber;
    private String emailAddress;
    private String highestEducation;
    private String gender;
    private String dateAvailable;
    private String desiredPosition;
    private String desiredSalary;
    private String authorizedToWork;
    private String relativeInCompany;
    private String explanation;

    public EmploymentApplication() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCurrentAddress() {
        return currentAddress;
    }

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getHighestEducation() {
        return highestEducation;
    }

    public void setHighestEducation(String highestEducation) {
        this.highestEducation = highestEducation;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDateAvailable() {
        return dateAvailable;
    }

    public void setDateAvailable(String dateAvailable) {
        this.dateAvailable = dateAvailable;
    }

    public String getDesiredPosition() {
        return desiredPosition;
    }

    public void setDesiredPosition(String desiredPosition) {
        this.desiredPosition = desiredPosition;
    }

    public String getDesiredSalary() {
        return desiredSalary;
    }

    public void setDesiredSalary(String desiredSalary) {
        this.desiredSalary = desiredSalary;
    }

    public String getAuthorizedToWork() {
        return authorizedToWork;
    }

    public void setAuthorizedToWork(String authorizedToWork) {
        this.authorizedToWork = authorizedToWork;
    }

    public String getRelativeInCompany() {
        return relativeInCompany;
    }

    public void setRelativeInCompany(String relativeInCompany) {
        this.relativeInCompany = relativeInCompany;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}