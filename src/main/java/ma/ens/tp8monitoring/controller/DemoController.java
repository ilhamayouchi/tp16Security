package ma.ens.tp8monitoring.controller;

import lombok.RequiredArgsConstructor;
import ma.ens.tp8monitoring.service.DemoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class DemoController {
    private final DemoService service;

    @GetMapping("/process")
    public String process() {
        return service.processData();
    }
}
