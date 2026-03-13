package hei.school.hello.controller;

import hei.school.hello.entity.HelloMessage;
import hei.school.hello.service.HelloService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello-world")
    public String helloWorld() {
        return helloService.getHelloMessage().getMessage();
    }

    @GetMapping("/hello-world/{name}")
    public String helloWithPathVariable(@PathVariable String name) {
        return helloService.getPersonalizedMessage(name);
    }

    @GetMapping("/hello-world/greet")
    public String helloWithRequestParam(@RequestParam(defaultValue = "World") String name) {
        return helloService.getPersonalizedMessage(name);
    }

    @PostMapping("/hello-world")
    public HelloMessage createHelloMessage(@RequestBody HelloMessage message) {
        return helloService.saveHelloMessage(message);
    }

    @GetMapping("/api/messages")
    public List<HelloMessage> getAllMessages() {
        return helloService.getAllMessages();
    }

    @PostMapping("/api/messages/db")
    public HelloMessage createMessageInDatabase(@RequestBody HelloMessage message) {
        return helloService.saveToDatabase(message);
    }

    @GetMapping("/api/messages/db")
    public List<HelloMessage> getAllMessagesFromDatabase() {
        return helloService.getAllFromDatabase();
    }
}