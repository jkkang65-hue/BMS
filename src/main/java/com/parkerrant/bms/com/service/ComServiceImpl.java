package com.parkerrant.bms.com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parkerrant.bms.com.dao.ComDAO;

@Service("comService")
public class ComServiceImpl implements ComService{
	
	@Autowired
	ComDAO comDAO;

	@Override
	public void addCom(ComVO vo) {
		// TODO Auto-generated method stub
		
		comDAO.addCom(vo);
	}

	@Override
	public void setCom(ComVO vo) {
		// TODO Auto-generated method stub
		
		comDAO.setCom(vo);
	}

	@Override
	public void deleteCom(ComVO vo) {
		// TODO Auto-generated method stub
		
		comDAO.deleteCom(vo);
	}

	@Override
	public List<ComVO> getComList(ComVO vo) {
		// TODO Auto-generated method stub
		
		return (List<ComVO>)comDAO.getComList(vo);
	}

	
	
}
