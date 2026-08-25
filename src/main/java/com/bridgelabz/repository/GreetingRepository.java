package com.bridgelabz.repository;


import com.bridgelabz.controller.GreetingController;
import com.bridgelabz.model.Greeting;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GreetingRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int createGreeting(Greeting greeting) {
        String sql = "INSERT INTO greeting(user_name,message) VALUES(?,?)";
        return jdbcTemplate.update(sql, greeting.getUser_name(), greeting.getMessage());

    }

    public Greeting getGreetingById(int id) {
        String sql = "SELECT id,user_name,message,created_date FROM greeting WHERE id=?";
        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    Greeting greeting = new Greeting();

                    greeting.setId(rs.getInt("id"));
                    greeting.setUser_name(
                            rs.getString("user_name")
                    );
                    greeting.setMessage(
                            rs.getString("message")
                    );

                    if (rs.getTimestamp("created_date") != null) {
                        greeting.setCreated_date(
                                rs.getTimestamp("created_date")
                                        .toLocalDateTime()
                        );
                    }

                    return greeting;
                },
                id
        );


    }

    public List<Greeting> getAllGreetings() {
        String sql =
                "SELECT id, user_name, message, created_date " +
                        "FROM greeting";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Greeting greeting = new Greeting();

                    greeting.setId(rs.getInt("id"));
                    greeting.setUser_name(
                            rs.getString("user_name")
                    );
                    greeting.setMessage(
                            rs.getString("message")
                    );

                    if (rs.getTimestamp("created_date") != null) {
                        greeting.setCreated_date(
                                rs.getTimestamp("created_date")
                                        .toLocalDateTime()
                        );
                    }

                    return greeting;
                }
        );
    }

    public int updateGreeting(int id, Greeting greeting) {
        String sql = "UPDATE greeting SET user_name=?,message=?,WHERE id=?;";
        return jdbcTemplate.update(sql, greeting.getUser_name(), greeting.getMessage(), id);
    }

    public int deleteGreeting(int id) {
        String sql = "DELETE FROM greeting WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }

    public List<Greeting> searchGreetings(String name) {

        String sql =
                "SELECT id, user_name, message, created_date " +
                        "FROM greeting " +
                        "WHERE user_name ILIKE ?";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Greeting greeting = new Greeting();

                    greeting.setId(rs.getInt("id"));
                    greeting.setUser_name(
                            rs.getString("user_name")
                    );
                    greeting.setMessage(
                            rs.getString("message")
                    );

                    if (rs.getTimestamp("created_date") != null) {
                        greeting.setCreated_date(
                                rs.getTimestamp("created_date")
                                        .toLocalDateTime()
                        );
                    }

                    return greeting;
                },
                "%" + name + "%");

    }
    public List<Greeting> getUserGreetings(String name) {

        String sql =
                "SELECT id, user_name, message, created_date " +
                        "FROM greeting " +
                        "WHERE user_name = ?";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Greeting greeting = new Greeting();

                    greeting.setId(rs.getInt("id"));
                    greeting.setUser_name(
                            rs.getString("user_name")
                    );
                    greeting.setMessage(
                            rs.getString("message")
                    );

                    if (rs.getTimestamp("created_date") != null) {
                        greeting.setCreated_date(
                                rs.getTimestamp("created_date")
                                        .toLocalDateTime()
                        );
                    }

                    return greeting;
                },
                name
        );
    }
}
