package org.example;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 4, 3, 3, 1};
        //Task1
        Integer[] result1 = filter(numbers, x -> x * 2);

        for (Integer num : result1) {
            System.out.println(num);
        }
        System.out.println("Hello world!");
        //Task2
        Map<Integer, Integer> result2 = countElements(numbers);
        for (Integer i: result2.keySet()) {
            System.out.println(i+": "+result2.get(i));
        }
    }


    public static <T> T[] filter(T[] array, Filter<T> filter) {
        T[] result = array.clone();

        for (int i = 0; i < array.length; i++) {
            result[i] = filter.apply(array[i]);
        }

        return result;
    }


    public static <T> Map<T, Integer> countElements(T[] array) {
        Map<T, Integer> map = new HashMap<>();

        for (T element : array) {
            map.put(element, map.getOrDefault(element, 0) + 1);
        }

        return map;
    }
}