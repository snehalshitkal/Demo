package com.example.demo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class DemoController
{
     private static final Logger logger = LoggerFactory.getLogger(DemoController.class);

    @GetMapping
    public  String Display()
    {
        logger.info("Api called");
        return "Hii shivansh";
    }

    @GetMapping("/show")
    public void Show()
    {
        System.out.println("This is Demo priject");
    }
}
