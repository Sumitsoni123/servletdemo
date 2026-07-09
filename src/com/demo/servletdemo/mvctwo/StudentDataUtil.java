package com.demo.servletdemo.mvctwo;

import java.util.ArrayList;
import java.util.List;

public class StudentDataUtil {
	
	public static List<Student> getStudents() {
		
		List<Student> lst = new ArrayList<>();
		
		lst.add(new Student("sumit", "soni", "sumit@gmail.com"));
		lst.add(new Student("ranu", "soni", "ranu@gmail.com"));
		lst.add(new Student("ramesh", "soni", "ramesh@gmail.com"));
		
		return lst;
	}
}
