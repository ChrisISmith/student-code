package com.techelevator.controller;

import com.techelevator.dao.JdbcUserDao;
import com.techelevator.dao.UserDao;
import com.techelevator.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/users")
@RestController
public class UserController {




        private UserDao userDao;

        public UserController(UserDao userDao) {
            this.userDao = userDao;
        }


        @GetMapping()
        public List<User> getUsers(){
            return userDao.getUsers();
        }

        @PostMapping()
        @ResponseStatus(HttpStatus.CREATED)
        public User createUser(@RequestBody User user) {
            return userDao.createUser(user);
        }

        @GetMapping("/{username}")
        public User getUserByUsername(String username) {
            return userDao.getUserByUsername(username);
        }

    @GetMapping("/{id}")
    public User getUserById(int userId) {
        return userDao.getUserById(userId);
    }
}
