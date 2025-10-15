package com.racerbay88.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.racerbay88.dao.GenericDAO;
import com.racerbay88.service.GenericService;
import com.racerbay88.service.impl.GenericServiceImpl;
import com.racerbay88.dao.AuditLogDAO;
import com.racerbay88.domain.AuditLog;
import com.racerbay88.dto.AuditLogDTO;
import com.racerbay88.dto.AuditLogSearchDTO;
import com.racerbay88.dto.AuditLogPageDTO;
import com.racerbay88.dto.AuditLogConvertCriteriaDTO;
import com.racerbay88.dto.common.RequestDTO;
import com.racerbay88.dto.common.ResultDTO;
import com.racerbay88.service.AuditLogService;
import com.racerbay88.util.ControllerUtils;


@Service
public class AuditLogServiceImpl extends GenericServiceImpl<AuditLog, Integer> implements AuditLogService {

    private final static Logger logger = LoggerFactory.getLogger(AuditLogServiceImpl.class);

	@Autowired
	AuditLogDAO auditLogDao;

	

	@Override
	public GenericDAO<AuditLog, Integer> getDAO() {
		return (GenericDAO<AuditLog, Integer>) auditLogDao;
	}
	
	public List<AuditLog> findAll () {
		List<AuditLog> auditLogs = auditLogDao.findAll();
		
		return auditLogs;	
		
	}

	public ResultDTO addAuditLog(AuditLogDTO auditLogDTO, RequestDTO requestDTO) {

		AuditLog auditLog = new AuditLog();

		auditLog.setAuditLogId(auditLogDTO.getAuditLogId());

		auditLog.setAction(auditLogDTO.getAction());

		auditLog.setDate(auditLogDTO.getDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		auditLog = auditLogDao.save(auditLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AuditLog> getAllAuditLogs(Pageable pageable) {
		return auditLogDao.findAll(pageable);
	}

	public Page<AuditLog> getAllAuditLogs(Specification<AuditLog> spec, Pageable pageable) {
		return auditLogDao.findAll(spec, pageable);
	}

	public ResponseEntity<AuditLogPageDTO> getAuditLogs(AuditLogSearchDTO auditLogSearchDTO) {
	
			Integer auditLogId = auditLogSearchDTO.getAuditLogId(); 
 			String action = auditLogSearchDTO.getAction(); 
 			Date date = auditLogSearchDTO.getDate();
 			String sortBy = auditLogSearchDTO.getSortBy();
			String sortOrder = auditLogSearchDTO.getSortOrder();
			String searchQuery = auditLogSearchDTO.getSearchQuery();
			Integer page = auditLogSearchDTO.getPage();
			Integer size = auditLogSearchDTO.getSize();

	        Specification<AuditLog> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, auditLogId, "auditLogId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, action, "action"); 
			
			spec = ControllerUtils.andIfNecessary(spec, date, "date");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("action")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<AuditLog> auditLogs = this.getAllAuditLogs(spec, pageable);
		
		//System.out.println(String.valueOf(auditLogs.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(auditLogs.getTotalPages()));
		
		List<AuditLog> auditLogsList = auditLogs.getContent();
		
		AuditLogConvertCriteriaDTO convertCriteria = new AuditLogConvertCriteriaDTO();
		List<AuditLogDTO> auditLogDTOs = this.convertAuditLogsToAuditLogDTOs(auditLogsList,convertCriteria);
		
		AuditLogPageDTO auditLogPageDTO = new AuditLogPageDTO();
		auditLogPageDTO.setAuditLogs(auditLogDTOs);
		auditLogPageDTO.setTotalElements(auditLogs.getTotalElements());
		return ResponseEntity.ok(auditLogPageDTO);
	}

	public List<AuditLogDTO> convertAuditLogsToAuditLogDTOs(List<AuditLog> auditLogs, AuditLogConvertCriteriaDTO convertCriteria) {
		
		List<AuditLogDTO> auditLogDTOs = new ArrayList<AuditLogDTO>();
		
		for (AuditLog auditLog : auditLogs) {
			auditLogDTOs.add(convertAuditLogToAuditLogDTO(auditLog,convertCriteria));
		}
		
		return auditLogDTOs;

	}
	
	public AuditLogDTO convertAuditLogToAuditLogDTO(AuditLog auditLog, AuditLogConvertCriteriaDTO convertCriteria) {
		
		AuditLogDTO auditLogDTO = new AuditLogDTO();

		auditLogDTO.setAuditLogId(auditLog.getAuditLogId());

		auditLogDTO.setAction(auditLog.getAction());

		auditLogDTO.setDate(auditLog.getDate());
		
		return auditLogDTO;
	}

	public ResultDTO updateAuditLog(AuditLogDTO auditLogDTO, RequestDTO requestDTO) {
		
		AuditLog auditLog = auditLogDao.getById(auditLogDTO.getAuditLogId());
		
		auditLog.setAuditLogId(ControllerUtils.setValue(auditLog.getAuditLogId(), auditLogDTO.getAuditLogId()));
		
		auditLog.setAction(ControllerUtils.setValue(auditLog.getAction(), auditLogDTO.getAction()));
		
		auditLog.setDate(ControllerUtils.setValue(auditLog.getDate(), auditLogDTO.getDate()));

        auditLog = auditLogDao.save(auditLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AuditLogDTO getAuditLogDTOById(Integer auditLogId) {
	
		AuditLog auditLog = auditLogDao.getById(auditLogId);
		
		AuditLogConvertCriteriaDTO convertCriteria = new AuditLogConvertCriteriaDTO();
		return(this.convertAuditLogToAuditLogDTO(auditLog,convertCriteria));
	}

}
