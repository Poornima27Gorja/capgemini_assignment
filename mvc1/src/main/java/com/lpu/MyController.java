package com.lpu;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller //take req send response to ds then client (Browser)
public class MyController {
	
	
	@RequestMapping("/wel")
		public String takeReqWel() {
			return "welcome";
		}
	
	@RequestMapping("/song")
	public String takeReqSong() {
		return "Song";
	}
	
	@RequestMapping("/hi")
	public String takeReqHii() {
		return "page.jsp";
	}
	
	@RequestMapping("/login")
	public String takeReqLogin() {
		return "login";
	}
	
	
	
	@RequestMapping("logout")
	public String takeReqLogout() {
		return "logout.jsp";
	}
	
	@RequestMapping("/data")
	public String sendData(Model model) {
		model.addAttribute("name", "poori");
		model.addAttribute("phone" , 1234567890);
		return "display";
	};
	
	@RequestMapping("/mv")
	public ModelAndView sendData2(ModelAndView mv) {
		mv.addObject("name", "pallavi" );
		mv.addObject("phone" ,720708920);
		mv.setViewName("display");
		return mv;
	}
	
	@RequestMapping("/reg")
	public ModelAndView register( 
			@RequestParam(value = "name") String name,
			@RequestParam(value = "phone")String phone,
			@RequestParam(value="address")String address) {
		
		ModelAndView mv = new ModelAndView();
		mv.addObject("name", name);
		mv.addObject("phone", phone);
		mv.addObject("address", address);
		mv.setViewName("display");
		return mv;	
	}
	
	@RequestMapping("/reg2")
	public  ModelAndView register2(@ModelAttribute Student s) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("name" , s.getName());
		mv.addObject("phone", s.getPhone());
		mv.addObject("address" , s.getAddress());
		mv.setViewName("display.jsp");
		return mv;
	}
}
