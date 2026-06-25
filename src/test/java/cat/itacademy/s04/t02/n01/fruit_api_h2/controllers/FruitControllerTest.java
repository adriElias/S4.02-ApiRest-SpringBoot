package cat.itacademy.s04.t02.n01.fruit_api_h2.controllers;

import cat.itacademy.s04.t02.n01.fruit_api_h2.model.Fruit;
import cat.itacademy.s04.t02.n01.fruit_api_h2.repository.FruitRepository;
import cat.itacademy.s04.t02.n01.fruit_api_h2.model.dto.FruitDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
public class FruitControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private FruitRepository fruitRepository;

    @BeforeEach
    void cleanDb() {
        fruitRepository.deleteAll();
    }

    @Test
    void createFruit_Returns201_WhenDataIsValid() throws Exception {
        FruitDTO fruitDTO = new FruitDTO(null, "Apple", 5);

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isCreated());
    }

    @Test
    void createFruit_Returns400_WhenDataIsInvalid() throws Exception {
        FruitDTO fruitDTO = new FruitDTO(null, "", -3);

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllFruits_Returns200AndEmptyList_WhenNoFruitsExist() throws Exception {
        mockMvc.perform(get("/fruits")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void getAllFruits_Returns200AndListOfFruits_WhenFruitsExist() throws Exception {
        fruitRepository.save(new Fruit(null, "Banana", 3));
        fruitRepository.save(new Fruit(null, "Orange", 2));

        mockMvc.perform(get("/fruits")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getFruitById_Returns200_WhenFruitExists() throws Exception {
        Fruit fruitSaved = fruitRepository.save(new Fruit(null, "Pear", 4));

        mockMvc.perform(get("/fruits/{id}", fruitSaved.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(fruitSaved.getId()))
                .andExpect(jsonPath("$.name").value("Pear"))
                .andExpect(jsonPath("$.weightInKilos").value(4));
    }

    @Test
    void getFruitById_Returns404_WhenFruitDoesNotExist() throws Exception {
        mockMvc.perform(get("/fruits/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateFruit_Returns200_WhenFruitExists() throws Exception {
        Fruit saved = fruitRepository.save(new Fruit(null, "Banana", 3));

        FruitDTO fruitDTOUpdated = new FruitDTO(null, "Updated Banana", 10);

        mockMvc.perform(put("/fruits/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTOUpdated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Banana"))
                .andExpect(jsonPath("$.weightInKilos").value(10));
    }

    @Test
    void updateFruit_Returns404_WhenFruitDoesNotExist() throws Exception {
        FruitDTO fruitDTOUpdated = new FruitDTO(null, "Ghost Fruit", 1);

        mockMvc.perform(put("/fruits/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTOUpdated)))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteFruit_Returns204_WhenFruitExists() throws Exception {
        Fruit fruitSaved = fruitRepository.save(new Fruit(null, "Kiwi", 2));

        mockMvc.perform(delete("/fruits/{id}", fruitSaved.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteFruit_Returns404_WhenFruitDoesNotExist() throws Exception {
        mockMvc.perform(delete("/fruits/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

}
