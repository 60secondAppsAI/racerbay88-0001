package com.racerbay88.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.racerbay88.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.racerbay88.domain.AuditLog;
import com.racerbay88.dto.AuditLogDTO;
import com.racerbay88.dto.AuditLogSearchDTO;
import com.racerbay88.dto.AuditLogPageDTO;
import com.racerbay88.service.AuditLogService;
import com.racerbay88.dto.common.RequestDTO;
import com.racerbay88.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/auditLog")
@RestController
public class AuditLogController {

	private final static Logger logger = LoggerFactory.getLogger(AuditLogController.class);

	@Autowired
	AuditLogService auditLogService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AuditLog> getAll() {

		List<AuditLog> auditLogs = auditLogService.findAll();
		
		return auditLogs;	
	}

	@GetMapping(value = "/{auditLogId}")
	@ResponseBody
	public AuditLogDTO getAuditLog(@PathVariable Integer auditLogId) {
		
		return (auditLogService.getAuditLogDTOById(auditLogId));
	}

 	@RequestMapping(value = "/addAuditLog", method = RequestMethod.POST)
	public ResponseEntity<?> addAuditLog(@RequestBody AuditLogDTO auditLogDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = auditLogService.addAuditLog(auditLogDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/auditLogs")
	public ResponseEntity<AuditLogPageDTO> getAuditLogs(AuditLogSearchDTO auditLogSearchDTO) {
 
		return auditLogService.getAuditLogs(auditLogSearchDTO);
	}	

	@RequestMapping(value = "/updateAuditLog", method = RequestMethod.POST)
	public ResponseEntity<?> updateAuditLog(@RequestBody AuditLogDTO auditLogDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = auditLogService.updateAuditLog(auditLogDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
