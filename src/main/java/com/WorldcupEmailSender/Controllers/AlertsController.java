package com.WorldcupEmailSender.Controllers;

import com.WorldcupEmailSender.Utils.rmqProducer;
import com.WorldcupEmailSender.models.DTOs.AlertDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alerts")
public class AlertsController {
    private final rmqProducer rc;
    AlertsController(rmqProducer rc){
        this.rc=rc;
    }
    @PostMapping
    public ResponseEntity<String> alertHandler(@Valid @RequestBody AlertDto alertDto){
        if(alertDto == null) {
            return ResponseEntity.badRequest().body("Alert data cannot be null");
        }
        try {
            rc.sendAlert(alertDto);
            return ResponseEntity.accepted().body("Alert sent successfully");
        } catch(Exception e) {
            return ResponseEntity.internalServerError().body("Failed to send alert: " + e.getMessage());
        }
    }
}
