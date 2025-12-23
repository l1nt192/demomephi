package org.example.demo_mephi.Service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.demo_mephi.entity.Country;
import org.example.demo_mephi.entity.User;
import org.example.demo_mephi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Getter
public class UserService {
    private final UserRepository userRepository;
    public User addUser(User user)
    {
        return userRepository.save(user);
    }
    public List<User> findUsersByCountry(List<Country> country)
    {
        return userRepository.findUserByCountryInOrderByCountry(country);
    }
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

}
