package ru.korneev.crud.servismpl;

import ru.korneev.crud.models.User;

import java.util.List;

public interface UserServisMpl {
    List<User> index();

    User show(int id);

    void save(User user);

    void update(int id, User updatedUser);

    void delete(int id);
}
