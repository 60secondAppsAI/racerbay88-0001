package com.racerbay88.dao;

import java.util.List;
import java.util.Date;

import com.racerbay88.dao.GenericDAO;
import com.racerbay88.domain.Invoice;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface InvoiceDAO extends GenericDAO<Invoice, Integer> {
  
	List<Invoice> findAll();
	


}

