package com.transactionallearning.handler;

import com.transactionallearning.entity.AuditLog;
import com.transactionallearning.entity.Order;
import com.transactionallearning.repositories.AuditLogRepo;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
public class AuditHandler {

    private final AuditLogRepo auditLogRepo;

    public AuditHandler(AuditLogRepo auditLogRepo){
        this.auditLogRepo=auditLogRepo;
    }



    //Log audit  details (run in and independent transaction)
     @Transactional(propagation= Propagation.REQUIRES_NEW)
    public void logAuditDetails(Order order,String action){
        AuditLog auditLog=new AuditLog();
        auditLog.setOrderId(Long.valueOf(order.getId()));
        auditLog.setAction(action);
        auditLog.setTimestamp(LocalDateTime.now());

        auditLogRepo.save(auditLog);

    }






}
