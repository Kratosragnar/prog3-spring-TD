package hei.school.hello.repository;

import hei.school.hello.entity.HelloMessage;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class HelloRepository {

    private final List<HelloMessage> messages = new ArrayList<>();

    public HelloRepository() {
        messages.add(new HelloMessage(1L, "Hello world !"));
    }

    public HelloMessage getHelloMessage() {
        if (messages.isEmpty()) {
            return new HelloMessage("Hello world !");
        }
        return messages.get(0);
    }

    public HelloMessage save(HelloMessage message) {
        Long newId = (long) (messages.size() + 1);
        HelloMessage newMessage = new HelloMessage(newId, message.getMessage());
        messages.add(newMessage);
        return newMessage;
    }

    public List<HelloMessage> findAll() {
        return new ArrayList<>(messages);
    }

    public HelloMessage findById(Long id) {
        return messages.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}