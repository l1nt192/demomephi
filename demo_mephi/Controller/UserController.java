package org.example.demo_mephi.Controller;

import lombok.RequiredArgsConstructor;
import org.example.demo_mephi.Service.UserService;
import org.example.demo_mephi.entity.Country;
import org.example.demo_mephi.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user-api/v1")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @GetMapping("/users")
    public List<User> findAllUsers()
    {
        return userService.findAllUsers();
    }
    @PostMapping("/users")
    public User addUser(@RequestBody User user)
    {
        return userService.addUser(user);
    }
    @GetMapping("/additional-info")
    public ResponseEntity<List<User>> findUsersByCountries(
            @RequestParam(name = "countries") String countriesParam) {
        try {
            List<Country> countries = Arrays.stream(countriesParam.split(","))
                    .map(String::trim)
                    .map(String::toUpperCase)
                    .map(Country::valueOf)
                    .collect(Collectors.toList());
            List<User> result = userService.findUsersByCountry(countries);
            return ResponseEntity.ok(result);
        }
        catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
