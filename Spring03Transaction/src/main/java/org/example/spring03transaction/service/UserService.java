package org.example.spring03transaction.service;

public interface UserService {
    public void checkout(String username, String bookName, Integer amount);
}
