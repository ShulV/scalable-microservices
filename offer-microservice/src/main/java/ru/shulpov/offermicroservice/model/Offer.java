package ru.shulpov.offermicroservice.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document("offers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Offer {
    @Id
    private String id;
    @Field("candidate_id")
    private Long candidateId;
    private String name;
    @Indexed
    private String level;
    @Field("experience_in_years")
    private Short experienceInYears;
    @Field("current_salary")
    private Long currentSalary;
    @Field("recommended_salary")
    private Long recommendedSalary;
}
