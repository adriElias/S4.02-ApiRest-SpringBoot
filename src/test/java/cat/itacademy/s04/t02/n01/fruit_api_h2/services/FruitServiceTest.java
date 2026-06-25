package cat.itacademy.s04.t02.n01.fruit_api_h2.services;

import cat.itacademy.s04.t02.n01.fruit_api_h2.exception.FruitNotFoundException;
import cat.itacademy.s04.t02.n01.fruit_api_h2.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit_api_h2.model.dto.FruitDTO;
import cat.itacademy.s04.t02.n01.fruit_api_h2.repository.FruitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FruitServiceTest {
    private FruitRepository fruitRepository;
    private FruitService fruitService;

    @BeforeEach
    void setUp() {
        fruitRepository = mock(FruitRepository.class);
        fruitService = new FruitService(fruitRepository);
    }

    @Test
    void createFruit_SavesFruitCorrectly() {
        FruitDTO fruitDTO = new FruitDTO(null, "Apple", 5);

        Fruit savedFruit = new Fruit(1L, "Apple", 5);
        when(fruitRepository.save(any(Fruit.class))).thenReturn(savedFruit);

        FruitDTO fruitDTO1Result = fruitService.createFruit(fruitDTO);

        assertEquals(1L, fruitDTO1Result.getId());
        assertEquals("Apple", fruitDTO1Result.getName());
        assertEquals(5, fruitDTO1Result.getWeightInKilos());
    }

    @Test
    void getFruitById_ReturnsFruit_WhenExists() {
        Fruit fruit = new Fruit(1L, "Banana", 3);
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruit));

        FruitDTO fruitDTOResult = fruitService.getFruitById(1L);

        assertEquals("Banana", fruitDTOResult.getName());
        assertEquals(3, fruitDTOResult.getWeightInKilos());
    }

    @Test
    void getFruitById_ThrowsException_WhenNotFound() {
        when(fruitRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(FruitNotFoundException.class, () -> fruitService.getFruitById(99L));
    }

    @Test
    void updateFruit_UpdatesCorrectly() {
        Fruit fruitExisting = new Fruit(1L, "Orange", 2);
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruitExisting));

        Fruit fruitUpdated = new Fruit(1L, "Updated Orange", 10);
        when(fruitRepository.save(any(Fruit.class))).thenReturn(fruitUpdated);

        FruitDTO fruitDTO = new FruitDTO(null, "Updated Orange", 10);

        FruitDTO fruitDTOResult = fruitService.updateFruit(1L, fruitDTO);

        assertEquals("Updated Orange", fruitDTOResult.getName());
        assertEquals(10, fruitDTOResult.getWeightInKilos());
    }

    @Test
    void deleteFruit_DeletesCorrectly() {
        Fruit fruitExisting = new Fruit(1L, "Kiwi", 2);
        when(fruitRepository.findById(1L)).thenReturn(Optional.of(fruitExisting));

        fruitService.deleteFruit(1L);

        verify(fruitRepository, times(1)).delete(fruitExisting);
    }
}
