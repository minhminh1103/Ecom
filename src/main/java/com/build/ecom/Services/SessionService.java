package com.build.ecom.Services;

import com.build.ecom.Models.User;

public class SessionService {

    private static User currentUser;

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void logout() {
        currentUser = null;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static boolean isAdmin() {
        return currentUser != null && "ADMIN".equals(currentUser.getRole());
    }

    public static boolean isSeller() {
        return currentUser != null && "SELLER".equals(currentUser.getRole());
    }

    public static boolean isBidder() {
        return currentUser != null && "BIDDER".equals(currentUser.getRole());
    }
}
