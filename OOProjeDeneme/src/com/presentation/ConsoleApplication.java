package com.presentation;

import com.application.ApplicationContext;
import com.domain.exception.DomainException;
import com.presentation.menu.MainMenu;
import com.presentation.util.ConsoleUI;

public final class ConsoleApplication {

	public static void main(String[] args) {
		ApplicationContext context = new ApplicationContext();
		MainMenu menu = new MainMenu(context);
		ConsoleUI.printStartupBanner();
		while(true) {
			try {
				if(!menu.show()) {
					ConsoleUI.printGoodbye();
					break;
				}
			}catch(DomainException ex) {
				ConsoleUI.printError(ex.getMessage());
			}
			catch(Exception ex) {
				ConsoleUI.printError("Unexpected error: "+ex.getMessage());
			}
		}
		
	}
}
