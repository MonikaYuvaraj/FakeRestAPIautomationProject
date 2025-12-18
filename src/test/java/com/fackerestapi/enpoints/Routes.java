package com.fackerestapi.enpoints;

import com.fackerestapi.utils.ConfigReader;

public class Routes {

    public static String baseURL = ConfigReader.getProperty("baseURL");

    // User Module Endpoints
    public static String getAllUsers() {
        return baseURL + ConfigReader.getProperty("getUsersList");
    }

    public static String getUserById(int id) {
        return baseURL + ConfigReader.getProperty("getUser").replace("{id}", String.valueOf(id));
    }

    public static String createUser() {
        return baseURL + ConfigReader.getProperty("postUser");
    }

    public static String updateUser(int id) {
        return baseURL + ConfigReader.getProperty("updateUser").replace("{id}", String.valueOf(id));
    }

    public static String deleteUser(int id) {
        return baseURL + ConfigReader.getProperty("deleteUser").replace("{id}", String.valueOf(id));
    }

    // CoverPhoto Endpoints can be added the same way...
}
