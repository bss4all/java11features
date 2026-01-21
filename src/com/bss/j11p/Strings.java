package com.bss.j11p;

public class Strings {

	public static void main(String[] args) {
		String str = "  Hello Java 11  ";
		System.out.println(str.isBlank());              // false
		System.out.println(str.strip());                // "Hello Java 11"
		System.out.println(str.stripLeading());         // "Hello Java 11  "
		System.out.println(str.stripTrailing());        // "  Hello Java 11"
		System.out.println("Hello Java11 World ".repeat(5));           // "JavaJavaJava"
		String paragraph = """
				Hello Java11 World
				Java11 is LTS
				""";
		System.out.println(paragraph.lines().count());
		System.out.println("Line1\nLine2\nLine3".lines().count()); // 3
	}

}
