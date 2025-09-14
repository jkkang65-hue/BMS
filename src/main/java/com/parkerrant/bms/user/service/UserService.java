package com.parkerrant.bms.user.service;

import java.util.List;

import com.parkerrant.bms.user.dao.UserDAO;

public interface UserService {
	public List<UserVO> getUserList(UserVO vo);
	public UserDAO isUser(UserVO vo);
	public void addUser(UserVO vo);
	public void setUSer(UserVO vo);
	public void deleteUser(UserVO vo);
}