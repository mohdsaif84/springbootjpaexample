package com.jpa.test;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.jpa.test.dao.UserRepository;
import com.jpa.test.entities.User;


@SpringBootApplication
public class BootjpaexampleApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(BootjpaexampleApplication.class, args);
		
		UserRepository userRepository = context.getBean(UserRepository.class);
		
		//Create object of User
		//User user1 = new User();
		//user1.setName("Aman");
		//user1.setCity("Lucknow");
		//user1.setStatus("Python Programmer");

		//User user2 = new User();
		//user2.setName("Faijan");
		//user2.setCity("Delhi");
		//user2.setStatus("Java Programmer");
		
		//saving single user
		//User resultUser = userRepository.save(user2);
		//List<User> users = List.of(user1,user2);
		//Iterable<User> result = userRepository.saveAll(users);
		
		//result.forEach(user->{
			//System.out.println(user);
		//});
		
		//System.out.println("Done");
		
		//update the user of id 2
		//Optional<User> optional = userRepository.findById(2);
		//User user = optional.get();
		//user.setName("Aman khan");
		//User result1 = userRepository.save(user);
		//System.out.println(result1);
		
		//how to get the data
		//findById(id)- return Optional Containing your data
		
		//Deleting the user element
		//userRepository.deleteById(1);
		//System.out.println("deleted");
		
		//Iterable<User> allusers = userRepository.findAll();
		//allusers.forEach(user->System.out.println(user));
		//userRepository.deleteAll(allusers);	
		
		//List<User> users = userRepository.findByNameAndCity("Aman khan","Lucknow");
		//users.forEach(e->System.out.println(e));
		
		List<User> allsUser = userRepository.getAllUser();
		allsUser.forEach(x->{
			System.out.println(x);
		});
		System.out.println("_______________________________________________");
		
		List<User> userByName = userRepository.getUserByName("Faijan","Delhi");
		userByName.forEach(y->{
			System.out.println(y);
		});
		 System.out.println("_______________________________________________");
		 userRepository.getUsers().forEach(z->System.out.println(z));
	}
}
