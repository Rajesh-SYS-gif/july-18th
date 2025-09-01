package collection;

import java.util.*;
import java.util.Map.Entry;

import string.string;

public class collection  {
	public static void main(String[] args) {
		Map<String,Integer> map= new LinkedHashMap<String,Integer>();
		map.put(null, null);
		map.put(null, 4555);
		System.out.println(map);
		
		Set<String> keySet = map.keySet();
		System.out.println(keySet);
		
		Collection<Integer> values = map.values();
		System.out.println(values);
		
		Set<Entry<String, Integer>> entrySet = map.entrySet();
		for(Entry<String, Integer> e:entrySet)
		{
			System.out.println(e);
		}
		
		
	}}


	 