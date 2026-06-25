package cat.itacademy.s04.t02.n01.fruit_api_h2.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class FruitDTO {
    private Long id;

    @NotBlank(message = "Name must not be blank")
    private String name;

    @Positive(message = "Weight must be positive")
    private int weightInKilos;

    public FruitDTO() { }

    public FruitDTO(Long id, String name, int weightInKilos) {
        this.id = id;
        this.name = name;
        this.weightInKilos = weightInKilos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWeightInKilos() {
        return weightInKilos;
    }

    public void setWeightInKilos(int weightInKilos) {
        this.weightInKilos = weightInKilos;
    }
}
