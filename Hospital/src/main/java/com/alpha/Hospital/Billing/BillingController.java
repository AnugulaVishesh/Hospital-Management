package com.alpha.Hospital.Billing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/billing")
public class BillingController {
	@Autowired
	private AdminRepository adminRepo;

    @Autowired
    private BillingService service;

    
    @PostMapping("/addAdmin")
    public Admin addAdmin(@RequestBody Admin admin){
        return adminRepo.save(admin);
    }
    @PostMapping("/login")
    public String login(@RequestParam String username,@RequestParam String password){
        return service.login(username,password);
    }

    // generate bill
    @PostMapping("/generate")
    public Bill generate(@RequestBody Bill bill){
        return service.generateBill(bill);
    }

    // view bills
    @GetMapping("/all")
    public List<Bill> getBills(){
        return service.getAllBills();
    }
}