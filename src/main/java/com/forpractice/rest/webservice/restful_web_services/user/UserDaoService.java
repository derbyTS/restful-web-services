package com.forpractice.rest.webservice.restful_web_services.user;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UserDaoService {

    private static int userCount = 0;
    private static List<User> users = new ArrayList<>();
    static {
        users.add(new User(++userCount, "Der", LocalDate.now().minusYears(32)));
        users.add(new User(++userCount, "Derb", LocalDate.now().minusYears(33)));
        users.add(new User(++userCount, "Derby", LocalDate.now().minusYears(34)));
    }

    public List<User> findAll(){
        return users;
    }

    public User findOne(int id){
        Predicate<? super User> predicate = user -> user.getId().equals(id);
//        return users.stream().filter(predicate).findFirst().get();
        return users.stream().filter(predicate).findFirst().orElse(null);
    }

    public User save(User user){
        user.setId(++userCount);
        users.add(user);
        return user;
    }

}
