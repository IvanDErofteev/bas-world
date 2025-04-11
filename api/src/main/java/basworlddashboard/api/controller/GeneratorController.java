package basworlddashboard.api.controller;

import eventgenerator.buisness.GeneratorService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@NoArgsConstructor
@RequestMapping("/api/generator")
public class GeneratorController {
    private GeneratorService generatorService = new GeneratorService();

    @PostMapping("")
    public void generateEvents() {
        generatorService.generate();
    }
}
