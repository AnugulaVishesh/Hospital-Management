package com.alpha.Hospital.Billing;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface BillRepository extends JpaRepository<Bill, Long> {
	
	
}