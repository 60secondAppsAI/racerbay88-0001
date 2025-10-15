package com.racerbay88.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAuditLogDTO {

	private Integer ownerId;

	private Integer auditLogId;

	private Integer auditLogStatus;
	
	private Integer nextOrPrevious;
}

