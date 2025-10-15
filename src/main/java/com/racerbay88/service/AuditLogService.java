package com.racerbay88.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.racerbay88.domain.AuditLog;
import com.racerbay88.dto.AuditLogDTO;
import com.racerbay88.dto.AuditLogSearchDTO;
import com.racerbay88.dto.AuditLogPageDTO;
import com.racerbay88.dto.AuditLogConvertCriteriaDTO;
import com.racerbay88.service.GenericService;
import com.racerbay88.dto.common.RequestDTO;
import com.racerbay88.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AuditLogService extends GenericService<AuditLog, Integer> {

	List<AuditLog> findAll();

	ResultDTO addAuditLog(AuditLogDTO auditLogDTO, RequestDTO requestDTO);

	ResultDTO updateAuditLog(AuditLogDTO auditLogDTO, RequestDTO requestDTO);

    Page<AuditLog> getAllAuditLogs(Pageable pageable);

    Page<AuditLog> getAllAuditLogs(Specification<AuditLog> spec, Pageable pageable);

	ResponseEntity<AuditLogPageDTO> getAuditLogs(AuditLogSearchDTO auditLogSearchDTO);
	
	List<AuditLogDTO> convertAuditLogsToAuditLogDTOs(List<AuditLog> auditLogs, AuditLogConvertCriteriaDTO convertCriteria);

	AuditLogDTO getAuditLogDTOById(Integer auditLogId);



	
}
