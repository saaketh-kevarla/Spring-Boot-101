package com.hailspring.springmvc;

import jakarta.validation.Valid;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CustomerController {


    //add an initbinder ... to convert trim input strings
    // remove leading and trailing whitespace
    @InitBinder
    public void initBinder(WebDataBinder dataBinder){

        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
        dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
    }


    @GetMapping("/")
    public String showCustomerForm(Model themodel){

        themodel.addAttribute("customer", new Customer());

        return "customer-form";
    }


    @PostMapping("/processForm")
    public String processCustomerForm(@Valid @ModelAttribute("customer") Customer customer,
                                      BindingResult bindingResult){

        System.out.println("LastName: |"+customer.getLastName()+"|");

        System.out.println(bindingResult.toString());

        System.out.println("\n\n");

        if(bindingResult.hasErrors()){
            return "customer-form";
        }
        else{
            return "customer-confirmation";
        }
    }
}
