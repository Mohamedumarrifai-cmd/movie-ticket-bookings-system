package controller;

import model.User;
import model.UserDB;

public class AuthController {
    private UserDB userDAO;

    public AuthController() {
        userDAO = new UserDB();
    }

    public boolean login(String email, String password) {
        try {
            User user = userDAO.getUserByEmail(email);
            return user != null && user.getPassword().equals(password);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User getLoggedInUser(String email) {
        return userDAO.getUserByEmail(email);
    }

    public boolean register(String name, String email, String password, String phone) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        return userDAO.registerUser(user);
    }
}