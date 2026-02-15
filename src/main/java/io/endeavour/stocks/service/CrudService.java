package io.endeavour.stocks.service;

import io.endeavour.stocks.StockException;
import io.endeavour.stocks.entity.crud.Person;
import io.endeavour.stocks.repository.crud.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.Optional;

@Service
public class CrudService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CrudService.class);

    PersonRepository personRepository;

    public CrudService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> getAllPersons(){
        return personRepository.findAll();
    }

    public Optional<Person> getPerson(Integer personID) {
       return personRepository.findById(personID);

    }

    @Transactional("transactionManagerCrud")
    public Person insertPerson(Optional<Person> personOptional) {
        if(personOptional.isEmpty()){
            throw new IllegalArgumentException("Person object to be inserted was not sent");
        }
        Person person = personOptional.get();
        if(person.getAddressList() != null && !person.getAddressList().isEmpty()){
            person.getAddressList().forEach(address -> address.setPerson(person));
        }
        return personRepository.save(person);
    }

    public Person updatePerson(Person person) {
        int personID = person.getPersonID();
        if(personRepository.existsById(personID)){
            return insertPerson(Optional.of(person));
        }else{
            throw new StockException("Person ID to be updated does not exist in the database");
        }
    }

    public void removePerson(Integer personID){
        if(personRepository.existsById(personID)){
            personRepository.deleteById(personID);
        }else {
            throw new StockException("Person ID to be deleted does not exist in the database");
        }
    }

}
