package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class DemoController {

	@GetMapping("/{name}/greet")
	public String greetMsg(@PathVariable("name") String name) {
		return name+", This is greet-1 demo controller";
	}
	
	@GetMapping("/demo")
	public String getDemoMsg(@RequestParam("name") String name,@RequestParam("cost") Double cost) {
		return name+", This is demo controller"+cost;
	}
}
