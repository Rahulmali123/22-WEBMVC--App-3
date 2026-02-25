package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import in.ashokit.bindings.Book;

@Controller
public class BookController {

	
	@GetMapping("/book")
	public String getBookData(Model model)
	{
		// setting data to binding obj
		Book book=new Book(101, "Spring", 450.00);
		
		// adding data to model obj to send to UI
		model.addAttribute("book",book);
		
		// return view name
		return"book";
	}
}
