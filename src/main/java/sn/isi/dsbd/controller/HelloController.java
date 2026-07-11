package sn.isi.dsbd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import sn.isi.greeting.service.CalculatorService;
import sn.isi.greeting.service.GreeterService;

@RestController
@RequestMapping("/api")
public class HelloController {

    private GreeterService greetingService;

    private CalculatorService calculatorService;

    public HelloController(GreeterService greetingService, CalculatorService calculatorService) {
        this.greetingService = greetingService;
        this.calculatorService = calculatorService;
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(required = false) String name) {
        return greetingService.welcome(name);
    }

    @GetMapping("/bye")
    public String bye(@RequestParam String name) {
        return greetingService.bye(name);
    }

    @GetMapping("/sum")
    public int sum(@RequestParam int a, @RequestParam int b ) {
        return calculatorService.sum(a, b);
    }

}
