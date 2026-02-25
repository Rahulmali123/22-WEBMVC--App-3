package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class ResponsePlusController 
{
	@GetMapping("/plus")
	public String greetMsg() 
	{
		String msgTxt="Combination of Respose+@Controller.....!!!";
		
		//  no view file direct to return response
		return msgTxt;
	}
}
