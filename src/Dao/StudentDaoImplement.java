package Dao;

import Helper.DBconnect;
import Helper.QueryBuilder;
import model.Student;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StudentDaoImplement implements StudentDao {

    @Override
    public boolean createStudent(String name, int age) {
        HashMap<String, String> std = new HashMap<>();
        std.put("name", name);
        std.put("age", String.valueOf(age));

        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder.setTable("student").insert(std).getQuery();
        int affectedRows = 0;
        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            affectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
        }
        return affectedRows > 0;
    }

    @Override
    public Student getStudentById(int id) {
        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder
                .setTable("student")
                .select()
                .where("id", "=", String.valueOf(id))
                .getQuery();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                        rs.getString("name"),
                        rs.getInt("id"),
                        rs.getInt("age")
                );
            }
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean updateStudent(int id, String name, int age) {
        HashMap<String, String> std = new HashMap<>();
        std.put("name", name);
        std.put("age", String.valueOf(age));

        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder
                .setTable("student")
                .update(std)
                .where("id", "=", String.valueOf(id))
                .getQuery();

        int affectedRows = 0;
        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            affectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
        }
        return affectedRows > 0;
    }

    @Override
    public boolean deleteStudent(int id) {
        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder
                .setTable("student")
                .delete()
                .where("id", "=", String.valueOf(id))
                .getQuery();

        int affectedRows = 0;
        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            affectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Query Error: " + e.getMessage());
        }
        return affectedRows > 0;
    }

    @Override
    public List<Student> getAllStudent() {
        List<Student> students = new ArrayList<>();
        QueryBuilder queryBuilder = new QueryBuilder();
        String sql = queryBuilder
                .setTable("student")
                .select()
                .getQuery();

        try {
            PreparedStatement ps = DBconnect.getDBConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                students.add(new Student(
                        rs.getString("name"),
                        rs.getInt("id"),
                        rs.getInt("age")
                ));
            }
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
        return students;
    }
}
