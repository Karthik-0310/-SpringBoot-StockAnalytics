package io.endeavour.stocks.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.endeavour.stocks.entity.crud.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc // Signal to spring junit test framework that e are going to use MockMVC to generate requests and process responses.
class CrudControllerTest {
    private static final Logger LOGGER = LoggerFactory.getLogger(CrudControllerTest.class);

    @Autowired
    MockMvc mockMvc;

    // Object Mapper is used to convert a JSON string to Object and vice versa
    ObjectMapper objectMapper = JsonMapper.builder().addModule(new JavaTimeModule()).build();

    // This is threadLocal object is shared between the methods that are executed by the same Thread
    ThreadLocal<Person> personThreadLocal = new ThreadLocal<>();

    @Test
    public void getPerson_NotFound() throws Exception {

        // Request Builder is building a request with the URL and the Http verb used in the request
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/crud/getPerson?personID=1");

        // Assert statement is built into and Expect call
        mockMvc.perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isNotFound()); //Checking the Http status from the response is 404 or not
    }

    @Test
    public void getPerson_Exists() throws Exception {
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/crud/getPerson?personID=2018");

        MvcResult mvcResult = mockMvc.perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        String contentAsString = mvcResult.getResponse().getContentAsString(); // Extract contents of ResponseBody to String
        LOGGER.info("Http Response extracted as a String is {}", contentAsString);

        Person returnedPerson = objectMapper.readValue(contentAsString, Person.class); //object Mapper readValue call converts a JSON String to an object
        LOGGER.info("Person obejct returned is {}", returnedPerson);

        assertEquals("Godzilla", returnedPerson.getFirstName());

        assertEquals(1980, returnedPerson.getDob().getYear());
    }

    /**
     *
     */
    @Nested
    public class UpdateDeletePerson{

        @BeforeEach //Signifies that this code needs to run before each and every test case runs
        public void insertPerson() throws Exception {
            String inputJSON = readJSONFromFile("data/create-person.json");
            LOGGER.info("JSON to be inserted into the person table is {}", inputJSON);

            Person personBeforeInsertion = objectMapper.readValue(inputJSON, Person.class);

            // This request builder will be able to construct a Http Request with verb POST, content type being JSON and adding the input JSON and
            //adding the input JSON to Http Request Bosy
            MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/crud/insertPerson")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(inputJSON);

            MvcResult mvcResult = mockMvc.perform(requestBuilder)
                    .andExpect(MockMvcResultMatchers.status().isOk())
                    .andReturn();

            String contentAsString = mvcResult.getResponse().getContentAsString();

            Person personAfterInsertion = objectMapper.readValue(contentAsString, Person.class);
            LOGGER.info("Person object after insertion is {}", personAfterInsertion);

//            assertTrue(personAfterInsertion.getPersonID() != 0);
//
//            assertEquals(personBeforeInsertion.getAddressList().size(), personAfterInsertion.getAddressList().size());
//
//            assertEquals(personBeforeInsertion, personAfterInsertion);

            // @BeforeEach and its @Test will be run in the same thread, therefore sharing the insertedPerson to the @Test method through a ThreadLocal
            personThreadLocal.set(personAfterInsertion);

        }

        @Test
        public void updatePerson_HappyPath() throws Exception {
            Person originalintertedPerson = personThreadLocal.get();

            Person person = originalintertedPerson.clone();
            LOGGER.info("Person Before update is {} ",person);

            person.setFirstName("After_Update_FN");
            person.setLastName("After_Update_LN");
            person.setDob(LocalDate.parse("1933-01-01", DateTimeFormatter.ofPattern("yyyy-MM-dd")));

            MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.put("/crud/updatePerson?personID=" +person.getPersonID())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsBytes(person));// Convert person object from above to a JSON String using objectmapper.writeValueAsBytes call

            MvcResult mvcResult = mockMvc.perform(requestBuilder)
                    .andExpect(MockMvcResultMatchers.status().isOk())
                    .andReturn();

            String contentAsString = mvcResult.getResponse().getContentAsString();
            Person updatedPerson = objectMapper.readValue(contentAsString, Person.class);
            LOGGER.info("Person after update is {}", updatedPerson);

            assertTrue(person.equals(updatedPerson));
            assertFalse(originalintertedPerson.equals(updatedPerson));


            personThreadLocal.remove();

        }

        @Test
        public void updatePerson_PersonIDMismatch() throws Exception {
            Person originalintertedPerson = personThreadLocal.get();

            Person person = originalintertedPerson.clone();
            LOGGER.info("Person Before update is {} ",person);

            person.setFirstName("Updated_Test_First_Name");
            person.setLastName("Updated_Test_Last_Name");
            person.setDob(LocalDate.parse("1933-01-01", DateTimeFormatter.ofPattern("yyyy-MM-dd")));

            MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.put("/crud/updatePerson?personID=100")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsBytes(person)); // Convert person object from above to a JSON String using objectmapper.writeValueAsBytes call

            mockMvc.perform(requestBuilder)
                    .andExpect(MockMvcResultMatchers.status().isBadRequest());

            personThreadLocal.remove();
        }

        @Test
        public void deletePerson_HappyPath() throws Exception {
            Person personToBeDeleted = personThreadLocal.get();

            MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/crud/deletePerson?personID=" + personToBeDeleted.getPersonID());

            ResultActions resultActions = mockMvc.perform(requestBuilder)
                    .andExpect(MockMvcResultMatchers.status().isOk());

            personThreadLocal.remove();
        }

        @Test
        public void deletePerson_DoesNotExist() throws Exception {
            Person personToBeDeleted = personThreadLocal.get();

            MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/crud/deletePerson?personID=100");

            ResultActions resultActions = mockMvc.perform(requestBuilder)
                    .andExpect(MockMvcResultMatchers.status().isBadRequest());

            personThreadLocal.remove();
        }

    }

    /**
     * Method to read a file as a String from the given input File Path
     * @param filePath
     * @return
     * @throws IOException
     */
    private String  readJSONFromFile(String filePath) throws IOException {
       Resource resource = new ClassPathResource(filePath);
       return Files.readString(resource.getFile().toPath());
    }

}
