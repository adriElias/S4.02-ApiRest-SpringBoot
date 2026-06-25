package cat.itacademy.s04.t02.n01.fruit_api_h2.controllers;

import cat.itacademy.s04.t02.n01.fruit_api_h2.model.dto.FruitDTO;
import cat.itacademy.s04.t02.n01.fruit_api_h2.services.FruitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fruits")
public class FruitController {

    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @PostMapping
    public ResponseEntity<FruitDTO> createFruit(@Valid @RequestBody FruitDTO fruitDTO) {
        FruitDTO fruitDTOCreated = fruitService.createFruit(fruitDTO);
        return new ResponseEntity<>(fruitDTOCreated, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FruitDTO>> getAllFruits() {
        return ResponseEntity.ok(fruitService.getAllFruits());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FruitDTO> getFruitById(@PathVariable Long id) {
        FruitDTO fruitDTO = fruitService.getFruitById(id);
        return ResponseEntity.ok(fruitDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FruitDTO> updateFruit(
            @PathVariable Long id,
            @Valid @RequestBody FruitDTO fruitDTO) {

        FruitDTO fruitDTOUpdated = fruitService.updateFruit(id, fruitDTO);
        return ResponseEntity.ok(fruitDTOUpdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFruit(@PathVariable Long id) {
        fruitService.deleteFruit(id);
        return ResponseEntity.noContent().build();
    }
}
