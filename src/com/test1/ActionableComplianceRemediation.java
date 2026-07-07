package com.test1;

public class ActionableComplianceRemediation {
	private long remediationId;
	private long violationId;
	private String remediationPlanName;
	private String remediationAction;
	private String assignedTo;
	private String assignedDate;
	private String targetCompletionDate;
	private String actualCompletionDate;
	private String remediationPriority;
	private String remediationOwner;
	private String verificationOwner;
	private String verifiedBy;
	private String verificationDate;

	public ActionableComplianceRemediation() {

	}

	public ActionableComplianceRemediation(long remediationId, long violationId, String remediationPlanName,
			String remediationAction, String assignedTo, String assignedDate, String targetCompletionDate,
			String actualCompletionDate, String remediationPriority, String remediationOwner, String verificationOwner,
			String verifiedBy, String verificationDate) {
		super();
		this.remediationId = remediationId;
		this.violationId = violationId;
		this.remediationPlanName = remediationPlanName;
		this.remediationAction = remediationAction;
		this.assignedTo = assignedTo;
		this.assignedDate = assignedDate;
		this.targetCompletionDate = targetCompletionDate;
		this.actualCompletionDate = actualCompletionDate;
		this.remediationPriority = remediationPriority;
		this.remediationOwner = remediationOwner;
		this.verificationOwner = verificationOwner;
		this.verifiedBy = verifiedBy;
		this.verificationDate = verificationDate;
	}

	public long getRemediationId() {
		return remediationId;
	}

	public void setRemediationId(long remediationId) {
		this.remediationId = remediationId;
	}

	public long getViolationId() {
		return violationId;
	}

	public void setViolationId(long violationId) {
		this.violationId = violationId;
	}

	public String getRemediationPlanName() {
		return remediationPlanName;
	}

	public void setRemediationPlanName(String remediationPlanName) {
		this.remediationPlanName = remediationPlanName;
	}

	public String getRemediationAction() {
		return remediationAction;
	}

	public void setRemediationAction(String remediationAction) {
		this.remediationAction = remediationAction;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getAssignedDate() {
		return assignedDate;
	}

	public void setAssignedDate(String assignedDate) {
		this.assignedDate = assignedDate;
	}

	public String getTargetCompletionDate() {
		return targetCompletionDate;
	}

	public void setTargetCompletionDate(String targetCompletionDate) {
		this.targetCompletionDate = targetCompletionDate;
	}

	public String getActualCompletionDate() {
		return actualCompletionDate;
	}

	public void setActualCompletionDate(String actualCompletionDate) {
		this.actualCompletionDate = actualCompletionDate;
	}

	public String getRemediationPriority() {
		return remediationPriority;
	}

	public void setRemediationPriority(String remediationPriority) {
		this.remediationPriority = remediationPriority;
	}

	public String getRemediationOwner() {
		return remediationOwner;
	}

	public void setRemediationOwner(String remediationOwner) {
		this.remediationOwner = remediationOwner;
	}

	public String getVerificationOwner() {
		return verificationOwner;
	}

	public void setVerificationOwner(String verificationOwner) {
		this.verificationOwner = verificationOwner;
	}

	public String getVerifiedBy() {
		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public String getVerificationDate() {
		return verificationDate;
	}

	public void setVerificationDate(String verificationDate) {
		this.verificationDate = verificationDate;
	}

}
