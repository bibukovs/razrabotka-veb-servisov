package ua.edu.kibit.creditlab2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.kibit.creditlab2.entity.Card;

public interface CardRepository extends JpaRepository<Card, Long> {
}