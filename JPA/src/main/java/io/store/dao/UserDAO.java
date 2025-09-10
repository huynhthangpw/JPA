package io.store.dao;

import io.store.model.User;

public interface UserDAO {

	User login(String username, String password);
}
