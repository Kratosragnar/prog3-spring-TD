package hei.school.hello.repository;

import hei.school.hello.entity.HelloMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HelloMessageRepository extends JpaRepository<HelloMessage, Long> {
}