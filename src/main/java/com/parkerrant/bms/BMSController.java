package com.parkerrant.bms;

import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.parkerrant.bms.com.service.ComService;
import com.parkerrant.bms.com.service.ComVO;
//import com.parkerrant.bms.team.service.TeamService;
import com.parkerrant.bms.user.service.UserService;
import com.parkerrant.bms.user.service.UserVO;

@Controller
public class BMSController {

	private static final Logger logger = LoggerFactory
			.getLogger(BMSController.class);

	@Autowired
	private UserService userService;
	@Autowired
	private ComService comService;
//	@Autowired
//	private TeamService teamService;
	
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String home(Locale locale, Model model) {
		logger.info("Welcome home! The client locale is {}.", locale);

		Date date = new Date();
		DateFormat dateFormat = DateFormat.getDateTimeInstance(DateFormat.LONG,
				DateFormat.LONG, locale);

		String formattedDate = dateFormat.format(date);

		model.addAttribute("serverTime", formattedDate);

		return "home";
	}
	
	@RequestMapping(value = "/getComList")
	public String getComList(ComVO vo, Model model){
		List<ComVO> comList = comService.getComList(vo);
		model.addAttribute(comList);
		
		return "comList";
	}
	
	@RequestMapping(value = "/main")
	public String goMain(Model model, HttpSession session){
		
		return "main";
	}
	
	@RequestMapping(value = "/goLogin")
	public String goLogin(UserVO vo, Model model, HttpSession session) {
		
		System.out.println("Debug> ####");	
		
		userService.isUser(vo);

		
		return "main";
	}
}
