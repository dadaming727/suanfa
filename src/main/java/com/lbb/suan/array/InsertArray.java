package com.lbb.suan.array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.lang.String.join;

/**
 * 数组元素插入
 * */
public class InsertArray {


    public static void main(String[] args) {
        int[] ints = {1, 2, 3, 4, 5, 6};
        InsertArray demo = new InsertArray();
        int[] result = demo.insertArray(ints, 3, 9);
        String resultString = Arrays
                .stream(result)
                .boxed()
                .flatMap(a -> IntStream.of(a).boxed())
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        System.out.println(resultString);
    }


    /**
     * 往数组里面指定位置插入元素
     * */
    public int[] insertArray(int[] array, int index, int number) {
        if(array == null || array.length == 0) {
            throw new RuntimeException("数组为空");
        }

        int[] newArray = Arrays.copyOf(array, array.length + 1);

        for (int i = newArray.length-1; i > index ; i--) {
            newArray[i] = newArray[i-1];
        }
        newArray[index] = number;
        return newArray;
    }

}
