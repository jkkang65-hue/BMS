package com.parkerrant.bms.com.dao;

import java.util.List;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.parkerrant.bms.com.service.ComVO;

@Repository
public class ComDAO extends SqlSessionDaoSupport {
	public List<ComVO> getComList(ComVO vo) {
		return getSqlSession().selectList("ComMapper.getComList");
	}
	public void addCom(ComVO vo){
		getSqlSession().insert("ComMapper.addCom");
	}
	public void setCom(ComVO vo){
		getSqlSession().update("ComMapper.setCom");
	}
	public void deleteCom(ComVO vo){
		getSqlSession().selectList("ComMapper.deleteCom");
	}
}