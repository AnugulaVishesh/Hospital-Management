package com.alpha.Hospital.Billing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BillingService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private BillRepository billRepo;
    
    public String login(String username,String password){
        Admin admin = adminRepo.findByUsernameAndPassword(username,password);
        if(admin!=null){
            return "Login Successful";
        }else{
            return "Invalid Credentials";
        }
    }

    // generate bill
    public Bill generateBill(Bill bill){
        double total = bill.getDoctorFee() + bill.getMedicineFee();
        bill.setTotalAmount(total);
        return billRepo.save(bill);
    }

    // view all bills
    public List<Bill> getAllBills(){
        return billRepo.findAll();
    }
}
