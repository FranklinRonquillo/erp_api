package co.com.flexiespumas.erp.controllers;

import co.com.flexiespumas.erp.entities.product.Category;
import co.com.flexiespumas.erp.repositories.transaction.TransactionRepository;
import co.com.flexiespumas.erp.services.EmailService;
import co.com.flexiespumas.erp.services.inventory.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    CategoryService categoryService;

    @Autowired
    TransactionRepository transactionRepository;

    @GetMapping(path = "/{pass}")
    public List<Category> testMethod(@PathVariable String pass){
//        return categoryService.deleteCategoryParent(name);
        System.out.println(new BCryptPasswordEncoder().encode(pass));
        return null;
    }

    @GetMapping(path = "")
    public List<Category> testMethod2(){
//        return categoryService.deleteCategoryParent(name);
//        System.out.println(transactionRepository.sumByQuantityWhereTransactionstatus_Id(1L,2L));
        return null;
    }

    private final EmailService emailService;

    public TestController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/email")
    public String sendTestEmail() {
        emailService.sendEmail("franklingabrielrm@ufps.edu.co", "Prueba SMTP", "¡Hola! Este es un correo de prueba.");
        return "Correo enviado!";
    }

}