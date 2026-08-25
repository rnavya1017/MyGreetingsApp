package com.bridgelabz.model;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;

public class Greeting {
    private int id;
    private String user_name;
    private String message;
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime created_date;

    public Greeting()
    {

    }

    public Greeting(String user_name, String message, LocalDateTime created_date) {
        this.user_name = user_name;
        this.message = message;
        this.created_date = created_date;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreated_date() {
        return created_date;
    }

    public void setCreated_date(LocalDateTime created_date) {
        this.created_date = created_date;
    }

    @Override
    public String toString() {
        return "Greeting{" +
                "id=" + id +
                ", user_name='" + user_name + '\'' +
                ", message='" + message + '\'' +
                ", created_date=" + created_date +
                '}';
    }
}
