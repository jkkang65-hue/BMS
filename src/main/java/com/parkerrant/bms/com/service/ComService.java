package com.parkerrant.bms.com.service;

import java.util.List;

public interface ComService {
	public void addCom(ComVO vo);
	public void setCom(ComVO vo);
	public void deleteCom(ComVO vo);
	public List<ComVO> getComList(ComVO vo);
}
