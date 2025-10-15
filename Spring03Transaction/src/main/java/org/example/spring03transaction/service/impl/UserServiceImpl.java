package org.example.spring03transaction.service.impl;

import org.example.spring03transaction.DAO.AccountDAO;
import org.example.spring03transaction.DAO.BookDao;
import org.example.spring03transaction.Entity.Book;
import org.example.spring03transaction.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    BookDao bookDao;
    @Autowired
    private AccountDAO accountDAO;

    @Override
    public void checkout(String username, String bookName, Integer amount) {
        //查询图书信息
        Book bookname = bookDao.getBookBybookName(bookName);
        BigDecimal price = bookname.getPrice();
        //计算扣减额度
        BigDecimal totalPrice=new BigDecimal(amount).multiply(price);
        //扣减余额
        accountDAO.updateBalanceByUsername(username,totalPrice);
        //扣减库存
        bookDao.updatebookStockById(bookname.getId(),amount);
    }
}
