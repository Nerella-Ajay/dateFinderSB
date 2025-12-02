package com.example.datefinder;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@RestController

public class MyController {
    
    @GetMapping("/")
    public String getDateFinder(){
        LocalDate now = LocalDate.now();   
        LocalDate plus100Days = now.plusDays(100);
        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String date = plus100Days.format(format1);

        return date;

    }
}
