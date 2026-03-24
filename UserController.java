package controller;

import model.User;
import model.UserDB;
import java.util.regex.Pattern;

public class UserController {
    private UserDB userDAO;

    public UserController() {
        userDAO = new UserDB();
    }

    public boolean validateRegistration(String name, String email, String password, String phone) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        if (!isValidEmail(email)) {
            return false;
        }

        if (password == null || password.length() < 6) {
            return false;
        }

        if (!isValidPhone(phone)) {
            return false;
        }

        return true;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(emailRegex, email);
    }

    private boolean isValidPhone(String phone) {
        String phoneRegex = "^[0-9]{10}$";
        return Pattern.matches(phoneRegex, phone);
    }

    public User getUserProfile(int userId) {
        return userDAO.getUserById(userId);
    }
}