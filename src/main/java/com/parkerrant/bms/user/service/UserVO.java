package com.parkerrant.bms.user.service;

public class UserVO {
	private String user_cd;
	private String user_id;
	private String user_pw;
	private String user_name;
	private String user_pnum;
	private String user_cnum;
	private String duty_cd;
	private String team_cd;

	public String getUser_cd() {
		return user_cd;
	}

	public void setUser_cd(String user_cd) {
		this.user_cd = user_cd;
	}

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getUser_pw() {
		return user_pw;
	}

	public void setUser_pw(String user_pw) {
		this.user_pw = user_pw;
	}

	public String getUser_name() {
		return user_name;
	}

	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}

	public String getUser_pnum() {
		return user_pnum;
	}

	public void setUser_pnum(String user_pnum) {
		this.user_pnum = user_pnum;
	}

	public String getUser_cnum() {
		return user_cnum;
	}

	public void setUser_cnum(String user_cnum) {
		this.user_cnum = user_cnum;
	}

	public String getDuty_cd() {
		return duty_cd;
	}

	public void setDuty_cd(String duty_cd) {
		this.duty_cd = duty_cd;
	}

	public String getTeam_cd() {
		return team_cd;
	}

	public void setTeam_cd(String team_cd) {
		this.team_cd = team_cd;
	}

	@Override
	public String toString() {
		return "UserVO [user_cd=" + user_cd + ", user_id=" + user_id
				+ ", user_pw=" + user_pw + ", user_name=" + user_name
				+ ", user_pnum=" + user_pnum + ", user_cnum=" + user_cnum
				+ ", duty_cd=" + duty_cd + ", team_cd=" + team_cd + "]";
	}
}