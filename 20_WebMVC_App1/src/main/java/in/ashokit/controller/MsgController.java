package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/msg")
public class MsgController {
	
	@GetMapping("/belong")
	@ResponseBody
	public String getMsg() {
		return "I belongs to Agra";
	}

	@GetMapping("/hello")
	public ModelAndView getGreeting() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", "Hello Divyanshu");
	    mav.addObject("name", "Divyanshu");
		mav.setViewName("greeting");
		return mav;
	}
	
	@GetMapping("/greet")
	public String getGreetMsg(Model model) {
		String msgTxt="Good morning";
		model.addAttribute("msg", msgTxt);
		return "index";
	}
	
//	@GetMapping("/greet")
//	public ModelAndView getGreetMsg() {
//		ModelAndView mav = new ModelAndView();
//		mav.addObject("msg", "Good morning");
//		mav.setViewName("index");
//		return mav;
//	}
	
	@GetMapping("/welcome")
	public ModelAndView getWelcomeMsg() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", "Welcome Spring Web mcv I developed first application");
		mav.setViewName("index");
		return mav;
	}
}
