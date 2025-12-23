package org.example.demo_mephi.repository;

import org.example.demo_mephi.entity.Country;
import org.example.demo_mephi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findUserByCountryInOrderByCountry(List<Country> countries);
}
