package com.test1;

public class ActionableComplianceAuditTrail {
	private long auditTrailId;
	private String entityId;
	private String entityType;
	private String actionPerformed;
	private String previousValue;
	private String currentValue;
	private String performedBy;
	private String performedDate;
	private String approvalReference;
	private String ipAddress;
	private String sessionId;
	private String changeReason;
	private String status;

	public ActionableComplianceAuditTrail() {

	}

	public ActionableComplianceAuditTrail(long auditTrailId, String entityId, String entityType, String actionPerformed,
			String previousValue, String currentValue, String performedBy, String performedDate,
			String approvalReference, String ipAddress, String sessionId, String changeReason, String status) {
		super();
		this.auditTrailId = auditTrailId;
		this.entityId = entityId;
		this.entityType = entityType;
		this.actionPerformed = actionPerformed;
		this.previousValue = previousValue;
		this.currentValue = currentValue;
		this.performedBy = performedBy;
		this.performedDate = performedDate;
		this.approvalReference = approvalReference;
		this.ipAddress = ipAddress;
		this.sessionId = sessionId;
		this.changeReason = changeReason;
		this.status = status;
	}

	public long getAuditTrailId() {
		return auditTrailId;
	}

	public void setAuditTrailId(long auditTrailId) {
		this.auditTrailId = auditTrailId;
	}

	public String getEntityId() {
		return entityId;
	}

	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}

	public String getEntityType() {
		return entityType;
	}

	public void setEntityType(String entityType) {
		this.entityType = entityType;
	}

	public String getActionPerformed() {
		return actionPerformed;
	}

	public void setActionPerformed(String actionPerformed) {
		this.actionPerformed = actionPerformed;
	}

	public String getPreviousValue() {
		return previousValue;
	}

	public void setPreviousValue(String previousValue) {
		this.previousValue = previousValue;
	}

	public String getCurrentValue() {
		return currentValue;
	}

	public void setCurrentValue(String currentValue) {
		this.currentValue = currentValue;
	}

	public String getPerformedBy() {
		return performedBy;
	}

	public void setPerformedBy(String performedBy) {
		this.performedBy = performedBy;
	}

	public String getPerformedDate() {
		return performedDate;
	}

	public void setPerformedDate(String performedDate) {
		this.performedDate = performedDate;
	}

	public String getApprovalReference() {
		return approvalReference;
	}

	public void setApprovalReference(String approvalReference) {
		this.approvalReference = approvalReference;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public String getChangeReason() {
		return changeReason;
	}

	public void setChangeReason(String changeReason) {
		this.changeReason = changeReason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
