package com.javatpoint.microservice.springjavaprogram.Cloning;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.crypto.encrypt.BytesEncryptor;

import java.io.*;
import java.util.Arrays;

public class ArraysCloning {
    public static void main(String args[]) throws IOException, ClassNotFoundException {
        int[] a = {1,2,3,4,5};
        int[] b = a.clone();
        int[] c = Arrays.copyOf(a,5); // can exceed size , fill with 0
        int[] d = Arrays.copyOfRange(a,1,4);
        int[] e = new int[5];
        // Shallow copy by default coppies references, deep copy if plain values ( independent copy)
        System.arraycopy(a,0,e,0,5);
        System.out.println("a : "+Arrays.toString(a));
        System.out.println("b : "+Arrays.toString(b));
        System.out.println("c : "+Arrays.toString(c));
        System.out.println("d : "+Arrays.toString(d));
        System.out.println("e : "+Arrays.toString(e));
        // shallow copy : clone
        int[][] arr = {{1,2,3,4},{5,6,7,8}};
        int[][] brr = arr.clone();
        brr[0][0] = 29;
        System.out.println("arr[0][0] :"+arr[0][0]);
        // deep Copy : manual method
        int[][] crr = new int[arr.length][];
        for(int i = 0; i < arr.length; i++){
            crr[i] = arr[i].clone();
            crr[i][0]=10;
        }
        System.out.println("arr :"+Arrays.deepToString(arr));
        System.out.println("brr :"+Arrays.deepToString(brr));
        System.out.println("crr :"+Arrays.deepToString(crr));
         // deep copy : Streams
        //int[][] drr = Arrays.stream(arr).map(row -> row.clone()).toArray(size -> new int[size][]);
        int[][] drr = Arrays.stream(arr).map(int[]::clone).toArray(int[][]::new);
        //for(int i = 0; i < drr.length; i++)
        System.out.println("drr :"+Arrays.deepToString(drr));
        // deep copy : serialization
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(arr);
        ByteArrayInputStream  bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        int[][] err = (int[][]) ois.readObject();
        System.out.println("err :"+Arrays.deepToString(err));
        // deep copy : JSON Serialization
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(arr);
        int[][] frr = objectMapper.readValue(json,int[][].class);
        System.out.println("frr : "+Arrays.deepToString(frr));
        // deep copy : copy constructor
    }
}
