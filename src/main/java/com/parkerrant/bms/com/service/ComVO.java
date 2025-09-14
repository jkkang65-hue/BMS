package com.parkerrant.bms.com.service;

public class ComVO {
	private String com_cd;
	private String com_name;
	private int com_order_startDate;
	private int com_order_endDate;
	
	public String getCom_cd() {
		return com_cd;
	}
	public void setCom_cd(String com_cd) {
		this.com_cd = com_cd;
	}
	public String getCom_name() {
		return com_name;
	}
	public void setCom_name(String com_name) {
		this.com_name = com_name;
	}
	public int getCom_order_startDate() {
		return com_order_startDate;
	}
	public void setCom_order_startDate(int com_order_startDate) {
		this.com_order_startDate = com_order_startDate;
	}
	public int getCom_order_endDate() {
		return com_order_endDate;
	}
	public void setCom_order_endDate(int com_order_endDate) {
		this.com_order_endDate = com_order_endDate;
	}
	@Override
	public String toString() {
		return "ComVO [com_cd=" + com_cd + ", com_name=" + com_name
				+ ", com_order_startDate=" + com_order_startDate
				+ ", com_order_endDate=" + com_order_endDate + "]";
	}
}
