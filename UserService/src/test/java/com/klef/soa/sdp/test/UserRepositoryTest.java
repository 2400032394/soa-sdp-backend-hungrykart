
package com.klef.soa.sdp.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.klef.soa.sdp.entity.Role;
import com.klef.soa.sdp.entity.User;
import com.klef.soa.sdp.repository.UserRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTest
{
    @Autowired
    private UserRepository repository;

    private User createUser()
    {
        String unique = UUID.randomUUID().toString();

        User user = User.builder()
                .name("JUnit Test User")
                .email("junit" + unique + "@test.com")
                .password("test123")
                .contact("9" + String.format("%09d",
                        Math.abs(unique.hashCode() % 1000000000)))
                .role(Role.USER)
                .build();

        return user;
    }

    @Test
    void testSaveUser()
    {
        User user = createUser();

        User savedUser = repository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals(user.getEmail(), savedUser.getEmail());

        System.out.println("User Saved: " + savedUser.getEmail());
    }

    @Test
    void testFindUserById()
    {
        User savedUser = repository.save(createUser());

        Optional<User> user =
                repository.findById(savedUser.getId());

        assertTrue(user.isPresent());
        assertEquals(savedUser.getId(), user.get().getId());

        System.out.println("User ID: " + user.get().getId());
    }

    @Test
    void testFindUserByEmail()
    {
        User savedUser = repository.save(createUser());

        Optional<User> user =
                repository.findByEmail(savedUser.getEmail());

        assertTrue(user.isPresent());
        assertEquals(savedUser.getEmail(), user.get().getEmail());

        System.out.println("Email: " + user.get().getEmail());
    }

    @Test
    void testFindAllUsers()
    {
        User savedUser = repository.save(createUser());

        List<User> users = repository.findAll();

        assertNotNull(users);
        assertFalse(users.isEmpty());
        assertTrue(users.stream().anyMatch(
                u -> u.getId().equals(savedUser.getId())));

        System.out.println("Total Users: " + users.size());
    }

    @Test
    void testDatabaseConnection()
    {
        long count = repository.count();

        assertTrue(count >= 0);

        System.out.println("Database Connected Successfully");
        System.out.println("Total Users: " + count);
    }

    @Test
    void testUserRole()
    {
        User savedUser = repository.save(createUser());

        Optional<User> user =
                repository.findById(savedUser.getId());

        assertTrue(user.isPresent());
        assertEquals(Role.USER, user.get().getRole());

        System.out.println("Role: " + user.get().getRole());
    }
}
