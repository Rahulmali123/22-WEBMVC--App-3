package in.ashokit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestControllerCombination 
{
	
	@GetMapping("/rest")
	public String greetMsg() 
	{
		String msgTxt="Combination of Respose+@Controller To RestController .....!!!";
		
		//  no view file direct to return response
		return msgTxt;
	}
	
}

