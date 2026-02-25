package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WishController 
{
	@GetMapping("/wish")
	@ResponseBody
	public String greetMsg() 
	{
		String msgTxt="All the best.....!!!";
		
		//  no view file direct to return response
		return msgTxt;
	}
}
