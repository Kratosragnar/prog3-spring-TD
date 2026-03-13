package hei.school.hello.service;

import hei.school.hello.entity.HelloMessage;
import hei.school.hello.repository.HelloRepository;
import hei.school.hello.repository.HelloMessageRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HelloService {

    private final HelloRepository helloRepository;
    private final HelloMessageRepository helloMessageRepository;

    public HelloService(HelloRepository helloRepository, HelloMessageRepository helloMessageRepository) {
        this.helloRepository = helloRepository;
        this.helloMessageRepository = helloMessageRepository;
    }

    public HelloMessage getHelloMessage() {
        return helloRepository.getHelloMessage();
    }

    public String getPersonalizedMessage(String name) {
        return "Hello " + name + " !";
    }

    public HelloMessage saveHelloMessage(HelloMessage message) {
        return helloRepository.save(message);
    }

    public List<HelloMessage> getAllMessages() {
        return helloRepository.findAll();
    }

    public HelloMessage saveToDatabase(HelloMessage message) {
        return helloMessageRepository.save(message);
    }

    public List<HelloMessage> getAllFromDatabase() {
        return helloMessageRepository.findAll();
    }
}