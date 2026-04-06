package in.finance.service;

import in.finance.entities.User;

public interface AuthService {
	
	public String register(User user);
	
	public String login(String username, String password);
}
