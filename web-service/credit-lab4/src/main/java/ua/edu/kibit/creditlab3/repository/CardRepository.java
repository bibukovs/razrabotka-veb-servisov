package ua.edu.kibit.creditlab3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.kibit.creditlab3.entity.Card;

import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {

    Optional<Card> findByEmail(String email);
}