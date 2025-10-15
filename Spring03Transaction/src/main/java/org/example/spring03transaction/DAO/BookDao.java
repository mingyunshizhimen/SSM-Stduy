package org.example.spring03transaction.DAO;

import org.example.spring03transaction.Entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class BookDao {
    @Autowired
    JdbcTemplate jdbcTemplate;

    public Book getBookById(int id) {
        //定义sql语句
        String sql = "SELECT * FROM book WHERE id =?";
        //执行查询sql
        Book book = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Book.class), id);
        return book;
    }
    public Book getBookBybookName(String bookName) {
        //定义sql语句
        String sql = "SELECT * FROM book WHERE bookName =?";
        //执行查询sql
        Book book = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Book.class), bookName);
        return book;
    }
    public int addBook(Book book) {
        String sql="insert into book(bookName,price,stock)values(?,?,?)";
        int update=jdbcTemplate.update(sql,book.getBookName(),book.getPrice(),book.getStock());
        return update;
    }
    public void updatebookStockById(Integer id,Integer num){
        String sql ="update book set stock=stock-? where id=?";
        jdbcTemplate.update(sql,num,id);
    }
    public void deletebookById(Integer id){
        String sql="delete from book where id=?";
        jdbcTemplate.update(sql,id);
    }

}

