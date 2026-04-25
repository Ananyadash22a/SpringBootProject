package demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeacherController {
	@GetMapping("/welcome")
	public String welcome() {
		int i = 1 / 0;
		return "Welcome";
	}
}
