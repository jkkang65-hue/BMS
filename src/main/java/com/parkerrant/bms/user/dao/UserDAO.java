package com.parkerrant.bms.user.dao;

import java.util.List;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.parkerrant.bms.user.service.UserVO;

@Repository
public class UserDAO extends SqlSessionDaoSupport{
	
	public List<UserVO> getUserList(UserVO vo) {
		return getSqlSession().selectList("UserMapper.getUserList");
	}
	
	public UserDAO isUser(UserVO vo){
		return getSqlSession().selectOne("UserMapper.isUser");
	}
	
	public void addUser(UserVO vo){
		getSqlSession().insert("UserMapper.addUser");
	}
	
	public void setUSer(UserVO vo){
		getSqlSession().update("UserMapper.setUser");
	}
	
	public void deleteUser(UserVO vo){
		getSqlSession().selectList("UserMapper.deleteUser");
	}
}
