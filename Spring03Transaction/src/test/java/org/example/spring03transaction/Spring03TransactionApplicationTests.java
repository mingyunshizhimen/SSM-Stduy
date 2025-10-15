package org.example.spring03transaction;

import org.example.spring03transaction.DAO.AccountDAO;
import org.example.spring03transaction.DAO.BookDao;
import org.example.spring03transaction.Entity.Book;
import org.example.spring03transaction.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootTest
class Spring03TransactionApplicationTests {
	@Autowired
DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	BookDao bookDao;
	@Autowired
	AccountDAO accountDAO;
	@Autowired
	UserService userService;
	@Test
	void contextLoads() throws SQLException {
		Connection connection = dataSource.getConnection();
		System.out.println(connection);
	}
	@Test
	void getBookById() {
		Book bookById = bookDao.getBookById(1);
		System.out.println(bookById);
	}
	@Test
	void addBook() {
		Book book = new Book();
		book.setBookName("西游记");
		book.setPrice(new BigDecimal("19.9"));
		book.setStock(100);
		bookDao.addBook(book);
	}
	@Test
	void updatebookStockById(){
		bookDao.updatebookStockById(1,10);
	}
	@Test
	void deleteBookById() {
		bookDao.deletebookById(7);
	}
	@Test
	void updateByUsername(){
		accountDAO.updateBalanceByUsername("zhangsan",new BigDecimal("10"));
	}
	@Test
	void testcheckout(){
		userService.checkout("zhangsan","剑指offer",3);
	}
}
