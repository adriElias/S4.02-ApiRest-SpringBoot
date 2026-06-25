package cat.itacademy.s04.t02.n01.fruit_api_h2.services;

import cat.itacademy.s04.t02.n01.fruit_api_h2.exception.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit_api_h2.model.dto.FruitDTO;
import cat.itacademy.s04.t02.n01.fruit_api_h2.repository.FruitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FruitService {
    private final FruitRepository fruitRepository;

    public FruitService(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    public FruitDTO createFruit(FruitDTO fruitDTO) {
        Fruit fruit = new Fruit(
                null,
                fruitDTO.getName(),
                fruitDTO.getWeightInKilos()
        );

        Fruit saved = fruitRepository.save(fruit);

        return new FruitDTO(
                saved.getId(),
                saved.getName(),
                saved.getWeightInKilos()
        );
    }

    public List<FruitDTO> getAllFruits() {
        return fruitRepository.findAll()
                .stream()
                .map(f -> new FruitDTO(f.getId(), f.getName(), f.getWeightInKilos()))
                .toList();
    }

    public FruitDTO getFruitById(Long id) {
        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        return new FruitDTO(
                fruit.getId(),
                fruit.getName(),
                fruit.getWeightInKilos()
        );
    }

    public FruitDTO updateFruit(Long id, FruitDTO fruitDTO) {
        Fruit fruitExisting = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        fruitExisting.setName(fruitDTO.getName());
        fruitExisting.setWeightInKilos(fruitDTO.getWeightInKilos());

        Fruit FruitUpdated = fruitRepository.save(fruitExisting);

        return new FruitDTO(
                FruitUpdated.getId(),
                FruitUpdated.getName(),
                FruitUpdated.getWeightInKilos()
        );
    }

    public void deleteFruit(Long id) {
        Fruit fruitExisting = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        fruitRepository.delete(fruitExisting);
    }

}
