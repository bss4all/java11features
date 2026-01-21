package com.bss.j11p;

import java.util.List;
import java.util.function.BiFunction;

public class VarVariableInLambda {

	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> add = (var x, var y) -> x + y;
		System.out.println(add.apply(5, 5)); // 8

		List<String> list = List.of("ABC", "BCD", "CDE");
        list.stream()
            .map((var x) -> x.toLowerCase())
            .forEach(System.out::println);
	}

}
