package com.parkerrant.bms.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parkerrant.bms.user.dao.UserDAO;

@Service("userService")
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserDAO userDAO;

	@Override
	public List<UserVO> getUserList(UserVO vo) {
		
		return userDAO.getUserList(vo);
	}

	@Override
	public UserDAO isUser(UserVO vo) {
		
		return userDAO.isUser(vo); 
	}

	@Override
	public void addUser(UserVO vo) {
		
		userDAO.addUser(vo);
	}

	@Override
	public void setUSer(UserVO vo) {
		
		userDAO.setUSer(vo);
	}

	@Override
	public void deleteUser(UserVO vo) {
		
		userDAO.deleteUser(vo);
	}
}