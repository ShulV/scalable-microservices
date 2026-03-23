package ru.shulpov.calculationmicroservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "idempotency")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Idempotency {
    @Id
    @Column(length = 50)
    private String id;

    //todo очищать старые в воркере (или использовать redis с ttl)
    private LocalDateTime processedAt;
}
