package com.bansal.main;

import com.bansal.bindings.Student;
import com.google.gson.Gson;

public class Main {

	public static void main(String[] args) {
		Main main = new Main();
		String json=main.convertJavaObjToJson();
		System.out.println(json);
		Student convertJsonToJavaObj = main.convertJsonToJavaObj(json);
		System.out.println(convertJsonToJavaObj);
	}

	public Student convertJsonToJavaObj(String json) {
		Gson g = new Gson();
		Student fromJson = g.fromJson(json, Student.class);
		return fromJson;
	}
	
	public String convertJavaObjToJson() {
		Student s = new Student();
		s.setId(100);
		s.setName("divyanshu");
		s.setMarks(100.00f);
		
		Gson g = new Gson();
		String s1=g.toJson(s);
		//System.out.println(g);
		return s1;
	}
}
