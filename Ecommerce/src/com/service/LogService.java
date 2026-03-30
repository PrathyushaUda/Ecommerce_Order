package com.service;

import java.time.LocalDateTime;

public class LogService {
	 public void log(String message) {
	        System.out.println("[" + LocalDateTime.now() + "] " + message);
	    }
}
