package org.example.demo_mephi.entity;

import jakarta.persistence.*;
import jdk.jfr.Unsigned;
import lombok.*;
@Builder
@Data
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name",nullable = false)
    private String firstName;
    @Column(name = "age",nullable = false)
    private Integer age;
    @Enumerated(EnumType.STRING)
    @Column(name = "country",nullable = false)
    Country country;

}
