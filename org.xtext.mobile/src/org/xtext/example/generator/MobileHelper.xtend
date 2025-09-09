package org.xtext.example.generator

class MobileHelper {
	
	
	def String generateOclKotlin(String appName) {
		'''
		package com.example.«appName»; // Place in the relevant package directory of your application.
		
		
		/******************************
		* Copyright (c) 2003--2022 Kevin Lano
		* This program and the accompanying materials are made available under the
		* terms of the Eclipse Public License 2.0 which is available at
		* http://www.eclipse.org/legal/epl-2.0
		*
		* SPDX-License-Identifier: EPL-2.0
		* *****************************/
		/* OCL library for Java version 8+ */
		
		
		import android.util.Log;
		import java.util.Date;
		import java.util.List;
		import java.util.ArrayList;
		import java.util.Map;
		import java.util.HashMap;
		import java.util.Set;
		import java.util.TreeSet;
		import java.util.HashSet;
		import java.util.Collection;
		import java.util.Collections;
		import java.util.function.Predicate;
		import java.util.function.Function;
		
		 @FunctionalInterface
		 interface Evaluation<S,T> {
		      T evaluate(S s);
		 }
		
		class OclMaplet<K,T>
		{ K key;
		  T value;
		
		  OclMaplet(K k, T v)
		  { key = k;
		    value = v;
		  }
		}
		
		  public class Ocl
		  { public static long getTime()
		    { Date d = new Date();
		      return d.getTime();
		    }
		
		    public static void displayString(String s)
		    { Log.i("Ocl", s); }
		
		    public static void displayint(int i)
		    { Log.i("Ocl", "" + i); }
		
		    public static void displaylong(long i)
		    { Log.i("Ocl", "" + i); }
		
		    public static void displayboolean(boolean b)
		    { Log.i("Ocl", "" + b); }
		
		    public static void displaydouble(double d)
		    { Log.i("Ocl", "" + d); }
		
		    public static void displaySequence(List s)
		    { Log.i("Ocl", s.toString()); }
		
		    public static void displaySet(Set s)
		    { Log.i("Ocl", s.toString()); }
		
		    public static void displayMap(Map s)
		    {Log.i("Ocl", s.toString()); }
		
		    public static void displayOclProcess(OclProcess s)
		    { Log.i("Ocl", s.actualThread.toString()); }
		
		    public static void displayOclType(OclType s)
		    { Log.i("Ocl", s.actualMetatype.toString()); }
		
		
		    public static <T> HashSet<T> selectSet(Set<T> s, Predicate<T> f)
		    { HashSet<T> result = new HashSet<T>();
		      for (T x : s)
		      { if (f.test(x))
		        { result.add(x); }
		      }
		      return result;
		    }
		
		    public static <T> HashSet<T> rejectSet(Set<T> s, Predicate<T> f)
		    { HashSet<T> result = new HashSet<T>();
		      for (T x : s)
		      { if (f.test(x))     { 
		    	//catch
		    }
		        else
				{ result.add(x); }
		      }
		      return result;
		    }
		
		    public static <S,T> HashSet<T> collectSet(Set<S> s, Function<S,T> f)
		    { HashSet<T> result = new HashSet<T>();
		      for (S x : s)
		      { result.add(f.apply(x)); }
		      return result;
		    }
		
		    public static <T> ArrayList<T> selectSequence(ArrayList<T> s, Predicate<T> f)
		    { ArrayList<T> result = new ArrayList<T>();
		      for (int i = 0; i < s.size(); i++)
		      { T x = (T) s.get(i);
		        if (f.test(x))
		        { result.add(x); }
		      }
		      return result;
		    }
		
		    public static <T> ArrayList<T> rejectSequence(ArrayList<T> s, Predicate<T> f)
		    { ArrayList<T> result = new ArrayList<T>();
		      for (int i = 0; i < s.size(); i++)
		      { T x = (T) s.get(i);
		        if (f.test(x))     { 
		    	//catch
		    }
		        else
		        { result.add(x); }
		      }
		      return result;
		    }
		
		    public static <S,T> ArrayList<T> collectSequence(List<S> s, Function<S,T> f)
		    { ArrayList<T> result = new ArrayList<T>();
		      for (int i = 0; i < s.size(); i++)
		      { S x = (S) s.get(i);
		        result.add(f.apply(x));
		      }
		      return result;
		    }
		
		    public static <T> boolean forAll(Collection<T> s, Predicate<T> f)
		    { boolean result = true;
		      for (T x : s)
		      { if (f.test(x))     { 
		    	//catch
		    }
		        else
		        { return false; }
		      }
		      return result;
		    }
		
		    public static <T> boolean exists(Collection<T> s, Predicate<T> f)
		    { boolean result = false;
		      for (T x : s)
		      { if (f.test(x))
		        { return true; }
		      }
		      return result;
		    }
		
		    public static <T> boolean exists1(Collection<T> s, Predicate<T> f)
		    { boolean found = false;
		      for (T x : s)
		      { if (f.test(x))
		        { if (found)
		          { return false; }
		          found = true;
		        }
		      }
		      return found;
		    }
		
		    public static <T> T any(Collection<T> s, Predicate<T> f)
		    { for (T x : s)
		      { if (f.test(x))
		        { return x; }
		      }
		      return null;
		    }
		
		    public static <S,T> HashSet<T> unionAll(Collection<S> s, Function<S,Collection<T>> f)
		    { HashSet<T> result = new HashSet<T>();
		      for (S x : s)
		      { result.addAll(f.apply(x)); }
		      return result;
		    }
		
		    public static <S,T> ArrayList<T> concatenateAll(List<S> s, Function<S,List<T>> f)
		    { ArrayList<T> result = new ArrayList<T>();
		      for (int i = 0; i < s.size(); i++)
		      { S x = (S) s.get(i);
		        result.addAll(f.apply(x));
		      }
		      return result;
		    }
		
		    public static <S,T> HashSet<T> intersectAllSet(Collection<S> s, Function<S,Set<T>> f)
		    { HashSet<T> result = new HashSet<T>();
		      if (s.size() == 0) { return result; }
		      S s1 = Ocl.any(s);
		      result.addAll(f.apply(s1));
		      for (S x : s)
		      { result.retainAll(f.apply(x)); }
		      return result;
		    }
		
		    public static <S,T> ArrayList<T> intersectAllSequence(Collection<S> s, Function<S,List<T>> f)
		    { ArrayList<T> result = new ArrayList<T>();
		      if (s.size() == 0) { return result; }
		      S s1 = Ocl.any(s);
		      result.addAll(f.apply(s1));
		      for (S x : s)
		      { result.retainAll(f.apply(x)); }
		      return result;
		    }
		
		    public static <T> HashSet<T> initialiseSet(T ... args)
		    { HashSet<T> result = new HashSet<T>();
		      for (int i = 0; i < args.length; i++)
		      { result.add(args[i]); }
		      return result;
		    }
		
		    public static <T> ArrayList<T> initialiseSequence(T ... args)
		    { ArrayList<T> result = new ArrayList<T>();
		      for (int i = 0; i < args.length; i++)
		      { result.add(args[i]); }
		      return result;
		    }
		
		    public static <K,T> HashMap<K,T> initialiseMap(OclMaplet ... args)
		    { HashMap<K,T> result = new HashMap<K,T>();
		      for (int i = 0; i < args.length; i++)
		      { OclMaplet<K,T> x = (OclMaplet<K,T>) args[i];
		        result.put(x.key, x.value);
		      }
		      return result;
		    }
		
			public static <T> HashSet<T> copySet(Collection<T> s)
		     { HashSet<T> result = new HashSet<T>();
		       result.addAll(s);
		       return result;
		     }
		
		    public static <T> TreeSet<T> copySortedSet(Collection<T> s)
		    { TreeSet<T> result = new TreeSet<T>();
		      result.addAll(s);
		      return result;
		    }
		
			public static <T> ArrayList<T> copySequence(Collection<T> s)
			{ ArrayList<T> result = new ArrayList<T>();
		      result.addAll(s);
			  return result;
			}
		
			public static <K,T> HashMap<K,T> copyMap(Map<K,T> s)
			{ HashMap<K,T> result = new HashMap<K,T>();
		      result.putAll(s);
			  return result;
			}
		
		    public static <T extends Comparable> T min(Collection<T> s)
		    { ArrayList<T> slist = new ArrayList<T>();
		      slist.addAll(s);
		      T result = slist.get(0);
		      for (int i = 1; i < slist.size(); i++)
		      { T val = slist.get(i);
		        if (val.compareTo(result) < 0)
		        { result = val; }
		      }
		      return result;
		    }
		
		    public static <T extends Comparable> T max(Collection<T> s)
		    { ArrayList<T> slist = new ArrayList<T>();
		      slist.addAll(s);
		      T result = slist.get(0);
		      for (int i = 1; i < slist.size(); i++)
		      { T val = slist.get(i);
		        if (0 < val.compareTo(result))
		        { result = val; }
		      }
		      return result;
		    }
		
		    public static long gcd(long xx, long yy)
		    { long x = Math.abs(xx);
		      long y = Math.abs(yy);
		      while (x != 0 && y != 0)
		      { long z = y;
		        y = x % y;
		        x = z;
		      }
		
		      if (y == 0)
		      { return x; }
		
		      if (x == 0)
		      { return y; }
		
		      return 0;
		    }
		
		
		
		    public static <T> HashSet<T> addSet(HashSet<T> s, T x)
		    { if (x != null) { s.add(x); }
		      return s;
		    }
		
		    public static HashSet<Integer> addSet(HashSet<Integer> s, int x)
		    { s.add(new Integer(x));
		      return s;
		    }
		
		    public static HashSet<Double> addSet(HashSet<Double> s, double x)
		    { s.add(new Double(x));
		      return s;
		    }
		
		    public static HashSet<Long> addSet(HashSet<Long> s, long x)
		    { s.add(new Long(x));
		      return s;
		    }
		
		    public static HashSet<Boolean> addSet(HashSet<Boolean> s, boolean x)
		    { s.add(new Boolean(x));
		      return s;
		    }
		
		    public static <T> ArrayList<T> addSequence(ArrayList<T> s, T x)
		    { if (x != null) { s.add(x); }
		      return s;
		    }
		
		    public static ArrayList<Integer> addSequence(ArrayList<Integer> s, int x)
		    { s.add(new Integer(x));
		      return s;
		    }
		
		    public static ArrayList<Double> addSequence(ArrayList<Double> s, double x)
		    { s.add(new Double(x));
		      return s;
		    }
		
		    public static ArrayList<Long> addSequence(ArrayList<Long> s, long x)
		    { s.add(new Long(x));
		      return s;
		    }
		
		    public static ArrayList<Boolean> addSequence(ArrayList<Boolean> s, boolean x)
		    { s.add(new Boolean(x));
		      return s;
		    }
		
		    public static <T> HashSet<T> excludingSet(Set<T> s, T x)
		    { HashSet<T> result = new HashSet<T>();
		      result.addAll(s);
		      HashSet<T> rem = new HashSet<T>();
		      rem.add(x);
		      result.removeAll(rem);
		      return result;
		    }
		
		    public static <T> ArrayList<T> excludingSequence(List<T> s, T x)
		    { ArrayList<T> result = new ArrayList<T>();
		      result.addAll(s);
		      HashSet<T> rem = new HashSet<T>();
		      rem.add(x);
		      result.removeAll(rem);
		      return result;
		    }
		
		    public static <T> ArrayList<T> asSequence(Collection<T> c)
		    { ArrayList<T> res = new ArrayList<T>();
		      res.addAll(c);
		      return res;
		    }
		
		    public static <T> ArrayList<T> asOrderedSet(Collection<T> c)
		    { ArrayList<T> res = new ArrayList<T>();
		      for (T x : c)
		      { if (res.contains(x))     { 
		    	//catch
		    }
		        else
		        { res.add(x); }
		      }
		      return res;
		    }
		
		    public static <T> HashSet<T> asSet(Collection<T> c)
		    { HashSet<T> res = new HashSet<T>();
		      res.addAll(c);
		      return res;
		    }
		
		    public static <T> ArrayList<T> asBag(Collection<T> c)
		    { ArrayList<T> res = new ArrayList<T>();
		      res.addAll(c);
		      Collections.shuffle(res);
		      return res;
		    }
		
		
		  public static <T> HashSet<T> union(HashSet<T> a, Collection<T> b)
		  { HashSet<T> res = new HashSet<T>();
		    res.addAll(a); res.addAll(b);
		    return res;
		  }
		
		  public static <T> TreeSet<T> union(TreeSet<T> a, Collection<T> b)
		  { TreeSet<T> res = new TreeSet<T>();
		    res.addAll(a); res.addAll(b);
		    return res;
		  }
		
		  public static <T> ArrayList<T> union(ArrayList<T> a, Collection<T> b)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(a); res.addAll(b);
		    return res;
		  }
		
		
		  public static <T> HashSet<T> subtract(HashSet<T> a, Collection<T> b)
		  { HashSet<T> res = new HashSet<T>();
		    res.addAll(a);
		    res.removeAll(b);
		    return res;
		  }
		
		  public static <T> TreeSet<T> subtract(TreeSet<T> a, Collection<T> b)
		  { TreeSet<T> res = new TreeSet<T>();
		    res.addAll(a);
		    res.removeAll(b);
		    return res;
		  }
		
		  public static <T> ArrayList<T> subtract(ArrayList<T> a, Collection<T> b)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(a);
		    res.removeAll(b);
		    return res;
		  }
		
		  public static String subtract(String a, String b)
		  { String res = "";
		    for (int i = 0; i < a.length(); i++)
		    { if (b.indexOf(a.charAt(i)) < 0)
		      { res = res + a.charAt(i); }
		    }
		    return res;
		  }
		
		
		
		  public static <T> HashSet<T> intersection(HashSet<T> a, Collection<T> b)
		  { HashSet<T> res = new HashSet<T>();
		    res.addAll(a);
		    res.retainAll(b);
		    return res;
		  }
		
		  public static <T> TreeSet<T> intersection(TreeSet<T> a, Collection<T> b)
		  { TreeSet<T> res = new TreeSet<T>();
		    res.addAll(a);
		    res.retainAll(b);
		    return res;
		  }
		
		  public static <T> ArrayList<T> intersection(ArrayList<T> a, Collection<T> b)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(a);
		    res.retainAll(b);
		    return res;
		  }
		
		
		
		  public static <T> Set<T> symmetricDifference(Collection<T> a, Collection<T> b)
		  { Set<T> res = new HashSet<T>();
		    for (T x : a)
		    { if (b.contains(x))     { 
		    	//catch
		    }
		      else { res.add(x); }
		    }
		    for (T y : b)
		    { if (a.contains(y))     { 
		    	//catch
		    }
		      else { res.add(y); }
		    }
		    return res;
		  }
		
		
		
		  public static <T> boolean isUnique(Collection<T> evals)
		  { HashSet<T> vals = new HashSet<T>();
		    for (T ob : evals)
		    { if (vals.contains(ob)) { return false; }
		      vals.add(ob);
		    }
		    return true;
		  }
		
		
		  public static int sumint(Collection<Integer> a)
		  { int sum = 0;
		    for (Integer x : a)
		    { if (x != null)
		      { sum += x.intValue(); }
		    }
		    return sum;
		  }
		
		  public static double sumdouble(Collection<Double> a)
		  { double sum = 0.0;
		    for (Double x : a)
		    { if (x != null)
		      { sum += x.doubleValue(); }
		    }
		    return sum;
		  }
		
		  public static long sumlong(Collection<Long> a)
		  { long sum = 0;
		    for (Long x : a)
		    { if (x != null)
		      { sum += x.longValue(); }
		    }
		    return sum;
		  }
		
		  public static String sumString(Collection<String> a)
		  { String sum = "";
		    for (String x : a)
		    { sum = sum + x; }
		    return sum;
		  }
		
		
		
		  public static int prdint(Collection<Integer> a)
		  { int prd = 1;
		    for (Integer x : a)
		    { if (x != null) { prd *= x.intValue(); }
		    }
		    return prd;
		  }
		
		  public static double prddouble(Collection<Double> a)
		  { double prd = 1;
		    for (Double x : a)
		    { if (x != null) { prd *= x.doubleValue(); }
		    }
		    return prd;
		  }
		
		  public static long prdlong(Collection<Long> a)
		  { long prd = 1;
		    for (Long x : a)
		    { if (x != null) { prd *= x.longValue(); }
		    }
		    return prd;
		  }
		
		
		
		  public static <T> ArrayList<T> concatenate(Collection<T> a, Collection<T> b)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(a);
		    res.addAll(b);
		    return res;
		  }
		
		  public static <T> ArrayList<T> reverse(Collection<T> a)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(a);
		    Collections.reverse(res);
		    return res;
		  }
		
		  public static String reverse(String a)
		  { String res = "";
		    for (int i = a.length() - 1; i >= 0; i--)
		    { res = res + a.charAt(i); }
		    return res;
		  }
		
		  public static <T> ArrayList<T> front(List<T> a)
		  { ArrayList<T> res = new ArrayList<T>();
		    for (int i = 0; i < a.size() - 1; i++)
		    { res.add(a.get(i)); }
		    return res;
		  }
		
		
		  public static <T> ArrayList<T> tail(List<T> a)
		  { ArrayList<T> res = new ArrayList<T>();
		    for (int i = 1; i < a.size(); i++)
		    { res.add(a.get(i)); }
		    return res;
		  }
		
		
		  public static <T extends Comparable> ArrayList<T> sort(Collection<T> a)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(a);
		    Collections.sort(res);
		    return res;
		  }
		
		  public static <T> ArrayList<T> sortedBy(final ArrayList<T> a, ArrayList<? extends Comparable> f)
		  { int i = a.size()-1;
		    Map<T,Comparable> fMap = new HashMap<T,Comparable>();
		    for (int j = 0; j < a.size(); j++)
		    { fMap.put(a.get(j), (Comparable) f.get(j)); }
		    return mergeSort(a,fMap,0,i);
		  }
		
		  static <T> ArrayList<T> mergeSort(final ArrayList<T> a, Map<T,Comparable> f, int ind1, int ind2)
		  { ArrayList<T> res = new ArrayList<T>();
		    if (ind1 > ind2)
		    { return res; }
		    if (ind1 == ind2)
		    { res.add(a.get(ind1));
		      return res;
		    }
		    if (ind2 == ind1 + 1)
		    { Comparable e1 = (Comparable) f.get(a.get(ind1));
		      Comparable e2 = (Comparable) f.get(a.get(ind2));
		      if (e1.compareTo(e2) < 0) // e1 < e2
		      { res.add(a.get(ind1)); res.add(a.get(ind2)); return res; }
		      else
		      { res.add(a.get(ind2)); res.add(a.get(ind1)); return res; }
		    }
		    int mid = (ind1 + ind2)/2;
		    ArrayList<T> a1;
		    ArrayList<T> a2;
		    if (mid == ind1)
		    { a1 = new ArrayList<T>();
		      a1.add(a.get(ind1));
		      a2 = mergeSort(a,f,mid+1,ind2);
		    }
		    else
		    { a1 = mergeSort(a,f,ind1,mid-1);
		      a2 = mergeSort(a,f,mid,ind2);
		    }
		    int i = 0;
		    int j = 0;
		    while (i < a1.size() && j < a2.size())
		    { Comparable e1 = (Comparable) f.get(a1.get(i));
		      Comparable e2 = (Comparable) f.get(a2.get(j));
		      if (e1.compareTo(e2) < 0) // e1 < e2
		      { res.add(a1.get(i));
		        i++; // get next e1
		      }
		      else
		      { res.add(a2.get(j));
		        j++;
		      }
		    }
		    if (i == a1.size())
		    { for (int k = j; k < a2.size(); k++)
		      { res.add(a2.get(k)); }
		    }
		    else
		    { for (int k = i; k < a1.size(); k++)
		      { res.add(a1.get(k)); }
		    }
		    return res;
		  }
		
		
		  public static ArrayList<Integer> integerSubrange(int i, double j)
		  { ArrayList<Integer> tmp = new ArrayList<Integer>();
		    for (int k = i; k <= j; k++)
		    { tmp.add(new Integer(k)); }
		    return tmp;
		  }
		
		  public static String subrange(String s, int i, int j)
		  { if (i > j)
		    { return ""; }
		    int lind = i;
		    if (i < 1)
		    { lind = 1; }
		    int uind = j;
		    if (j > s.length())
		    { uind = s.length(); }
		    return s.substring(lind-1,uind);
		  }
		
		  public static <T> ArrayList<T> subrange(List<T> l, int i, int j)
		  { ArrayList<T> tmp = new ArrayList<T>();
		    for (int k = i-1; k < j; k++)
		    { tmp.add(l.get(k)); }
		    return tmp;
		  }
		
		  public static String subrange(String s, int i)
		  { if (i > s.length())
		    { return ""; }
		    int lind = i;
		    if (i < 1)
		    { lind = 1; }
		    return s.substring(lind-1);
		  }
		
		  public static <T> ArrayList<T> subrange(List<T> l, int i)
		  { ArrayList<T> tmp = new ArrayList<T>();
		    for (int k = i-1; k < l.size(); k++)
		    { tmp.add(l.get(k)); }
		    return tmp;
		  }
		
		
		
		  public static <T> ArrayList<T> prepend(List<T> l, T ob)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.add(ob);
		    res.addAll(l);
		    return res;
		  }
		
		
		  public static <T> ArrayList<T> append(List<T> l, T ob)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(l);
		    res.add(ob);
		    return res;
		  }
		
		  public static <T> ArrayList<T> includingSequence(List<T> l, T ob)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(l);
		    res.add(ob);
		    return res;
		  }
		
		  public static <T> HashSet<T> includingSet(Set<T> l, T ob)
		  { HashSet<T> res = new HashSet<T>();
		    res.addAll(l);
		    res.add(ob);
		    return res;
		  }
		
		  public static <T> int count(Collection<T> l, T obj)
		  { return Collections.frequency(l,obj); }
		
		  public static int count(String s, String x)
		  { int res = 0;
		    if ("".equals(s)) { return res; }
		    int ind = s.indexOf(x);
		    if (ind == -1) { return res; }
		    String ss = s.substring(ind+1,s.length());
		    res++;
		    while (ind >= 0)
		    { ind = ss.indexOf(x);
		      if (ind == -1 || ss.equals(""))
			  { return res; }
		      res++;
		      ss = ss.substring(ind+1,ss.length());
		    }
		    return res;
		  }
		
		
		
		  public static ArrayList<String> characters(String str)
		  { char[] chars = str.toCharArray();
		    ArrayList<String> res = new ArrayList<String>();
		    for (int i = 0; i < chars.length; i++)
		    { res.add("" + chars[i]); }
		    return res;
		  }
		
		
		
		    public static <T> T any(Collection<T> v)
		    { for (T o : v) { return o; }
		      return null;
		    }
		
		
		    public static <T> T first(Collection<T> v)
		    { for (T o : v) { return o; }
		      return null;
		    }
		
		
		    public static <T> T last(List<T> v)
		    { if (v.isEmpty()) { return null; }
		      return v.get(v.size() - 1);
		    }
		
		
		
		    public static <T> ArrayList<List<T>> subcollections(ArrayList<T> v)
		    { ArrayList<List<T>> res = new ArrayList<List<T>>();
		      if (v.isEmpty())
		      { res.add(new ArrayList<T>()); return res; }
		      if (v.size() == 1)
		      { res.add(new ArrayList<T>()); res.add(v); return res;
		       }
		      ArrayList<T> s = new ArrayList<T>();
		      T x = v.get(0);
		      s.addAll(v);
		      s.remove(0);
		      ArrayList<List<T>> scs = subcollections(s);
		      res.addAll(scs);
		      for (int i = 0; i < scs.size(); i++)
		      { ArrayList<T> sc = (ArrayList<T>) scs.get(i);
		        ArrayList<T> scc = new ArrayList<T>();
		        scc.add(x); scc.addAll(sc); res.add(scc);
		      }
		      return res;
		    }
		
		    public static <T> HashSet<Set<T>> subcollections(HashSet<T> v)
		    { HashSet<Set<T>> res = new HashSet<Set<T>>();
		      if (v.isEmpty()) { res.add(new HashSet<T>()); return res; }
		      if (v.size() == 1) { res.add(new HashSet<T>()); res.add(v); return res;
		       }
		      HashSet<T> s = new HashSet<T>();
		      T x = null; 
		      int i = 0;
		      for (T o : v)
		      { if (i == 0) { x = o; i++; }
		         else { s.add(o); }
		      }
		      HashSet<Set<T>> scs = subcollections(s);
		      res.addAll(scs);
		      for (Set<T> obj : scs)
		      { HashSet<T> sc = (HashSet<T>) obj;
		        HashSet<T> scc = new HashSet<T>();
		        scc.add(x); scc.addAll(sc); res.add(scc);
		      }
		      return res;
		    }
		
		
		  public static <T extends Comparable<T>> ArrayList<T> maximalElements(List<T> s, List<Comparable> v)
		  { ArrayList<T> res = new ArrayList<T>();
		    if (s.size() == 0) { return res; }
		    Comparable largest = v.get(0);
		    res.add(s.get(0));
		
		    for (int i = 1; i < s.size(); i++)
		    { Comparable next = v.get(i);
		      if (largest.compareTo(next) < 0)
		      { largest = next;
		        res.clear();
		        res.add(s.get(i));
		      }
		      else if (largest.compareTo(next) == 0)
		      { res.add(s.get(i)); }
		    }
		    return res;
		  }
		
		  public static <T> ArrayList<T> minimalElements(ArrayList<T> s, ArrayList<Comparable> v)
		  { ArrayList<T> res = new ArrayList<T>();
		    if (s.size() == 0) { return res; }
		    Comparable smallest = v.get(0);
		    res.add(s.get(0));
		
		    for (int i = 1; i < s.size(); i++)
		    { Comparable next = v.get(i);
		      if (next.compareTo(smallest) < 0)
		      { smallest = next;
		        res.clear();
		        res.add(s.get(i));
		      }
		      else if (smallest.compareTo(next) == 0)
		      { res.add(s.get(i)); }
		    }
		    return res;
		  }
		
		
		  public static <T> HashSet<T> intersectAll(Collection<Collection<T>> se)
		  { HashSet<T> res = new HashSet<T>();
		    if (se.size() == 0) { return res; }
		    res.addAll((Collection<T>) Ocl.any(se));
		    for (Collection<T> o : se)
		    { res.retainAll(o); }
		    return res;
		  }
		
		
		
		  public static <T> HashSet<T> unionAll(Collection<Collection<T>> se)
		  { HashSet<T> res = new HashSet<T>();
		    for (Collection<T> o : se)
		    { res.addAll(o); }
		    return res;
		  }
		
		    public static <T> ArrayList<T> concatenateAll(ArrayList<Collection<T>> a)
		    { ArrayList<T> res = new ArrayList<T>();
		      for (int i = 0; i < a.size(); i++)
		      { Collection<T> r = (Collection<T>) a.get(i);
		        res.addAll(r);
		      }
		      return res;
		    }
		
		
		
		  public static <T> ArrayList<T> insertAt(List<T> l, int ind, T ob)
		  { ArrayList<T> res = new ArrayList<T>();
		    for (int i = 0; i < ind-1 && i < l.size(); i++)
		    { res.add(l.get(i)); }
		    if (ind <= l.size() + 1) { res.add(ob); }
		    for (int i = ind-1; i < l.size(); i++)
		    { res.add(l.get(i)); }
		    return res;
		  }
		
		  public static <T> ArrayList<T> insertInto(List<T> l, int ind, List<T> obs)
		  { ArrayList<T> res = new ArrayList<T>();
		
		    if (ind <= 0)
		    { ind = 1; }
		    if (ind > l.size())
		    { ind = l.size()+1; }
		
		    for (int i = 0; i < ind-1 && i < l.size(); i++)
		    { res.add(l.get(i)); }
		
		    if (ind <= l.size() + 1)
		    { for (int j = 0; j < obs.size(); j++)
		      { res.add(obs.get(j)); }
		    }
		
		    for (int i = ind-1; i < l.size(); i++)
		    { res.add(l.get(i)); }
		
		    return res;
		  }
		
		  public static <T> ArrayList<T> removeAt(List<T> l, int ind)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(l);
		    if (ind <= res.size() && ind >= 1)
		    { res.remove(ind - 1); }
		    return res;
		  }
		
		  public static String removeAt(String ss, int ind)
		  { StringBuffer sb = new StringBuffer(ss);
		    if (ind <= ss.length() && ind >= 1)
		    { sb.deleteCharAt(ind - 1); }
		    return sb.toString();
		  }
		
		  public static <T> ArrayList<T> setAt(List<T> l, int ind, T val)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(l);
		    if (ind <= res.size() && ind >= 1)
		    { res.set(ind - 1,val); }
		    return res;
		  }
		
		  public static String setAt(String ss, int ind, String val)
		  { StringBuffer sb = new StringBuffer(ss);
		    if (ind <= ss.length() && ind >= 1 && val.length() > 0)
		    { sb.setCharAt(ind - 1, val.charAt(0)); }
		    return sb.toString();
		  }
		
		  public static <T> ArrayList<T> removeFirst(List<T> l, T obj)
		  { ArrayList<T> res = new ArrayList<T>();
		    res.addAll(l);
		    res.remove(obj);
		    return res;
		  }
		
		  public static String insertAt(String l, int ind, Object ob)
		  { String res = "";
		    for (int i = 0; i < ind-1 && i < l.length(); i++)
		    { res = res + l.charAt(i); }
		    if (ind <= l.length() + 1) { res = res + ob; }
		    for (int i = ind-1; i < l.length(); i++)
		    { res = res + l.charAt(i); }
		    return res;
		  }
		
		  public static String byte2char(int b)
		  { try { byte[] bb = {(byte) b};
		      return new String(bb); }
		    catch (Exception e)
		    { return ""; }
		  }
		
		  public static int char2byte(String s)
		  { if (s == null || s.length() == 0)
		    { return -1; }
		    return (int) s.charAt(0);
		  }
		
		
		 public static boolean isInteger(String str)
		 { try { Integer.parseInt(str); return true; }
		   catch (Exception e) { return false; }
		 }
		
		
		 public static boolean isReal(String str)
		  { try { double d = Double.parseDouble(str);
		          if (Double.isNaN(d)) { return false; }
		          return true; }
		    catch (Exception e) { return false; }
		  }
		
		
		 public static boolean isLong(String str)
		  { try
		    { Long.parseLong(str);
		      return true;
		    }
		    catch (Exception e)
		    { return false; }
		  }
		
		
		  public static boolean oclIsTypeOf(Object x, String e)
		  { try {
		      if (x.getClass() == Class.forName(e))
		      { return true; }
		      else
		      { return false; }
		    }
		    catch (Exception ex) { return false; }
		  }
		
		
		  public static String before(String s, String sep)
		  { if (sep.length() == 0)
		    { return s; }
		    int ind = s.indexOf(sep);
		    if (ind < 0)
		    { return s; }
		    return s.substring(0,ind);
		  }
		
		
		  public static String after(String s, String sep)
		  { int ind = s.indexOf(sep);
		    int seplength = sep.length();
		    if (ind < 0)
			{ return ""; }
		    if (seplength == 0)
			{ return ""; }
		    return s.substring(ind + seplength, s.length());
		  }
		
		  public static String replace(String str, String delim, String rep)
		  { String result = "";
		
		    String s = str + "";
		    int i = (s.indexOf(delim) + 1);
		    if (i == 0)
		    { return s; }
		
		    int sublength = delim.length();
		    if (sublength == 0)
		    { return s; }
		
		    while (i > 0)
		    {
		      result = result + Ocl.subrange(s,1,i - 1) + rep;
		      s = Ocl.subrange(s,i + delim.length(),s.length());
		      i = (s.indexOf(delim) + 1);
		    }
		    result = result + s;
		    return result;
		  }
		
		  public static ArrayList<String> split(String str, String delim)
		  { String[] splits = str.split(delim);
		
		    ArrayList<String> res = new ArrayList<String>();
		
		    for (int j = 0; j < splits.length; j++)
		    { if (splits[j].length() > 0)
		      { res.add(splits[j]); }
		    }
		    return res;
		  }
		
		  public static ArrayList<String> allMatches(String str, String regex)
		  { java.util.regex.Pattern patt = java.util.regex.Pattern.compile(regex);
		    java.util.regex.Matcher matcher = patt.matcher(str);
		    ArrayList<String> res = new ArrayList<String>();
		    while (matcher.find())
		    { res.add(matcher.group() + ""); }
		    return res;
		  }
		
		  public static String firstMatch(String str, String regex)
		  { java.util.regex.Pattern patt = java.util.regex.Pattern.compile(regex);
		    java.util.regex.Matcher matcher = patt.matcher(str);
		    String res = null;
		    if (matcher.find())
		    { res = matcher.group() + ""; }
		    return res;
		  }
		
		
		  public static String replaceAll(String str, String regex, String rep)
		  { java.util.regex.Pattern patt = java.util.regex.Pattern.compile(regex);
		    java.util.regex.Matcher matcher = patt.matcher(str);
		    return matcher.replaceAll(rep);
		  }
		
		  public static String replaceFirstMatch(String str, String regex, String rep)
		  { java.util.regex.Pattern patt = java.util.regex.Pattern.compile(regex);
		    java.util.regex.Matcher matcher = patt.matcher(str);
		    return matcher.replaceFirst(rep);
		  }
		
		
		  public static boolean hasMatch(String str, String regex)
		  { java.util.regex.Pattern patt = java.util.regex.Pattern.compile(regex);
		    java.util.regex.Matcher matcher = patt.matcher(str);
		    if (matcher.find())
		    { return true; }
		    return false;
		  }
		
		  public static boolean isMatch(String str, String regex)
		  { return str.matches(regex); }
		
		
		  public static <D,R> HashSet<D> mapKeys(Map<D,R> m)
		  { HashSet<D> res = new HashSet<D>();
		    Set<D> keys = m.keySet();
		
		    for (D key : keys)
		    { res.add(key); }
		
		    return res;
		  }
		
		  public static <D,R> HashMap<D,R> includingMap(Map<D,R> m, D src, R trg)
		  { HashMap<D,R> copy = new HashMap<D,R>();
		    copy.putAll(m);
		    copy.put(src,trg);
		    return copy;
		  }
		
		
		  public static <D,R> HashMap<D,R> excludeAllMap(Map<D,R> m1, Map m2)
		  { // m1 - m2
		    HashMap<D,R> res = new HashMap<D,R>();
		    Set<D> keys = m1.keySet();
		
		    for (D key : keys)
		    { if (m2.containsKey(key))
		          { 
		    	//catch
		    }
		      else
		      { res.put(key,m1.get(key));  }
		    }
		    return res;
		  }
		
		
		  public static <D,R> HashMap<D,R> excludingMapKey(Map<D,R> m, D k)
		  { // m - { k |-> m(k) }
		    HashMap<D,R> res = new HashMap<D,R>();
		    res.putAll(m);
		    res.remove(k);
		    return res;
		  }
		
		
		  public static <D,R> HashMap<D,R> excludingMapValue(Map<D,R> m, R v)
		  { // m - { k |-> v }
		    HashMap<D,R> res = new HashMap<D,R>();
		    Set<D> keys = m.keySet();
		
		    for (D key : keys)
		    { if (v.equals(m.get(key)))
		          { 
		    	//catch
		    }
		      else
		      { res.put(key,m.get(key));  }
		    }
		    return res;
		  }
		
		
		  public static <D,R> HashMap<D,R> unionMap(Map<D,R> m1, Map<D,R> m2)
		  { HashMap<D,R> res = new HashMap<D,R>();
		    res.putAll(m1);
		    res.putAll(m2);
		    return res;
		  }
		
		
		  public static <D,R> HashMap<D,R> intersectionMap(Map<D,R> m1, Map m2)
		  { HashMap<D,R> res = new HashMap<D,R>();
		    Set<D> keys = m1.keySet();
		
		    for (D key : keys)
		    { if (m2.containsKey(key) && m1.get(key) != null &&
		          m1.get(key).equals(m2.get(key)))
		      { res.put(key,m1.get(key));  }
		    }
		    return res;
		  }
		
		  public static <D,R> HashMap<D,R> restrictMap(Map<D,R> m1, Set<D> ks)
		  { HashMap<D,R> res = new HashMap<D,R>();
		    Set<D> keys = m1.keySet();
		
		    for (D key : keys)
		    { if (ks.contains(key))
		      { res.put(key,m1.get(key));  }
		    }
		    return res;
		  }
		
		  public static <D,R> HashMap<D,R> antirestrictMap(Map<D,R> m1, Set<D> ks)
		  { HashMap<D,R> res = new HashMap<D,R>();
		    Set<D> keys = m1.keySet();
		
		    for (D key : keys)
		    { if (ks.contains(key))     { 
		    	//catch
		    }
		      else
		      { res.put(key,m1.get(key));  }
		    }
		    return res;
		  }
		
		  public static <D,R> HashMap<D,R> selectMap(Map<D,R> m, Predicate<R> f)
		  { HashMap<D,R> result = new HashMap<D,R>();
		    Set<D> keys = m.keySet();
		    for (D k : keys)
		    { R value = m.get(k);
		      if (f.test(value))
		      { result.put(k,value); }
		    }
		    return result;
		  }
		
		  public static <D,R> HashMap<D,R> rejectMap(Map<D,R> m, Predicate<R> f)
		  { HashMap<D,R> result = new HashMap<D,R>();
		    Set<D> keys = m.keySet();
		    for (D k : keys)
		    { R value = m.get(k);
		      if (f.test(value)) {
		      	//value
		      }
		      else
		      { result.put(k,value); }
		    }
		    return result;
		  }
		
		   public static <R,T> HashMap<String,T> collectMap(HashMap<String,R> m, Function<R,T> f)
		    { HashMap<String,T> result = new HashMap<String,T>();
		      Set<String> keys = m.keySet();
		      for (String k : keys)
		      { R value = m.get(k);
		        result.put(k, f.apply(value));
		      }
		      return result;
		    }
		
		  public static <D,R> boolean existsMap(Map<D,R> m, Predicate<R> f)
		  { Set<D> keys = m.keySet();
		    for (D k : keys)
		    { R value = m.get(k);
		      if (f.test(value))
		      { return true; }
		    }
		    return false;
		  }
		
		  public static <D,R> boolean exists1Map(Map<D,R> m, Predicate<R> f)
		  { boolean found = false;
		    Set<D> keys = m.keySet();
		    for (D k : keys)
		    { R value = m.get(k);
		      if (f.test(value))
		      { if (found)
		        { return false; }
		        found = true;
		      }
		    }
		    return found;
		  }
		
		  public static <D,R> boolean forAllMap(Map<D,R> m, Predicate<R> f)
		  { Set<D> keys = m.keySet();
		    for (D k : keys)
		    { R value = m.get(k);
		      if (f.test(value))     { 
		    	//catch
		    }
		      else
		      { return false; }
		    }
		    return true;
		  }
		
		  public static <D,R> HashMap<D,R> addMap(HashMap<D,R> m, D key, R value)
		  { m.put(key,value);
		    return m;
		  }
		
		/* Operations for manipulating Ref(T) values, ie., pointers */
		
		  public static int[] newRefint(int x)
		  { int[] res = new int[1];
		    res[0] = x;
		    return res;
		  }
		
		  public static long[] newReflong(long x)
		  { long[] res = new long[1];
		    res[0] = x;
		    return res;
		  }
		
		  public static double[] newRefdouble(double x)
		  { double[] res = new double[1];
		    res[0] = x;
		    return res;
		  }
		
		  public static boolean[] newRefboolean(boolean x)
		  { boolean[] res = new boolean[1];
		    res[0] = x;
		    return res;
		  }
		
		  public static String[] newRefString(String x)
		  { String[] res = new String[1];
		    res[0] = x;
		    return res;
		  }
		
		  public static Object[] newRefObject(Object x)
		  { Object[] res = new Object[1];
		    res[0] = x;
		    return res;
		  }
		
		
		  public static <T> ArrayList<T> sequenceRange(T[] arr, int n)
		  { ArrayList<T> res = new ArrayList<T>();
		    for (int i = 0; i < n; i++)
		    { res.add(arr[i]); }
		    return res;
		  }
		
		  public static int sequenceCompare(List sq1, List sq2)
		  { int res = 0;
		    for (int i = 0; i < sq1.size() && i < sq2.size(); i++)
		    { Object elem1 = sq1.get(i);
		      if (((Comparable) elem1).compareTo(sq2.get(i)) < 0)
		      { return -1; }
		      else if (((Comparable) elem1).compareTo(sq2.get(i)) > 0)
		      { return 1; }
		    }
		
		    if (sq1.size() > sq2.size())
		    { return 1; }
		    if (sq2.size() > sq1.size())
		    { return -1; }
		    return res;
		  }
		
		
		 public static ArrayList<String> tokeniseCSV(String line)
		 { // Assumes the separator is a comma
		   StringBuffer buff = new StringBuffer();
		   int x = 0;
		   int len = line.length();
		   boolean instring = false;
		   ArrayList<String> res = new ArrayList<String>();
		   while (x < len)
		   { char chr = line.charAt(x);
		     x++;
		     if (chr == ',')
		     { if (instring) { buff.append(chr); }
		       else
		       { res.add(buff.toString().trim());
		         buff = new StringBuffer();
		       }
		     }
		     else if ('"' == chr)
		     { if (instring) { instring = false; }
		       else { instring = true; }
		     }
		     else
		     { buff.append(chr); }
		   }
		   res.add(buff.toString().trim());
		   return res;
		 }
		
		 public static ArrayList<String> parseCSVtable(String rows)
		 { StringBuffer buff = new StringBuffer();
		   int x = 0;
		   int len = rows.length();
«««		   boolean instring = false;
		   ArrayList<String> res = new ArrayList<String>();
		   while (x < len)
		   { char chr = rows.charAt(x);
		     x++;
		     if (chr == '\n')
		     { res.add(buff.toString().trim());
		       buff = new StringBuffer();
		     }
		     else
		     { buff.append(chr); }
		   }
		   res.add(buff.toString().trim());
		   return res;
		 }
		}
		'''
	}
	
	def String generateOclTypeKotlin(String appName) {
		'''
		package com.example.«appName»;
		
		import java.lang.reflect.Field;
		import java.lang.reflect.Method;
		import java.lang.reflect.Constructor;
		import java.util.Map;
		import java.util.HashMap;
		import java.util.ArrayList;
		
		class OclType {
		  static
		  { OclType.oclTypeIndex = new HashMap<String,OclType>();
		    OclType stringType = OclType.createByPKOclType("String");
		    stringType.actualMetatype = String.class;
		    OclType intType = OclType.createByPKOclType("int");
		    intType.actualMetatype = int.class;
		    OclType longType = OclType.createByPKOclType("long");
		    longType.actualMetatype = long.class;
		    OclType doubleType = OclType.createByPKOclType("double");
		    doubleType.actualMetatype = double.class;
		    OclType booleanType = OclType.createByPKOclType("boolean");
		    booleanType.actualMetatype = boolean.class;
		    OclType voidType = OclType.createByPKOclType("void");
		    voidType.actualMetatype = void.class;
		  }
		
		  public Class actualMetatype = null;
		
		  OclType()     { 
		    	//catch
		    }
		
		  OclType(String nme)
		  { name = nme;
		    OclType.createByPKOclType(nme);
		  }
		
		  OclType(Class c)
		  { this(c.getName());
		    actualMetatype = c;
		  }
		
		
		  static OclType createOclType()
		  { OclType result = new OclType();
		    return result;
		  }
		
		  String name = ""; /* primary */
		  static Map<String,OclType> oclTypeIndex;
		
		  static OclType createByPKOclType(String namex)
		  { OclType result = OclType.oclTypeIndex.get(namex);
		    if (result != null)
		    { return result; }
		    result = new OclType();
		    OclType.oclTypeIndex.put(namex,result);
		    result.name = namex;
		    return result; }
		
		  static void killOclType(String namex)
		  { OclType rem = oclTypeIndex.get(namex);
		    if (rem == null) { return; }
		    ArrayList<OclType> remd = new ArrayList<OclType>();
		    remd.add(rem);
		    oclTypeIndex.remove(namex);
		  }
		
		  ArrayList<OclAttribute> attributes = new ArrayList<OclAttribute>();
		  ArrayList<OclOperation> operations = new ArrayList<OclOperation>();
		  ArrayList<OclOperation> constructors = new ArrayList<OclOperation>();
		  ArrayList<OclType> innerClasses = new ArrayList<OclType>();
		  ArrayList<OclType> componentType = new ArrayList<OclType>();
		  ArrayList<OclType> superclasses = new ArrayList<OclType>();
		
		  public void setMetatype(Class cls)
		  { actualMetatype = cls; }
		
		  public String getName()
		  { return name; }
		
		
		  public ArrayList<OclType> getClasses()
		  { return innerClasses; }
		
		
		  public ArrayList<OclType> getDeclaredClasses()
		  {
		    ArrayList<OclType> result = new ArrayList<OclType>();
		    result = Ocl.subtract(innerClasses,Ocl.unionAll(Ocl.collectSequence(superclasses,(sc)->{return sc.getClasses();})));
		    return result;
		  }
		
		
		  public OclType getComponentType()
		  {
		    OclType result = null;
			if (!componentType.isEmpty())
		    {
		      result = Ocl.any(componentType);
		    }
		    return result;
		  }
		
		
		  public ArrayList<OclAttribute> getFields()
		  { if (actualMetatype != null)
		    { attributes.clear();
		      Field[] flds = actualMetatype.getFields();
		      for (int i = 0; i < flds.length; i++)
		      { OclAttribute att = new OclAttribute(flds[i].getName());
		        att.setType(new OclType(flds[i].getType()));
		        attributes.add(att);
		      }
		    }
		    return attributes;
		  }
		
		
		  public OclAttribute getDeclaredField(String s)
		  { attributes = getFields();
		    OclAttribute result = null;
		    result = Ocl.any(Ocl.selectSequence(attributes,(att)->{return att.name.equals(s);}));
		    return result;
		  }
		
		
		  public OclAttribute getField(String s)
		  { attributes = getFields();
		    OclAttribute result = null;
		    result = Ocl.any(Ocl.selectSequence(attributes,(att)->{return att.name.equals(s);}));
		    return result;
		  }
		
		
		  public ArrayList<OclAttribute> getDeclaredFields()
		  {
		    ArrayList<OclAttribute> result = new ArrayList<OclAttribute>();
		    if (actualMetatype != null)
		    { Field[] flds = actualMetatype.getDeclaredFields();
		      for (int i = 0; i < flds.length; i++)
		      { OclAttribute att = new OclAttribute(flds[i].getName());
		        att.setType(new OclType(flds[i].getType()));
		        result.add(att);
		      }
		    }
		    return result;
		  }
		
		
		  public ArrayList<OclOperation> getMethods()
		  { if (actualMetatype != null)
		    { operations.clear();
		      Method[] mets = actualMetatype.getMethods();
		      for (int i = 0; i < mets.length; i++)
		      { OclOperation op = new OclOperation(mets[i].getName());
		        if (mets[i].getReturnType() != null)
		        { op.setType(new OclType(mets[i].getReturnType())); }
		        operations.add(op);
		      }
		    }
		    return operations;
		  }
		
		
		  public ArrayList<OclOperation> getDeclaredMethods()
		  {
		    ArrayList<OclOperation> result = new ArrayList<OclOperation>();
		    if (actualMetatype != null)
		    { Method[] mets = actualMetatype.getDeclaredMethods();
		      for (int i = 0; i < mets.length; i++)
		      { OclOperation op = new OclOperation(mets[i].getName());
		        if (mets[i].getReturnType() != null)
		        { op.setType(new OclType(mets[i].getReturnType())); }
		        result.add(op);
		      }
		    }
		    return result;
		  }
		
		
		  public ArrayList<OclOperation> getConstructors()
		  {
		    ArrayList<OclOperation> result = new ArrayList<OclOperation>();
		    if (actualMetatype != null)
		    { Constructor[] mets = actualMetatype.getDeclaredConstructors();
		      for (int i = 0; i < mets.length; i++)
		      { OclOperation op = new OclOperation(mets[i].getName());
		        result.add(op);
		      }
		    }
		    return result;
		  }
		
		
		  public OclType getSuperclass()
		  { if (actualMetatype != null)
		    { Class superclass = actualMetatype.getSuperclass();
		      if (superclass != null)
		      { superclasses.clear();
		        superclasses.add(new OclType(superclass));
		      }
		    }
		    OclType result = null;
		    if (!superclasses.isEmpty())
		    { result = Ocl.any(superclasses); }
		    return result;
		  }
		
		}
		'''
	}
	
	def String generateOclProcessKotlin(String appName) {
		'''
		package com.example.«appName»;
		
		import java.util.*;
		import java.util.HashMap;
		import java.util.ArrayList;
		import java.util.Set;
		import java.util.concurrent.TimeUnit;
		
		
		class OclProcess
		{ static ArrayList<OclProcess> oclProcessAllInstances = new ArrayList<OclProcess>();
		
		  OclProcess() { oclProcessAllInstances.add(this); }
		
		  static OclProcess createOclProcess()
		  { 
		  	return new OclProcess();
		  }
		
		  String name = "";
		  int priority = 5;
		  Thread actualThread = null;
		  Object executes = null;
		  Process process = null;
		
		
		  public static OclProcess getRuntime()
		  { Runtime rt = Runtime.getRuntime();
		    OclProcess result = new OclProcess();
		    result.executes = rt;
		    return result;
		  }
		
		
		  public static void notify(Object obj)
		  { obj.notify(); }
		
		
		  public static void notifyAll(Object obj)
		  { obj.notifyAll(); }
		
		
		  public static void wait(Object obj, double t)
		  { try { obj.wait((long) t); }
		    catch (Exception e)     { 
		    	//catch
		    }
		  }
		
		  public int waitFor()
		  { if (process != null)
		    { try
		      { return process.waitFor(); }
		      catch (Exception e) { return -1; }
		    }
		    return 0;
		  }
		
		  public int waitFor(long t)
		  { if (process != null)
		    { try
		      { boolean res = process.waitFor(t, TimeUnit.MILLISECONDS);
		        if (res) { return 0; }
		        return -1;
		      }
		      catch (Exception e) { return -1; }
		    }
		    return 0;
		  }
		
		
		  public static OclProcess newOclProcess(Object obj, String s)
		  {
		    OclProcess p = null;
		    p = OclProcess.createOclProcess();
		    p.name = s;
		    p.priority = 5;
		    p.executes = obj;
		    if (obj instanceof Runnable)
		    { p.actualThread = new Thread((Runnable) obj); }
		    else
		    { try
		      { p.process = Runtime.getRuntime().exec(s); }
		      catch (Exception e)     { 
		    	//catch
		    }
		    }
		    return p;
		  }
		
		
		  public static int activeCount()
		  { return Thread.activeCount(); }
		
		
		  public static OclProcess currentThread()
		  { Thread curr = Thread.currentThread();
		    OclProcess result = new OclProcess();
		    result.actualThread = curr;
		    return result;
		  }
		
		
		  public static ArrayList<OclProcess> allActiveThreads()
		  { ArrayList<OclProcess> result = new ArrayList<OclProcess>();
		    Thread[] threads = new Thread[Thread.activeCount()];
		    Thread.enumerate(threads);
		    for (int i = 0; i < threads.length; i++)
		    { OclProcess pr = new OclProcess();
		      pr.actualThread = threads[i];
		      result.add(pr);
		    }
		    return result;
		  }
		
		
		  public static void sleep(long n)
		  { try { Thread.sleep(n); }
		    catch (Exception e)
		        { 
		    	//catch
		    }
		  }
		
		
		  public String getName()
		  { return name; }
		
		
		  public void setName(String nme)
		  {
		    name = nme;
		  }
		
		
		  public int getPriority()
		  { if (actualThread != null)
		    { priority = actualThread.getPriority(); }
		    return priority;
		  }
		
		
		  public void run()
		  { if (actualThread != null)
		    { actualThread.run(); }
		  }
		
		
		  public void start()
		  { if (actualThread != null)
		    { actualThread.run(); }
		  }
		
		
		  public boolean isAlive()
		  { if (actualThread != null)
		    { return actualThread.isAlive(); }
		    else if (process != null)
		    { return process.isAlive(); }
		    return false;
		  }
		
		
		  public boolean isDaemon()
		  { if (actualThread != null)
		    { return actualThread.isDaemon(); }
		    return false;
		  }
		
		
		  public void join(double ms)
		  { if (actualThread != null)
		    { try { actualThread.join((long) ms); }
		      catch (Exception e)     { 
		    	//catch
		    }
		    }
		  }
		
		
		  public void destroy()
		  { if (actualThread != null)
		    { actualThread.interrupt();
		      actualThread = null;
		    }
		    else if (process != null)
		    { process.destroyForcibly(); }
		  }
		
		
		  public void interrupt()
		  { if (actualThread != null)
		    { actualThread.interrupt(); }
		  }
		
		
		  public static String getEnvironmentProperty(String value)
		  { return System.getProperty(value); }
		
		
		  public static HashMap<String,String> getEnvironmentProperties()
		  { Properties props = System.getProperties();
		    Set<String> pnames = props.stringPropertyNames();
		    HashMap<String,String> result = new HashMap<String,String>();
		    for (String str : pnames)
		    { result.put(str,(String) props.get(str)); }
		    return result;
		  }
		
		
		  public static void exit(int n)
		  { System.exit(n); }
		
		}
		'''
		}
		
	def String generateOclOperationKotlin(String appName) {
		'''
		package com.example.«appName»;
		
		import java.util.ArrayList;
		
		class OclOperation
		{ OclOperation()     { 
		    	//catch
		    }
		
		  OclOperation(String nme)
		  { name = nme; }
		
		
		  String name = "";
		  OclType type = null;
		  ArrayList<OclAttribute> parameters = new ArrayList<OclAttribute>();
		
		  public String getName()
		  { return name; }
		
		  public void setType(OclType t)
		  { type = t; }
		
		  public OclType getType()
		  { return type; }
		
		
		  public OclType getReturnType()
		  { return type; }
		
		
		  public ArrayList<OclAttribute> getParameters()
		  { return parameters; }
		
		}
		
		'''
		}
	
	def String generateOclAttributeKotlin(String appName) {
		'''
		package com.example.«appName»;
		
		class OclAttribute {
		
		  OclAttribute()     { 
		    	//catch
		    }
		
		  OclAttribute(String nme)
		  { name = nme; }
		
		  static OclAttribute createOclAttribute()
		  { 
		  	return new OclAttribute();
		  }
		
		  public void setType(OclType t)
		  { type = t; }
		
		  String name = "";
		  OclType type = null;
		
		  public String getName()
		  { return name; }
		
		  public OclType getType()
		  { return type; }
		
		}
		
		
		'''
	}
	
	def String generateOclSwift() {
		'''
		//
		//  Ocl.swift
		//  cdoapp
		//
		//  Created by Kevin Lano on 07/09/2021.
		//
		
		import Foundation
		import Darwin
		
		func displayString(_ s: String)
		{ print(s) }
		
		func displayint(_ s: Int)
		{ print(String(s)) }
		
		func displaylong(_ s: Int64)
		{ print(String(s)) }
		
		func displaydouble(_ s: Double)
		{ print(String(s)) }
		
		func displayboolean(_ s: Bool)
		{ print(String(s)) }
		
		func displaySequence<T>(_ s: [T])
		{ print(String(describing: s)) }
		
		func displaySet<T>(_ s: Set<T>)
		{ print(String(describing: s)) }
		
		
		class Ocl
		{
		
		  static func includingSet<T>(s : Set<T>, x : T) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    result.formUnion(s)
		    result.insert(x)
		    return result
		  }
		
		  static func includingSequence<T>(s : [T], x : T) -> [T]
		  { var result : [T] = [T]()
		    result = result + s
		    result.append(x)
		    return result
		  }
		
		  static func copySet<T>(s : Set<T>) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    result.formUnion(s)
		    return result
		  }
		
		  static func copySequence<T>(s : [T]) -> [T]
		  { var result : [T] = [T]()
		    result = result + s
		    return result
		  }
		
		  static func prepend<T>(s : [T], x : T) -> [T]
		  { var result : [T] = [T]()
		    result = result + s
		    result.insert(x, at: 0)
		    return result
		  }
		
		  static func excludingSequence<T : Equatable>(s : [T], x : T) -> [T]
		  { var result : [T] = [T]()
		    for y in s
		    { if x == y {
		    	//value
		    }
		      else
		      { result.append(y) }
		    }
		    return result
		  }
		
		  static func excludingSequence<T : AnyObject>(s : [T], x : T) -> [T]
		  { var result : [T] = [T]()
		    for y in s
		    { if x === y {
		    	//value
		    }
		      else
		      { result.append(y) }
		    }
		    return result
		  }
		
		  static func sequenceSubtract<T : Equatable>(s1 : [T], s2 : [T]) -> [T]
		  { var result : [T] = [T]()
		    for y in s1
		    { if containsSequence(s: s2, x: y) {
		    	//value
		    }
		      else
		      { result.append(y) }
		    }
		    return result
		  }
		
		  static func sequenceSubtract<T : AnyObject>(s1 : [T], s2 : [T]) -> [T]
		  { var result : [T] = [T]()
		    for y in s1
		    { if containsSequence(s: s2, x: y) {
		    	//value
		    }
		      else
		      { result.append(y) }
		    }
		    return result
		  }
		
		  static func sequenceSubtract<T>(s1 : [T], s2 : Set<T>) -> [T]
		  { var result : [T] = [T]()
		    for y in s1
		    { if s2.contains(y) {
		    	//value
		    }
		      else
		      { result.append(y) }
		    }
		    return result
		  }
		
		  static func intersectionSequence<T : Equatable>(s1 : [T], s2 : [T]) -> [T]
		  { var result : [T] = [T]()
		    for y in s1
		    { if containsSequence(s: s2, x: y)
		      { result.append(y) }
		    }
		    return result
		  }
		
		  static func intersectionSequence<T : AnyObject>(s1 : [T], s2 : [T]) -> [T]
		  { var result : [T] = [T]()
		    for y in s1
		    { if containsSequence(s: s2, x: y)
		      { result.append(y) }
		    }
		    return result
		  }
		
		
		  static func containsSequence<T : Equatable>(s : [T], x : T) -> Bool
		  { for y in s
		    { if x == y
		      { return true }
		    }
		    return false
		  }
		
		  static func containsSequence<T : AnyObject>(s : [T], x : T) -> Bool
		  { for y in s
		    { if x === y
		      { return true }
		    }
		    return false
		  }
		
		  static func tail<T>(s : [T]) -> [T]
		  { var result : [T] = [T]()
		    for (i,x) in s.enumerated()
		    { if i > 0
		      { result.append(x) }
		    }
		    return result
		  }
		
		  static func subrange<T>(s : [T], st : Int, en : Int) -> [T]
		  { var result : [T] = [T]()
		    for (i,x) in s.enumerated()
		    { if i+1 >= st && i < en
		      { result.append(x) }
		      else if i >= en
		      { return result }
		    }
		    return result
		  }
		
		  static func subrange<T>(s : [T], st : Int) -> [T]
		  { var result : [T] = [T]()
		    for (i,x) in s.enumerated()
		    { if i+1 >= st
		      { result.append(x) }
		    }
		    return result
		  }
		
		  static func front<T>(s : [T]) -> [T]
		  { var result : [T] = [T]()
		    result = result + s
		    result.removeLast()
		    return result
		  }
		
		  static func reverse<T>(s : [T]) -> [T]
		  { var result : [T] = [T]()
		    for x in 0...(s.count-1)
		    { result.append(s[s.count-x-1]) }
		    return result
		  }
		
		    static func gcd(_ x : Int64, _ y : Int64) -> Int64
		    { var xx = abs(x)
		      var yy = abs(y)
		      while (xx > 0 && yy > 0)
		      { let zz = yy
		        yy = xx % yy
		        xx = zz
		      }
		      if (xx == 0)
		      { return yy }
		      if (yy == 0)
		      { return xx }
		      return 0
		    }
		
		  static func count<T : Equatable>(s : [T], x : T) -> Int
		  { var result : Int = 0
		    result = s.filter{ $0 == x }.count
		    return result
		  }
		  // But it may be more efficient just to loop over s, testing ==
		
		  static func count<T : AnyObject>(s : [T], x : T) -> Int
		  { var result : Int = 0
		    result = s.filter{ $0 === x }.count
		    return result
		  }
		  
		  static func sum(s : [Int]) -> Int
		  { var result : Int = 0
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func sum(s : [Int64]) -> Int64
		  { var result : Int64 = 0
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func sum(s : [Double]) -> Double
		  { var result : Double = 0
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func sum(s : [String]) -> String
		  { var result : String = ""
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func sum(s : Set<Int>) -> Int
		  { var result : Int = 0
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func sum(s : Set<Int64>) -> Int64
		  { var result : Int64 = 0
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func sum(s : Set<Double>) -> Double
		  { var result : Double = 0
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func sum(s : Set<String>) -> String
		  { var result : String = ""
		    for x in s
		    { result += x }
		    return result
		  }
		
		  static func prd(s : [Int]) -> Int
		  { var result : Int = 1
		    for x in s
		    { result *= x }
		    return result
		  }
		
		  static func prd(s : [Int64]) -> Int64
		  { var result : Int64 = 1
		    for x in s
		    { result *= x }
		    return result
		  }
		
		  static func prd(s : [Double]) -> Double
		  { var result : Double = 1.0
		    for x in s
		    { result *= x }
		    return result
		  }
		
		  static func prd(s : Set<Int>) -> Int
		  { var result : Int = 1
		    for x in s
		    { result *= x }
		    return result
		  }
		
		  static func prd(s : Set<Int64>) -> Int64
		  { var result : Int64 = 1
		    for x in s
		    { result *= x }
		    return result
		  }
		
		  static func prd(s : Set<Double>) -> Double
		  { var result : Double = 1.0
		    for x in s
		    { result *= x }
		    return result
		  }
		
		  static func unionAll<T>(s : Set<Set<T>>) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    for x in s
		    { result.formUnion(x) }
		    return result
		  }
		
		  static func unionAll<T>(s : [[T]]) -> [T]
		  { var result : [T] = [T]()
		    for x in s
		    { result = result + x }
		    return result
		  }
		
		  static func concatenateAll<T>(s : [[T]]) -> [T]
		  { var result : [T] = [T]()
		    for x in s
		    { result = result + x }
		    return result
		  }
		
		  static func unionAll<D,T>(s : Set<D>, f : (D) -> Set<T>) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    for x in s
		    { result.formUnion(f(x)) }
		    return result
		  }
		
		  static func intersectAll<T>(s : Set<Set<T>>) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    let y = Ocl.any(s: s)
		    
		    if (y == nil)
		    { return result }
		    else
		    { result = y! }
		    
		    for x in s
		    { result.formIntersection(x) }
		    return result
		  }
		
		  static func intersectAll<D,T>(s : Set<D>, f : (D) -> Set<T>) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    let y = any(s: s)
		    
		    if (y == nil)
		    { return result }
		    else
		    { result = f(y!) }
		    
		    for x in s
		    { result.formIntersection(f(x)) }
		    return result
		  }
		
		  static func toSet<T>(s : Set<T>) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    result.formUnion(s)
		    return result
		  }
		
		  static func toSet<T>(s : [T]) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    result.formUnion(s)
		    return result
		  }
		
		  static func toSet<T>(s : Dictionary<String,T>) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    for (_,x) in s
		    { result.insert(x) }
		    return result
		  }
		
		  static func toSequence<T>(s : Set<T>) -> [T]
		  { var result : [T] = [T]()
		    for x in s
		    { result.append(x) }
		    return result
		  }
		
		  static func toSequence<T>(s : [T]) -> [T]
		  { var result : [T] = [T]()
		    result = result + s
		    return result
		  }
		
		  static func toSequence<T>(s : Dictionary<String,T>) -> [T]
		  { var result : [T] = [T]()
		    for (_,x) in s
		    { result.append(x) }
		    return result
		  }
		
		  static func count<T>(s : Set<T>, x : T) -> Int
		  { let result : Int = 0
		    if s.contains(x)
		    { return 1 }
		    return result
		  }
		
		  static func count<T : Equatable>(s : Dictionary<String,T>, x : T) -> Int
		  { var result : Int = 0
		    for (_,v) in s
		    { if v == x
		      { result = result + 1 }
		    }
		    return result
		  }
		
		  static func count<T : AnyObject>(s : Dictionary<String,T>, x : T) -> Int
		  { var result : Int = 0
		    for (_,v) in s
		    { if v === x
		      { result = result + 1 }
		    }
		    return result
		  }
		
		
		  static func select<T>(s : Set<T>, f : (T) -> Bool) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    for v in s
		    { if (f(v))
		      { result.insert(v) }
		    }
		    return result
		  }
		
		  static func any<T>(s : Set<T>, f : (T) -> Bool) -> T?
		  { for v in s
		    { if (f(v))
		      { return v }
		    }
		    return nil
		  }
		
		  static func any<T>(s : Set<T>) -> T? { 
		  	return s.first
		  }
		
		  static func any<T>(s : [T], f : (T) -> Bool) -> T?
		  { for v in s
		    { if (f(v))
		      { return v }
		    }
		    return nil
		  }
		
		  static func any<T>(s : [T]) -> T? { 
		  	return s.first
		  }
		
		
		
		  static func exists<T>(s : Set<T>, f : (T) -> Bool) -> Bool
		  { for v in s
		    { if (f(v))
		      { return true }
		    }
		    return false
		  }
		
		  static func exists1<T>(s : Set<T>, f : (T) -> Bool) -> Bool
		  { var found : Bool = false
		    for v in s
		    { if (f(v))
		      { if (found)
		        { return false }
		        found = true
		      }
		    }
		    return found
		  }
		
		  static func forAll<T>(s : Set<T>, f : (T) -> Bool) -> Bool
		  { for v in s
		    { if !(f(v))
		      { return false }
		    }
		    return true
		  }
		
		  static func forAll<T>(s : [T], f : (T) -> Bool) -> Bool
		  { for v in s
		    { if !(f(v))
		      { return false }
		    }
		    return true
		  }
		
		  static func reject<T>(s : Set<T>, f : (T) -> Bool) -> Set<T>
		  { var result : Set<T> = Set<T>()
		    for v in s
		    { if (f(v)) {
		    	//value
		    }
		      else
		      { result.insert(v) }
		    }
		    return result
		  }
		
		  static func isUnique<T, R : Hashable>(s : Set<T>, f : (T) -> R) -> Bool
		  { var found : Set<R> = Set<R>()
		
		    for v in s
		    { if found.contains(f(v))
		      { return false }
		      found.insert(f(v))
		    }
		    return true
		  }
		
		  static func select<T>(s : [T], f : (T) -> Bool) -> [T]
		  { var result : [T] = [T]()
		    for v in s
		    { if (f(v))
		      { result.append(v) }
		    }
		    return result
		  }
		
		  static func exists<T>(s : [T], f : (T) -> Bool) -> Bool
		  { for v in s
		    { if (f(v))
		      { return true }
		    }
		    return false
		  }
		
		  static func exists1<T>(s : [T], f : (T) -> Bool) -> Bool
		  { var found : Bool = false
		    for v in s
		    { if (f(v))
		      { if (found)
		        { return false }
		        found = true
		      }
		    }
		    return found
		  }
		
		  static func reject<T>(s : [T], f : (T) -> Bool) -> [T]
		  { var result : [T] = [T]()
		    for v in s
		    { if (f(v)) {
		    	//value
		    }
		      else
		      { result.append(v) }
		    }
		    return result
		  }
		
		  static func isUnique<T,R: Hashable>(s : [T], f : (T) -> R) -> Bool
		  { var found : Set<R> = Set<R>()
		
		    for v in s
		    { if found.contains(f(v))
		      { return false }
		      found.insert(f(v))
		    }
		    return true
		  }
		
		  static func max<T : Comparable>(s: [T]) -> T
		  { var result : T = s[0]
		    for x in s
		    { if x > result
		      { result = x }
		    }
		    return result
		  }
		
		  static func min<T : Comparable>(s: [T]) -> T
		  { var result : T = s[0]
		    for x in s
		    { if x < result
		      { result = x }
		    }
		    return result
		  }
		
		  static func max<T : Comparable>(s: Set<T>) -> T
		  { var result : T = Ocl.any(s: s)!
		    for x in s
		    { if x > result
		      { result = x }
		    }
		    return result
		  }
		
		  static func min<T : Comparable>(s: Set<T>) -> T
		  { var result : T = Ocl.any(s: s)!
		    for x in s
		    { if x < result
		      { result = x }
		    }
		    return result
		  }
		
		
		
		    static func selectMaximals<T,R: Comparable>(s : [T], f : (T) -> R) -> [T]
		    { var result : [T] = [T]()
		      var values : [R] = [R]()
		
		      for (_,v) in s.enumerated()
		      { if result.count == 0
		        {
		          result.append(v)
		          values.append(f(v))
		        }
		        else
		        { let y : R = f(v)
		          if y > values[0]
		          { result = [T]()
		            result.append(v)
		            values = [R]()
		            values.append(y)
		          }
		          else if y == values[0]
		          { result.append(v)
		            values.append(y)
		          }
		        }
		      }
		      return result
		    }
		
		    static func selectMinimals<T,R: Comparable>(s : [T], f : (T) -> R) -> [T]
		    { var result : [T] = [T]()
		      var values : [R] = [R]()
		
		      for (_,v) in s.enumerated()
		      { if result.count == 0
		        {
		          result.append(v)
		          values.append(f(v))
		        }
		        else
		        { let y : R = f(v)
		          if y < values[0]
		          { result = [T]()
		            result.append(v)
		            values = [R]()
		            values.append(y)
		          }
		          else if y == values[0]
		          { result.append(v)
		            values.append(y)
		          }
		        }
		      }
		      return result
		    }
		    
		
		 static func includingMap<T>(m : Dictionary<String,T>, k : String, val : T) -> Dictionary<String,T>
		  { var res: Dictionary<String,T> = [String:T]()
		    for (key,value) in m
		    { res[key] = value }
		    res[k] = val
		    return res
		  }
		
		  static func unionMap<T>(m1 : Dictionary<String,T>, m2 : Dictionary<String,T>) -> Dictionary<String,T>
		  { var res : Dictionary<String,T> = [String:T]()
		    for (key,value) in m1
		    { res[key] = value }
		    for (key,value) in m2
		    { res[key] = value }
		    return res
		  }
		
		  static func intersectionMap<T : Equatable>(m1 : Dictionary<String,T>, m2 : Dictionary<String,T>) -> Dictionary<String,T>
		  { var res : Dictionary<String,T> = [String:T]()
		    for (key,value) in m1
		    { if (m2[key] == value)
		      { res[key] = value }
		    }
		    return res
		  }
		
		  static func intersectionMap<T : AnyObject>(m1 : Dictionary<String,T>, m2 : Dictionary<String,T>) -> Dictionary<String,T>
		  { var res : Dictionary<String,T> = [String:T]()
		    for (key,value) in m1
		    { if (m2[key] === value)
		      { res[key] = value }
		    }
		    return res
		  }
		
		  static func excludeAllMap<T>(m1 : Dictionary<String,T>, m2 : Dictionary<String,T>) -> Dictionary<String,T>
		  { var res : Dictionary<String,T> = [String:T]()
		    for (key,value) in m1
		    { if (m2[key] == nil)
		      { res[key] = value }
		    }
		    return res
		  }
		
		
		  static func excludingMapValue<T : Equatable>(m : Dictionary<String,T>, v : T) -> Dictionary<String,T>
		  { var res : Dictionary<String,T> = [String:T]()
		    for (key,value) in m
		    { if (value != v)
		      { res[key] = value }
		    }
		    return res
		  }
		
		  static func excludingMapValue<T : AnyObject>(m : Dictionary<String,T>, v : T) -> Dictionary<String,T>
		  { var res : Dictionary<String,T> = [String:T]()
		    for (key,value) in m
		    { if (value !== v)
		      { res[key] = value }
		    }
		    return res
		  }
		
		  static func excludingMapKey<T>(m : Dictionary<String,T>, k : String) -> Dictionary<String,T>
		  { var res : Dictionary<String,T> = [String:T]()
		    for (key,value) in m
		    { if (key != k)
		      { res[key] = value }
		    }
		    return res
		  }
		
		  static func selectMap<T>(m : Dictionary<String,T>, f : (T) -> Bool) -> Dictionary<String,T>
		  { var result : Dictionary<String,T> = [String:T]()
		    for (k,v) in m
		    { if (f(v))
		      { result[k] = v }
		    }
		    return result
		  }
		
		  static func rejectMap<T>(m : Dictionary<String,T>, f : (T) -> Bool) -> Dictionary<String,T>
		  { var result : Dictionary<String,T> = [String:T]()
		    for (k,v) in m
		    { if (f(v)) {
		    	//value
		    }
		      else
		      { result[k] = v }
		    }
		    return result
		  }
		
		  static func collectMap<T,R>(m : Dictionary<String,T>, f : (T) throws -> R) -> Dictionary<String,R>
		  { var result : Dictionary<String,R> = [String:R]()
		    for (k,v) in m
		    { do
		      { try result[k] = f(v) }
		      catch     { 
		    	//catch
		    }
		    }
		    return result
		  }
		
		  static func restrict<T>(m : Dictionary<String,T>, ks : Set<String>) -> Dictionary<String,T>
		  { var result : Dictionary<String,T> = [String:T]()
		    for (k,v) in m
		    { if ks.contains(k)
		      { result[k] = v }
		    }
		    return result
		  }
		
		  static func antirestrict<T>(m : Dictionary<String,T>, ks : Set<String>) -> Dictionary<String,T>
		  { var result : Dictionary<String,T> = [String:T]()
		    for (k,v) in m
		    { if ks.contains(k)
		          { 
		    	//catch
		    }
		      else
		      { result[k] = v }
		    }
		    return result
		  }
		
		  static func copyMap<T>(m : Dictionary<String,T>) -> Dictionary<String,T>
		  { var result : Dictionary<String,T> = [String:T]()
		
		    for (k,v) in m
		    { result[k] = v }
		
		    return result
		  }
		
		
		
		  static func mapRange<T>(m : Dictionary<String,T>) -> [T]
		  { var result : [T] = [T]()
		    for (_,v) in m
		    { result.append(v) }
		    return result
		  }
		
		  static func mapKeys<T>(m : Dictionary<String,T>) -> Set<String>
		  { var result : Set<String> = Set([])
		    for (k,_) in m
		    { result.insert(k) }
		    return result
		  }
		
		  static func exists<T>(s : Dictionary<String,T>, f : (T) -> Bool) -> Bool
		  { for (_,v) in s
		    { if (f(v))
		      { return true }
		    }
		    return false
		  }
		
		  static func exists1<T>(s : Dictionary<String,T>, f : (T) -> Bool) -> Bool
		  { var found : Bool = false
		    for (_,v) in s
		    { if (f(v))
		      { if (found)
		        { return false }
		        found = true
		      }
		    }
		    return found
		  }
		
		  static func isUnique<T,R : Hashable>(s : Dictionary<String,T>, f : (T) -> R) -> Bool
		  { var found : Set<R> = Set<R>()
		
		    for (_,v) in s
		    { if found.contains(f(v))
		      { return false }
		      found.insert(f(v))
		    }
		    return true
		  }
		
		 static func sortedBy<T,R: Comparable>(s : Set<T>, f : (T) -> R) -> [T]
		  { var result : [T] = [T]()
		    result = result + s
		    let res = result.sorted(by: {x1,x2 in f(x1) < f(x2)})
		    return res
		  }
		
		  static func sortedBy<T,R: Comparable>(s : [T], f : (T) -> R) -> [T]
		  { var result : [T] = [T]()
		    result = result + s
		    let res = result.sorted(by: {x1,x2 in f(x1) < f(x2)})
		    return res
		  }
		
		  
		  static func includesAllSequence<T: Equatable>(s1 : [T], s2 : [T]) -> Bool
		  { for (_,y) in s2.enumerated()
		    { if containsSequence(s: s1, x: y) {
		    	//value
		    }
		      else
		      { return false }
		    }
		    return true
		  }
		
		 
		  static func includesAllSequence<T: AnyObject>(s1 : [T], s2 : [T]) -> Bool
		  { for (_,y) in s2.enumerated()
		    { if containsSequence(s: s1, x: y) {
		    	//value
		    }
		      else
		      { return false }
		    }
		    return true
		  }
		
		
		 static func at(str: String, ind: Int) -> String
		 { var count = 0
		   for index in str.indices
		   { let c : Character = str[index]
		     count = count + 1
		     if (count == ind)
		     { return String(c) }
		   }
		   return ""
		 }
		
		    static func charAt(str: String, ind: Int) -> String
		    { var res : String = ""
		      let sq = Ocl.chars(str: str)
		      if ind > 0 && ind <= sq.count
		      { res = String(sq[ind-1]) }
		      return res
		    }
		
		
		  static func iswhitespace(s: String) -> Bool
		  { if (" " == s || "\n" == s || "\t" == s)
		    { return true }
		    return false
		  }
		  
		  static func trim(str : String) -> String
		  {
		    var result : String = ""
		    result = ""
		    var i : Int = 0
		    i = 1
		    while (i < str.count && Ocl.iswhitespace(s: Ocl.at(str: str, ind: i)))
		    {
		      i = i + 1
		    }
		    var j : Int = 0
		    j = str.count
		    while (j >= 1 && Ocl.iswhitespace(s: Ocl.at(str: str, ind: j)))
		    {
		      j = j - 1
		    }
		    if j < i
		    {
		      result = ""
		    }
		    else {
		      result = Ocl.stringSubrange(str: str, st: i, en: j)
		    }
		    return result
		
		  }
		
		  static func replace(str : String, delim : String, s2 : String) -> String
		  { var s : String = "" + str
		    var result : String = ""
		    var i : Int = Ocl.indexOf(str: str, ch: delim)
		
		    while (i > 0)
		    {
		      result = result + Ocl.stringSubrange(str: s, st: 1, en: i - 1) + s2
		      s = Ocl.stringSubrange(str: s, st: i + delim.count, en: s.count)
		      i = Ocl.indexOf(str: s, ch: delim)
		    }
		    result = result + s
		    return result
		  }
		
		  static func equalsIgnoreCase(s1 : String, s2 : String) -> Bool
		  {
		    var result : Bool = false
		    if s1.lowercased() == s2.lowercased()
		    {
		      result = true
		    }
		    return result
		  }
		
		
		 static func indexOf(str: String, ch: String) -> Int
		 { var res : Int = 0
		   var found : Bool = false
		   if ch.count == 0
		   { return 0 }
		   
		   let sepchars = chars(str: ch)
		   var ind : Int = 0
		   
		   for index in str.indices
		   { let c : Character = str[index]
		     
		     if found && (ind < sepchars.count)
		     { if (c == sepchars[ind])
		       { ind = ind + 1 }
		       else
		       { found = false
		         res = res + ind
		         ind = 0
		       }
		     }
		     else if found
		     { return res + 1 }
		     
		     if !found
		     { if c == sepchars[0]
		       { found = true
		         ind = 1
		       }
		     res = res + 1 }
		   }
		
		   if found
		   { return res + 1 }
		   return 0
		 }
		
		 static func stringSubrange(str : String, st : Int, en : Int) -> String
		  { var result : [Character] = [Character]()
		    var count : Int = 0
		    
		    for index in str.indices
		    { let c : Character = str[index]
		      count = count + 1
		      if count >= st && count <= en
		      { result.append(c) }
		      else if count > en
		      { return String(result) }
		    }
		    return String(result)
		  }
		
		  static func stringSubrange(str : String, st : Int) -> String
		  { var result : [Character] = [Character]()
		    var count : Int = 0
		    
		    for index in str.indices
		    { let c : Character = str[index]
		      count = count + 1
		      if count >= st
		      { result.append(c) }
		    }
		    return String(result)
		  }
		
		  static func toInteger(str : String) -> Int
		  {
		    if str.hasPrefix("0x")
		    { return Int(Ocl.stringSubrange(str: str, st: 3), radix: 16)! }
		    if str.hasPrefix("0b")
		    { return Int(Ocl.stringSubrange(str: str, st: 3), radix: 2)! }
		    if str.hasPrefix("0") && str.count > 1
		    { return Int(str, radix: 8)! }
		    return Int(str)!
		  }
		
		    static func toLong(str : String) -> Int64
		    {
		      if str.hasPrefix("0x")
		      { return Int64(Ocl.stringSubrange(str: str, st: 3), radix: 16)! }
		      if str.hasPrefix("0b")
		      { return Int64(Ocl.stringSubrange(str: str, st: 3), radix: 2)! }
		      if str.hasPrefix("0") && str.count > 1
		      { return Int64(str, radix: 8)! }
		      return Int64(str)!
		    }
		
		  static func toReal(str: String) -> Double
		  { let res : Double? = Double(str)
		    if res == nil
		    { return Double.nan }
		    return res!
		  }
		
		    
		 static func stringSubtract(s1 : String, s2 : String) -> String
		  { var result : [Character] = [Character]()
		    var subtracted : Set<Character> = Set<Character>()
		
		    for index in s2.indices
		    { let c : Character = s2[index]
		      subtracted.insert(c)
		    }
		
		    for index in s1.indices
		    { let c1 : Character = s1[index]
		      if subtracted.contains(c1) { 
		      	//check 
		      }
		      else
		      { result.append(c1) }
		    }
		    // print(subtracted)
		    // print(result)
		    return String(result)
		  }
		
		  static func insertAt<T>(s1 : [T], s2 : [T], ind : Int) -> [T]
		  { var result : [T] = [T]()
		    for (i,x) in s1.enumerated()
		    { if i < ind-1
		      { result.append(x) }
		    }
		    for y in s2
		    { result.append(y) }
		    for (j,z) in s1.enumerated()
		    { if j >= ind-1
		      { result.append(z) }
		    }
		    return result
		  }
		
		  static func insertAt<T>(s1 : [T], s2 : T, ind : Int) -> [T]
		  { var result : [T] = [T]()
		    for (i,x) in s1.enumerated()
		    { if i < ind-1
		      { result.append(x) }
		    }
		
		    result.append(s2)
		
		    for (j,z) in s1.enumerated()
		    { if j >= ind-1
		      { result.append(z) }
		    }
		    return result
		  }
		
		  static func insertInto<T>(s1 : [T], s2 : [T], ind : Int) -> [T]
		  { var result : [T] = [T]()
		    for (i,x) in s1.enumerated()
		    { if i < ind-1
		      { result.append(x) }
		    }
		    for y in s2
		    { result.append(y) }
		    for (j,z) in s1.enumerated()
		    { if j >= ind-1
		      { result.append(z) }
		    }
		    return result
		  }
		
		  static func characters(str: String) -> [String]
		  { var res : [String] = [String]()
		    for ind in str.indices
		    { res.append(String(str[ind])) }
		    return res
		  }
		
		  static func chars(str: String) -> [Character]
		  { var res : [Character] = [Character]()
		    for ind in str.indices
		    { res.append(str[ind]) }
		    return res
		  }
		
		  static func firstCharacter(str: String) -> Character
		  { var res : [Character] = [Character]()
		  
		  if !(str.isEmpty) {
		  	res.append(str.first!)
		  	return str.first!
		  	}
		    return res[0]
		  }
		
		  static func insertAtString(s1 : String, s2 : String, ind : Int) -> String
		  { var result : [Character]
		    let seq1 = Ocl.chars(str: s1)
		    let seq2 = Ocl.chars(str: s2)
		    result = Ocl.insertAt(s1: seq1, s2: seq2, ind: ind)
		    return String(result)
		  }
		
		    static func removeAtString(str : String, ind : Int) -> String
		    { var result : [Character] = []
		      let sq = Ocl.chars(str: str)
		      for (i,x) in sq.enumerated()
		      { if i < ind-1 || i >= ind
		        { result.append(x) }
		      }
		      return String(result)
		    }
		    
		    static func setAtString(str : String, ind: Int, value: String) -> String
		    { var result : [Character] = []
		      let sq = Ocl.chars(str: str)
		      result = result + sq
		      if ind >= 1 && ind < result.count
		      { result[ind-1] = Ocl.firstCharacter(str: value) }
		      return String(result)
		    }
		
		  static func reverseString(str : String) -> String
		  { let result : [Character] = Ocl.chars(str: str)
		    let rev = Ocl.reverse(s: result)
		    return String(rev)
		  }
		
		   static func toLineSequence(str: String) -> [String]
		   { var result : [String] = [String]()
		     var buffer : String = ""
		     
		     for index in str.indices
		     { let c : Character = str[index]
		       if "\n" == String(c)
		       { result.append(buffer)
		         buffer = String()
		       }
		       else
		       { buffer = buffer + String(c) }
		     }
		     result.append(buffer)
		     return result
		   }
		
		   static func before(str: String, sep: String) -> String
		   { let ind = indexOf(str: str, ch: sep)
		     if ind > 0
		     { return stringSubrange(str: str, st: 1, en: ind-1) }
		     return str
		   } // Single-character sep only
		
		   static func after(str: String, sep: String) -> String
		   { let revstr = reverseString(str: str)
		     let revsep = reverseString(str: sep)
		     let ind = indexOf(str: revstr, ch: revsep)
		     if ind > 0
		     { let res = stringSubrange(str: revstr, st: 1, en: ind-1)
		       return reverseString(str: res)
		     }
		     return ""
		   } // Single-character sep only
		   
		   static func hasMatch(str: String, pattern: String) -> Bool
		   { let rge = NSRange(location: 0, length: str.utf16.count)
		     let regexp = try? NSRegularExpression(pattern: pattern)
		     let pred = regexp?.firstMatch(in: str, options: [], range: rge)
		     return pred != nil
		  }
		  
		   static func isMatch(str: String, pattern: String) -> Bool
		   { let rge = NSRange(location: 0, length: str.utf16.count)
		     let regexp = try? NSRegularExpression(pattern: pattern)
		     let pred = regexp?.firstMatch(in: str, options: [], range: rge)
		     if pred == nil
		     { return false }
		     let res = pred!.range
		     return res.length == str.count
		  }
		
		   static func replaceFirstMatch(str: String, pattern: String, rep: String) -> String
		   { let rge = NSRange(location: 0, length: str.utf16.count)
		     let regexp = try? NSRegularExpression(pattern: pattern)
		     let p = regexp?.rangeOfFirstMatch(in: str, options: [], range: rge)
		     let result : String = str
		
		     if p?.length ?? 0 <= 0
		     { return result }
		
		     let modText =
		        regexp?.stringByReplacingMatches(in: str, options: [],
		              range: NSRange(location: 0, length: (p?.location ?? 0) + (p?.length ?? 0)), withTemplate: rep) ?? ""
		    return modText
		 }
		
		
		  static func replaceAll(str: String, pattern: String, rep: String) -> String
		  { let regex = try? NSRegularExpression(pattern: pattern)
		    
		    let modText =
		      regex?.stringByReplacingMatches(in: str, options: [],
		              range: NSRange(location: 0, length: str.count), withTemplate: rep) ?? ""
		    return modText
		  }
		
		  static func allMatches(str: String, pattern: String) -> [String]
		   { let rge = NSRange(location: 0, length: str.utf16.count)
		     let regexp = try? NSRegularExpression(pattern: pattern)
		     let pred = regexp?.matches(in: str, options: [], range: rge) ?? []
		     var result : [String] = [String]()
		
		     for p in pred
		     { let range = p.range
		       let matchString = Ocl.stringSubrange(str: str, st: range.location+1, en: range.location + range.length)
		       result.append(matchString)
		     }
		     return result
		  }
		  
		  static func firstMatch(str: String, pattern: String) -> String?
		   { let rge = NSRange(location: 0, length: str.utf16.count)
		     let regexp = try? NSRegularExpression(pattern: pattern)
		     let p = regexp?.rangeOfFirstMatch(in: str, options: [], range: rge)
		     let result : String? = nil
		
		     if p?.length ?? 0 <= 0
		     { return result }
		
		     let matchString = Ocl.stringSubrange(str: str, st: (p?.location ?? 0)+1, en: (p?.location ?? 0) + (p?.length ?? 0))
		     return matchString
		 }
		
		   static func split(str: String, pattern: String) -> [String]
		   { let rge = NSRange(location: 0, length: str.utf16.count)
		     let regexp = try? NSRegularExpression(pattern: pattern)
		     let pred = regexp?.matches(in: str, options: [], range: rge) ?? []
		     var result : [String] = [String]()
		     var prev : Int = 1;
		
		     for p in pred
		     { let range = p.range
		       let splitString = Ocl.stringSubrange(str: str, st: prev, en: range.location)
		       prev = range.location + range.length + 1
		       if splitString.count > 0
		       { result.append(splitString) }
		     }
		
		     if prev <= str.count
		     { result.append(Ocl.stringSubrange(str: str, st: prev, en: str.count)) }
		     return result
		  }
		
		  static func lastIndexOf(s : String, d : String) -> Int
		  {
		    var result : Int = 0
		    var i : Int = 0
		    i = Ocl.indexOf(str: Ocl.reverseString(str: s), ch: Ocl.reverseString(str: d))
		    if i <= 0
		    {
		      result = 0
		    }
		    else
		    {
		      if i > 0
		      {
		        result = s.count - i - d.count + 2
		      }
		    }
		    return result
		  }
		
		  static func setAt<T>(sq : [T], ind: Int, value: T) -> [T]
		  { var result : [T] = [T]()
		    result = result + sq
		    if ind >= 1 && ind < result.count
		    { result[ind-1] = value }
		    return result
		  }
		
		
		  static func removeFirst<T : Equatable>(sq : [T], x : T) -> [T]
		  { var res : [T] = [T]()
		    res = res + sq
		
		    for (i,y) in sq.enumerated()
		    { if x == y
		      { res.remove(at: i)
		        return res
		      }
		    }
		    return res
		  }
		
		  static func removeFirst<T : AnyObject>(sq : [T], x : T) -> [T]
		  { var res : [T] = [T]()
		    res = res + sq
		
		    for (i,y) in sq.enumerated()
		    { if x === y
		      { res.remove(at: i)
		        return res
		      }
		    }
		    return res
		  }
		
		  static func removeAt<T>(sq : [T], ind : Int) -> [T]
		  { var result : [T] = [T]()
		    for (i,x) in sq.enumerated()
		    { if i < ind-1 || i >= ind
		      { result.append(x) }
		    }
		    return result
		  }
		
		  static func removeObject<T : AnyObject>(sq : [T], obj: T) -> [T]
		  { let result : [T] =
		          sq.filter{ $0 !== obj }
		    return result
		  }
		
		  static func indexOfSequence<T : Equatable>(sq : [T], x : T) -> Int
		  { for (i,y) in sq.enumerated()
		    { if x == y
		      { return i+1 }
		    }
		    return 0
		  }
		
		  static func indexOfSequence<T : AnyObject>(sq : [T], x : T) -> Int
		  { for (i,y) in sq.enumerated()
		    { if x === y
		      { return i+1 }
		    }
		    return 0
		  }
		  
		  static func lastIndexOfSequence<T : Equatable>(sq : [T], x : T) -> Int
		  { if sq.count == 0
		    { return 0 }
		
		    let revsq = reverse(s: sq)
		    let i = indexOfSequence(sq: revsq, x: x)
		    
		    if i == 0
		    { return 0 }
		    return sq.count - i + 1
		  }
		
		  static func lastIndexOfSequence<T : AnyObject>(sq : [T], x : T) -> Int
		  { if sq.count == 0
		    { return 0 }
		
		    let revsq = reverse(s: sq)
		    let i = indexOfSequence(sq: revsq, x: x)
		    
		    if i == 0
		    { return 0 }
		    return sq.count - i + 1
		  }
		 
		  static func hasPrefixSequence<T : Equatable>(sq : [T], sq1 : [T], i : Int) -> Bool
		  { let n = sq.count
		    let m = sq1.count
		    if n == 0 || m == 0 || i+m > n
		    { return false }
		    
		    var j : Int = 0
		    while j < m && i+j < n
		    { if sq[i+j] != sq1[j]
		      { return false }
		      j = j+1
		    }
		    return true
		  }
		  
		  static func hasPrefixSequence<T : AnyObject>(sq : [T], sq1 : [T], i : Int) -> Bool
		  { let n = sq.count
		    let m = sq1.count
		    if n == 0 || m == 0 || i+m > n
		    { return false }
		    
		    var j : Int = 0
		    while j < m && i+j < n
		    { if sq[i+j] !== sq1[j]
		      { return false }
		      j = j+1
		    }
		    return true
		  }
		
		  static func hasPrefixSequence<T : Equatable>(sq : [T], sq1 : [T]) -> Bool
		  { return hasPrefixSequence(sq: sq, sq1: sq1, i: 0) }
		
		  static func hasPrefixSequence<T : AnyObject>(sq : [T], sq1 : [T]) -> Bool
		  { return hasPrefixSequence(sq: sq, sq1: sq1, i: 0) }
		  
		  static func indexOfSubSequence<T : Equatable>(sq : [T], sq1 : [T]) -> Int
		  { let m = sq1.count
		    let n = sq.count
		    if m == 0 || n == 0 || n < m
		    { return 0 }
		    var i : Int = 0
		
		    while i+m <= n
		    { if hasPrefixSequence(sq: sq, sq1: sq1, i: i)
		      { return i+1 }
		      i = i + 1
		    }
		    return 0
		  }
		
		  static func indexOfSubSequence<T : AnyObject>(sq : [T], sq1 : [T]) -> Int
		  { let m = sq1.count
		    let n = sq.count
		    if m == 0 || n == 0 || n < m
		    { return 0 }
		    var i : Int = 0
		
		    while i+m <= n
		    { if hasPrefixSequence(sq: sq, sq1: sq1, i: i)
		      { return i+1 }
		      i = i + 1
		    }
		    return 0
		  }
		  
		    static func lastIndexOfSubSequence<T : Equatable>(sq : [T], sq1 : [T]) -> Int
		    { let m = sq1.count
		      let n = sq.count
		      if m == 0 || n == 0 || n < m
		      { return 0 }
		        
		      var i : Int = n - m
		
		      while i >= 0
		      { if hasPrefixSequence(sq: sq, sq1: sq1, i: i)
		        { return i+1 }
		        i = i - 1
		      }
		      return 0
		    }
		
		    static func lastIndexOfSubSequence<T : AnyObject>(sq : [T], sq1 : [T]) -> Int
		    { let m = sq1.count
		      let n = sq.count
		      if m == 0 || n == 0 || n < m
		      { return 0 }
		        
		      var i : Int = n - m
		
		      while i >= 0
		      { if hasPrefixSequence(sq: sq, sq1: sq1, i: i)
		        { return i+1 }
		        i = i - 1
		      }
		      return 0
		    }
		
		  static func char2byte(ch: String) -> Int
		  { if let res = Unicode.Scalar(ch)
		    { return Int(res.value) }
		    else
		    { return -1 }
		  }
		
		  static func byte2char(n: Int) -> String
		  { if let res = Unicode.Scalar(n)
		    { return String(res) }
		    else
		    { return "" }
		  }
		    
		  static func tokeniseCSV(line: String) -> [String]
		  { // Assumes the separator is a comma
		    var buff : String = ""
		    // var x : Int = 0
		    // var len : Int = line.count
		    var instring : Bool = false
		    var res : [String] = [String]()
		   
		    for x in line.indices
		    { let chr : Character = line[x]
		      if chr == ","
		      { if instring
		        { buff = buff + String(chr) }
		        else
		        { res.append(buff)
		          buff = String()
		        }
		      }
		      else if "\"" == chr
		      { if instring
		        { instring = false }
		        else
		        { instring = true }
		      }
		      else
		      { buff = buff + String(chr) }
		    }
		    res.append(buff)
		    return res
		  }
		
		  static func parseCSVtable(rows: String) -> [String]
		  { var buff : String = ""
		    var ind : Int = 0
		    // var len : Int = rows.count
		    // var instring : Bool = false
		    var res : [String] = [String]()
		   
		    // Ignore the first row: column names
		    
		    for x in rows.indices
		    { let chr : Character = rows[x]
		      if chr == "\n" && ind > 0
		      { res.append(buff)
		        buff = String()
		        ind = ind + 1
		      }
		      else if chr == "\n"
		      { ind = ind + 1
		        buff = String()
		      }
		      else
		      { buff = buff + String(chr) }
		    }
		    res.append(buff)
		    return res
		  }
		
		  static func sequenceRange<T>(arr : UnsafeMutableBufferPointer<T>, n : Int) -> [T]
		  { var result : [T] = [T]()
		    for ind in 0...(n-1)
		    { result.append(arr[ind]) }
		    return result
		  }
		
		  static func sequenceRange<T>(arr : [T], n : Int) -> [T]
		  { var result : [T] = [T]()
		    for ind in 0...(n-1)
		    { result.append(arr[ind]) }
		    return result
		  }
		
		  static func createArray<T>(n : Int, value: T) -> UnsafeMutableBufferPointer<T>
		  { var startx : UnsafeMutablePointer<T>
		    startx = UnsafeMutablePointer<T>.allocate(capacity: n)
		    let res = UnsafeMutableBufferPointer<T>(start: startx, count: n)
		    var sq = [T]()
		    for i in 1...n
		    { sq.append(value) }
		    res.initialize(from: sq)
		    return res
		  }
		
		  static func createRef<T>(p : UnsafeMutablePointer<T>) ->   UnsafeMutableBufferPointer<T>
		  { var startx : UnsafeMutablePointer<T>
		    startx = UnsafeMutablePointer<T>.allocate(capacity: 1)
		    let res = UnsafeMutableBufferPointer<T>(start: startx, count: 1)
		    var sq = [T]()
		    sq.append(p.pointee)
		    res.initialize(from: sq)
		    return res
		  }  
		
		  static func tailRef<T>(p: UnsafeMutableBufferPointer<T>, n: Int) -> UnsafeMutableBufferPointer<T>
		  { let sze = p.count
		    if sze > n
		    { let startx = (p.baseAddress)! + n
		      let res = UnsafeMutableBufferPointer<T>(start: startx, count: sze-n)
		      var sq = [T]()
		      for i in n...sze-1
		      { sq.append(p[i]) } 
		      res.initialize(from: sq)
		      return res
		    } 
		    return p
		  }
		}
		
		
		
		class IndexingException : Error
		{  var message : String
		   private static var instance : IndexingException? = nil
		    
		    init()
		    { message = "Indexing exception" }
		    
		    init(copyFrom: IndexingException)
		    { message = copyFrom.message }
		
		    static func defaultInstance() -> IndexingException
		    { if instance == nil 
		      { instance = IndexingException() } 
		      return instance!
		    } 
		    
		    func getMessage() -> String
		    { return message }
		    
		    static func newIndexingException() -> IndexingException
		    { let ex = IndexingException()
		      return ex
		    }
		    
		    static func newIndexingException(m : String) -> IndexingException
		    { let ex = IndexingException()
		      ex.message = m
		      return ex
		    }
		
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		}
		
		class IOException : Error
		{  var message : String
		   private static var instance : IOException? = nil
		    
		    init()
		    { message = "IO exception" }
		    
		    init(copyFrom: IOException)
		    { message = copyFrom.message }
		    
		    static func defaultInstance() -> IOException
		    { if instance == nil 
		      { instance = IOException() } 
		      return instance!
		    } 
		
		    func getMessage() -> String
		    { return message }
		    
		    static func newIOException() -> IOException
		    { let ex = IOException()
		      return ex
		    }
		    
		    static func newIOException(m : String) -> IOException
		    { let ex = IOException()
		      ex.message = m
		      return ex
		    }
		
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		
		}
		
		class IncorrectElementException : Error
		{ private static var instance : IncorrectElementException? = nil
		
		  var message : String
		         
		  init()
		  { message = "Incorrect element exception" }
		        
		  init(copyFrom: IncorrectElementException)
		  { message = copyFrom.message }
		        
		  static func defaultInstance() -> IncorrectElementException
		  { if instance == nil 
		    { instance = IncorrectElementException() } 
		    return instance!
		  } 
		
		   func getMessage() -> String
		   { return message }
		        
		   static func newIncorrectElementException() -> IncorrectElementException
		   { let ex = IncorrectElementException()
		     return ex
		   }
		        
		   static func newIncorrectElementException(m : String) -> IncorrectElementException
		   { let ex = IncorrectElementException()
		     ex.message = m
		     return ex
		   }
		
		   func printStackTrace() -> Void
		   { print(localizedDescription) }
		
		}
		
		class CastingException : Error
		{ private static var instance : CastingException? = nil
		
		   var message : String
		        
		   init()
		   { message = "Casting exception" }
		        
		   init(copyFrom: CastingException)
		   { message = copyFrom.message }
		        
		   static func defaultInstance() -> CastingException
		   { if instance == nil 
		     { instance = CastingException() } 
		     return instance!
		   } 
		
		   func getMessage() -> String
		   { return message }
		        
		   static func newCastingException() -> CastingException
		   { let ex = CastingException()
		     return ex
		   }
		        
		   static func newCastingException(m : String) -> CastingException
		   { let ex = CastingException()
		     ex.message = m
		     return ex
		   }
		
		   func printStackTrace() -> Void
		   { print(localizedDescription) }
		
		}
		
		class ArithmeticException : Error
		{ private static var instance : ArithmeticException? = nil
		
		    var message : String
		        
		    init()
		    { message = "Arithmetic exception" }
		        
		    init(copyFrom: ArithmeticException)
		    { message = copyFrom.message }
		        
		   static func defaultInstance() -> ArithmeticException
		   { if instance == nil 
		     { instance = ArithmeticException() } 
		     return instance!
		   } 
		
		    func getMessage() -> String
		    { return message }
		        
		    static func newArithmeticException() -> ArithmeticException
		    { let ex = ArithmeticException()
		      return ex
		    }
		        
		    static func newArithmeticException(m : String) -> ArithmeticException
		    { let ex = ArithmeticException()
		      ex.message = m
		      return ex
		    }
		
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		}
		
		class AssertionException : Error
		{ private static var instance : AssertionException? = nil
		
		    var message : String
		        
		    init()
		    { message = "Assertion exception" }
		        
		    init(copyFrom: AssertionException)
		    { message = copyFrom.message }
		        
		   static func defaultInstance() -> AssertionException
		   { if instance == nil 
		     { instance = AssertionException() } 
		     return instance!
		   } 
		
		    func getMessage() -> String
		    { return message }
		        
		    static func newAssertionException() -> AssertionException
		    { let ex = AssertionException()
		      return ex
		    }
		        
		    static func newAssertionException(m : String) -> AssertionException
		    { let ex = AssertionException()
		      ex.message = m
		      return ex
		    }
		    
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		}
		
		
		class ProgramException : Error
		{ private static var instance : ProgramException? = nil
		
		    var message : String
		        
		    init()
		    { message = "Program exception" }
		        
		    init(copyFrom: ProgramException)
		    { message = copyFrom.message }
		        
		   static func defaultInstance() -> ProgramException
		   { if instance == nil 
		     { instance = ProgramException() } 
		     return instance!
		   } 
		
		    func getMessage() -> String
		    { return message }
		        
		    static func newProgramException() -> ProgramException
		    { let ex = ProgramException()
		      return ex
		    }
		        
		    static func newProgramException(m : String) -> ProgramException
		    { let ex = ProgramException()
		      ex.message = m
		      return ex
		    }
		    
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		    
		}
		
		class SystemException : Error
		{ private static var instance : SystemException? = nil
		
		    var message : String
		        
		    init()
		    { message = "System exception" }
		        
		    init(copyFrom: SystemException)
		    { message = copyFrom.message }
		        
		   static func defaultInstance() -> SystemException
		   { if instance == nil 
		     { instance = SystemException() } 
		     return instance!
		   } 
		
		    func getMessage() -> String
		    { return message }
		        
		    static func newSystemException() -> SystemException
		    { let ex = SystemException()
		      return ex
		    }
		        
		    static func newSystemException(m : String) -> SystemException
		    { let ex = SystemException()
		      ex.message = m
		      return ex
		    }
		    
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		}
		
		class NullAccessException : Error
		{ private static var instance : NullAccessException? = nil
		  var message : String
		    
		    init()
		    { message = "Null access exception" }
		        
		    init(copyFrom: NullAccessException)
		    { message = copyFrom.message }
		        
		   static func defaultInstance() -> NullAccessException
		   { if instance == nil 
		     { instance = NullAccessException() } 
		     return instance!
		   } 
		
		    func getMessage() -> String
		    { return message }
		        
		    static func newNullAccessException() -> NullAccessException
		    { let ex = NullAccessException()
		      return ex
		    }
		        
		    static func newNullAccessException(m : String) -> NullAccessException
		    { let ex = NullAccessException()
		      ex.message = m
		      return ex
		    }
		    
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		    
		}
		
		class AccessingException : Error
		{ private static var instance : AccessingException? = nil
		
		    var message : String
		        
		    init()
		    { message = "Accessing exception" }
		        
		    init(copyFrom: AccessingException)
		    { message = copyFrom.message }
		        
		   static func defaultInstance() -> AccessingException
		   { if instance == nil 
		     { instance = AccessingException() } 
		     return instance!
		   } 
		
		    func getMessage() -> String
		    { return message }
		        
		    static func newAccessingException() -> AccessingException
		    { let ex = AccessingException()
		      return ex
		    }
		        
		    static func newAccessingException(m : String) -> AccessingException
		    { let ex = AccessingException()
		      ex.message = m
		      return ex
		    }
		    
		    func printStackTrace() -> Void
		    { print(localizedDescription) }
		}
		'''
	}
	
	def String generateOclFileSwift() {
		'''
		import Foundation
		import Darwin
		
		
		class OclFile
		{ private static var instance : OclFile? = nil
		
		  var name : String = ""
		  var position : Int = 0
		  var markedPosition : Int = 0
		  var linePosition : Int = 0
		  var eof : Bool = false
		  var lastRead : String = ""
		  var lines : [String] = []
		  var characters : [Character] = []
		  var fileLength : Int64 = 0
		  var outputBuffer : String = ""
		  var writeMode : Bool = false
		  var systemIn = "System.in"
		  var systemOut = "System.out"
		  var systemErr = "System.err"
		
		  static var oclFileIndex :
		           Dictionary<String,OclFile> = [String:OclFile]()
		
		  static func getByPKOclFile(index : String) -> OclFile?
		  { return oclFileIndex[index] }
		
		  init() { 
		  	//init
		  }
		
		  static func defaultInstance() -> OclFile
		  { if instance != nil
		    { return instance! }
		    instance = createByPKOclFile(key: "")
		    return instance!
		  }
		
		  func clear()
		  { position = 0
		    linePosition = 0
		    markedPosition = 0
		    eof = false
		    lastRead = ""
		    lines = []
		    characters = []
		    fileLength = 0
		    outputBuffer = ""
		  }
		
		  func getName() -> String
		  { return name }
		
		  static func newOclFile(nme : String) -> OclFile
		  { let res = createByPKOclFile(key: nme)
		    return res
		  }
		
		  static func newOclFileRead(f : OclFile) -> OclFile
		  { f.openRead()  /* new */
		    f.writeMode = false
		    return f
		  }
		
		  static func newOclFileWrite(f : OclFile) -> OclFile
		  { let fname = f.getName()
		    OclFile.createFile(filename: fname)
		    f.writeMode = true
		    return f
		  }
		
		  static func newOclFileReadB(f : OclFile) -> OclFile
		  { f.openRead()  /* new */
		    f.writeMode = false
		    return f
		  }
		
		  static func newOclFileWriteB(f : OclFile) -> OclFile
		  { let fname = f.getName()
		    OclFile.createFile(filename: fname)
		    f.writeMode = true
		    return f
		  }
		
		  func compareTo(f : OclFile) -> Int
		  { let fname = f.getName()
		    if name < fname
		    { return -1 }
		    if fname < name
		    { return 1 }
		    return 0
		  }
		
		  func canRead() -> Bool
		  { return OclFile.fileIsReadable(filename: name) }
		  
		  func canWrite() -> Bool
		  { return OclFile.fileIsWritable(filename: name) }
		  
		  func openRead()
		  { let fm = FileManager.default
		    do
		    { let docpath =
		        try fm.url(for: .documentDirectory,
		                   in: .allDomainsMask,
		                   appropriateFor: nil, create: false)
		      let furl = docpath.appendingPathComponent(name)
		      let text =
		          try String(contentsOf: furl, encoding: .utf8)
		      lines = Ocl.toLineSequence(str: text) 
		      characters = Ocl.chars(str: text)
		      fileLength = Int64(characters.count)
		      writeMode = false
		    }
		    catch
		    { 
		    	//catch
		    }
		  }
		
		
		
		  func openWrite()
		  { writeMode = true }
		
		  func openReadB()
		  { writeMode = false }
		
		  func openWriteB()
		  { writeMode = true }
		
		  func closeFile()
		  { if (name == systemIn ||
		        name == systemOut || name == systemErr)
		    { return }
		
		    let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask)
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(name)
		    
		    do
		    { if writeMode
		      { let wpath =
		          try filemgr.url(for: .documentDirectory,
		                   in: .allDomainsMask,
		                   appropriateFor: nil, create: false)
		        let furl = wpath.appendingPathComponent(name)
		        try outputBuffer.write(to: furl,
		                atomically: true, encoding: .utf8)
		      }
		    
		      let pathtext =
		          try String(contentsOf: path, encoding: .utf8)
		
		      let file: FileHandle? = FileHandle(forUpdatingAtPath: pathtext)
		      if file != nil
		      {
		        file?.closeFile()
		      }
		      clear()
		    }
		    catch
		    { Swift.print("Error writing file: " + error.localizedDescription)
		      return
		    }
		  }
		
		  func exists() -> Bool
		  { return OclFile.fileExists(filename: name) }
		
		  func isFile() -> Bool
		  { let fileatts =
		      OclFile.fileAttributes(filename: name) as NSDictionary
		    return "NSFileTypeRegular" == fileatts.fileType()
		  }
		
		  func isDirectory() -> Bool
		  { let fileatts =
		      OclFile.fileAttributes(filename: name) as NSDictionary
		    return "NSFileTypeDirectory" == fileatts.fileType()
		  }
		
		  func isAbsolute() -> Bool
		  { return OclFile.fileExistsAbsolutePath(filename: name) }
		
		  func getAbsolutePath() -> String
		  { let fm = FileManager.default
		    do
		    { let path = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      let furl = path.appendingPathComponent(name)
		      return furl.path
		    }
		    catch     { 
		    	//catch
		    }
		    return name
		  }
		
		  func getPath() -> String
		  { return self.getAbsolutePath() }
		
		  func getParent() -> String
		  { let fm = FileManager.default
		    do
		    { let filepath = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      return filepath.path
		    }
		    catch     { 
		    	//catch
		    }
		    return ""
		  }
		
		  func getParentFile() -> OclFile
		  { let pname = getParent()
		    return OclFile.newOclFile(nme: pname)
		  }
		
		  func lastModified() -> Int64
		  { let fileatts =
		      OclFile.fileAttributes(filename: name) as NSDictionary
		    let dte = fileatts.fileModificationDate()
		    if dte == nil
		    { return 0 }
		    return Int64(dte!.timeIntervalSince1970 * 1000)
		  }
		
		  func length() -> Int64
		  { let fileatts =
		      OclFile.fileAttributes(filename: name) as NSDictionary
		    let sze = fileatts.fileSize()
		    
		    return Int64(sze)
		  }
		  
		  func delete() -> Bool
		  { let res = OclFile.deleteFile(filename: name)
		    if "Success" == res
		    { return true }
		    return false
		  }
		
		  func list() -> [String]
		  { return OclFile.listFiles(path: name) }
		
		  func listFiles() -> [OclFile]
		  { var res : [OclFile] = []
		    let names = list()
		    for nme in names
		    { let fle = OclFile.newOclFile(nme: nme)
		      res.append(fle)
		    }
		    return res
		  }
		
		    func print(s : String)
		    { if (systemOut == name || systemErr == name)
		      { Swift.print(s) }
		      else
		      { write(s: s) }
		    }
		    
		  func println(s : String)
		  { if (systemOut == name || systemErr == name)
		    { Swift.print(s) }
		    else
		    { write(s: s + "\n") }
		  }
		
		  func printf(f : String, sq : [CVarArg])
		  { let swiftfmt = f.replacingOccurrences(of: "%s", with: "%@")
		    let txt = String(format: swiftfmt, arguments: sq)
		    if (systemOut == name || systemErr == name)
		    { Swift.print(txt) }
		    else
		    { write(s: txt) }
		  }
		
		  func write(s: String)
		  { 
		    outputBuffer = outputBuffer + s
		  }
		
		  func writeObject<T : Encodable>(s : T)
		  {
		    let encoder = JSONEncoder()
		    let data = try? encoder.encode(s)
		    let jsonString : String =
		           String(describing: type(of: s)) + " " + String(data: data ?? Data(), encoding: .utf8)!
		    println(s: jsonString)
		  }
		
		  func writeln(s : String)
		  { write(s: s + "\n") }
		
		  func flush()
		  { if !writeMode
		    { return }
		
		    if (name == systemIn ||
		        name == systemOut || name == systemErr)
		    { return }
		
		    let fm = FileManager.default
		    do
		    { let path =
		        try fm.url(for: .documentDirectory,
		                   in: .allDomainsMask,
		                   appropriateFor: nil, create: false)
		      let furl = path.appendingPathComponent(name)
		      try outputBuffer.write(to: furl,
		                atomically: true, encoding: .utf8)
		      // outputBuffer = ""
		    }
		    catch { Swift.print("Unable to write to file " + name); }
		  }
		
		  func hasNext() -> Bool
		  { return position < fileLength }
		
		    func hasNextLine() -> Bool
		    { return linePosition < lines.count }
		
		  func getCurrent() -> String
		  { if position < characters.count
		    { return String(characters[position]) }
		    eof = true
		    return ""
		  }
		
		  func read() -> String
		  { if name == systemIn
		    { let res = Swift.readLine(strippingNewline: true)
		      if res == nil
		      { return "" }
		      return res!
		    }
		
		    if position < characters.count
		    { let res = String(characters[position])
		      position = position + 1
		      return res
		    }
		    else
		    { eof = true
		      return ""
		    }
		  }
		  
		  func readByte() -> Int
		  { if position < characters.count
		    { if let sc = Unicode.Scalar(String(characters[position]))
		      { 
		        position = position + 1
		        return Int(sc.value)
		      }
		      return -1
		    }
		    else
		    { eof = true
		      return -1
		    }
		  }
		
		  func readN(n : Int) -> [String]
		  { var ind : Int = 0
		    var res : [String] = [String]()
		    
		    while ind < n && position < characters.count
		    { let chr = String(characters[position])
		      position = position + 1
		      ind = ind + 1
		      res.append(chr)
		    }
		    
		    if ind < n
		    { eof = true }
		    
		    return res
		  }
		
		
		  func readNbytes(n : Int) -> [Int]
		  { var ind : Int = 0
		    var res : [Int] = [Int]()
		    
		    while ind < n && position < characters.count
		    { if let sc = Unicode.Scalar(String(characters[position]))
		      { 
		        position = position + 1
		        res.append(Int(sc.value))
		        ind = ind + 1
		      }
		      else 
		      { eof = true; 
		        return res; 
		      } 
		    }
		    
		    if ind < n
		    { eof = true }
		    
		    return res
		  }
		
		  func readObject() -> AnyObject?
		  { let jsonString = readLine()
		    let ind = Ocl.indexOf(str: jsonString, ch: " ")
		    if ind > 0
		    { let typeName = Ocl.stringSubrange(str: jsonString, 
		                                        st: 1, en: ind-1)
		  
		      let json = Ocl.stringSubrange(str: jsonString, 
		                                    st: ind+1)
		      let res = instanceFromJSON(typeName: typeName, 
		                                 json: json)
		      return res
		    } 
		    return nil
		  } 
		  
		  func readLine() -> String
		  { if name == systemIn
		    { let res = Swift.readLine(strippingNewline: true)
		      if res == nil
		      { return "" }
		      return res!
		    }
		
		    if linePosition < lines.count
		    { let res = lines[linePosition]
		      linePosition = linePosition + 1
		      return res
		    }
		    else
		    { eof = true
		      return ""
		    }
		  }
		  
		  func readAll() -> String
		  { if name == systemIn
		    { let res = Swift.readLine(strippingNewline: true)
		      if res == nil
		      { return "" }
		      return res!
		    }
		
		    var res : String = ""
		    for line in lines
		    { res = res + line + "\n" }
		    return res
		  }
		
		  func mark()
		  { markedPosition = position }
		
		  func reset()
		  { position = markedPosition }
		
		  func skipBytes(n : Int)
		  { position = position + n }
		
		  func mkdir() -> Bool
		  { let fm = FileManager.default
		    do
		    { let path = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      let furl = path.appendingPathComponent(name)
		      //  print(furl)
		      try fm.createDirectory(atPath: furl.path, withIntermediateDirectories: false)
		      return true
		    }
		    catch { Swift.print("Unable to create directory " + name)
		            return false
		    }
		    
		  }
		
		  
		  static func createFile(filename : String)
		  { let fm = FileManager.default
		    do
		    { let path = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      let furl = path.appendingPathComponent(filename)
		      //  print(furl)
		      try "".write(to: furl, atomically: true, encoding: .utf8)
		    }
		    catch { Swift.print("Unable to create file " + filename); }
		  }
		    
		
		  static func fileExists(filename : String) -> Bool
		  { let fm = FileManager.default
		    do
		    { let path =
		        try fm.url(for: .documentDirectory,
		                   in: .allDomainsMask,
		                   appropriateFor: nil, create: false)
		      let furl = path.appendingPathComponent(filename)
		      return fm.fileExists(atPath: furl.path)
		    }
		    catch { return false }
		  }
		
		  static func fileExistsAbsolutePath(filename : String) -> Bool
		  { let filemgr = FileManager.default
		    return filemgr.fileExists(atPath: filename)
		  }
		
		  static func fileAttributes(filename : String) -> [FileAttributeKey : Any]
		  { let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask)
		    let docsDir = dirPaths[0]
		    let furl = docsDir.appendingPathComponent(filename)
		    do
		    { let res = try filemgr.attributesOfItem(atPath: furl.path)
		      return res
		    }
		    catch { return [:] }
		  }
		
		
		  static func fileIsReadable(filename : String) -> Bool
		  { let fm = FileManager.default
		    do
		    { let docpath = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      let furl = docpath.appendingPathComponent(filename)
		      return fm.isReadableFile(atPath: furl.path)
		    }
		    catch { return false }
		  }
		
		  static func fileIsWritable(filename : String) -> Bool
		  { let fm = FileManager.default
		    do
		    { let docpath = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      let furl = docpath.appendingPathComponent(filename)
		      return fm.isWritableFile(atPath: furl.path)
		    }
		    catch { return false }
		  }
		
		  static func deleteFile(filename : String) -> String
		  { let fm = FileManager.default
		    do
		    { let docpath =
		        try fm.url(for: .documentDirectory,
		                   in: .allDomainsMask,
		                   appropriateFor: nil, create: false)
		      let furl = docpath.appendingPathComponent(filename)
		      try fm.removeItem(atPath: furl.path)
		      return "Success"
		    }
		    catch let error
		    { return "Error: " + error.localizedDescription }
		  }
		  
		  static func readFile(filename : String) -> [String]
		  { var res : [String] = [String]()
		    let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask)
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(filename)
		    do
		    { let text =
		          try String(contentsOf: path, encoding: .utf8)
		      res = Ocl.toLineSequence(str: text)
		      return res
		    }
		    catch
		    { return res }
		  }
		  
		  static func writeFile(filename : String, contents : [String])
		  { var text : String = ""
		    let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask)
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(filename)
		    for s in contents
		    { text = text + s + "\n" }
		
		    do
		    { let pathtext =
		          try String(contentsOf: path, encoding: .utf8)
		
		      // print(pathtext)
		        
		      let file: FileHandle? = FileHandle(forUpdatingAtPath: pathtext)
		      if file != nil
		      { let data = (text as NSString).data(using: String.Encoding.utf8.rawValue)
		        file?.write(data!)
		        file?.closeFile()
		      }
		    }
		    catch { return }
		  }
		    
		  static func listFiles(path: String) -> [String]
		  { let fm = FileManager.default
		    do
		    { let docpath = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      let furl = docpath.appendingPathComponent(path)
		      let files = try fm.contentsOfDirectory(atPath: furl.path)
		      return files
		    } catch { return [] }
		  }
		    
		}
		
		var OclFileAllInstances : [OclFile] = [OclFile]()
		
		func createOclFile() -> OclFile
		{ let result : OclFile = OclFile()
		  OclFileAllInstances.append(result)
		  return result
		}
		
		func addOclFile(instance : OclFile)
		{ OclFileAllInstances.append(instance) }
		
		func killOclFile(obj: OclFile)
		{ OclFileAllInstances = OclFileAllInstances.filter{ $0 !== obj } }
		
		
		func createByPKOclFile(key : String) -> OclFile
		{ var result : OclFile? = OclFile.getByPKOclFile(index: key)
		  if result != nil
		  { return result! }
		  result = OclFile()
		  OclFileAllInstances.append(result!)
		  OclFile.oclFileIndex[key] = result!
		  result!.name = key
		  return result!
		}
		
		func killOclFile(key : String)
		{ OclFile.oclFileIndex[key] = nil
		  OclFileAllInstances.removeAll(where: { $0.name == key })
		}
		'''
	}
	
	def String generateOclTypeSwift() {
		'''
		import Foundation
		import Darwin
		
		class OclAttribute
		{ private static var instance : OclAttribute? = nil
		
		  init() { 
		  	//init
		  }
		
		  init(copyFrom: OclAttribute) {
		    self.name = copyFrom.name
		    self.type = copyFrom.type
		  }
		
		  func copy() -> OclAttribute
		  { let res : OclAttribute = OclAttribute(copyFrom: self)
		    addOclAttribute(instance: res)
		    return res
		  }
		
		  static func defaultInstance() -> OclAttribute
		  { if (instance == nil)
		    { instance = createOclAttribute() }
		    return instance!
		  }
		
		  deinit
		  { killOclAttribute(obj: self) }
		
		  var name : String = ""
		  var type : OclType = OclType.defaultInstance()
		
		  func getName() -> String
		  {
		    return name
		  }
		
		
		  func getType() -> OclType
		  {
		    return type
		  }
		
		}
		
		
		var OclAttributeAllInstances : [OclAttribute] = [OclAttribute]()
		
		func createOclAttribute() -> OclAttribute
		{ let result : OclAttribute = OclAttribute()
		  OclAttributeAllInstances.append(result)
		  return result
		}
		
		func addOclAttribute(instance : OclAttribute)
		{ OclAttributeAllInstances.append(instance) }
		
		func killOclAttribute(obj: OclAttribute)
		{ OclAttributeAllInstances = OclAttributeAllInstances.filter{ $0 !== obj } }
		
		
		class OclOperation
		{ private static var instance : OclOperation? = nil
		
		  init() { 
		  	//init
		  }
		
		  init(copyFrom: OclOperation) {
		    self.name = copyFrom.name
		    self.type = copyFrom.type
		    self.parameters = Ocl.copySequence(s: copyFrom.parameters)
		  }
		
		  func copy() -> OclOperation
		  { let res : OclOperation = OclOperation(copyFrom: self)
		    addOclOperation(instance: res)
		    return res
		  }
		
		  static func defaultInstance() -> OclOperation
		  { if (instance == nil)
		    { instance = createOclOperation() }
		    return instance!
		  }
		
		  deinit
		  { killOclOperation(obj: self) }
		
		  var name : String = ""
		  var type : OclType = OclType.defaultInstance()
		  var parameters : [OclAttribute] = [OclAttribute]()
		
		  func getName() -> String
		  {
		    return name
		  }
		
		
		  func getType() -> OclType
		  {
		    return type
		  }
		
		  func getReturnType() -> OclType
		  {
		    return type
		  }
		
		  func addParameter(par: OclAttribute) 
		  { parameters.append(par) } 
		
		  func getParameters() -> [OclAttribute]
		  { return parameters } 
		
		}
		
		
		var OclOperationAllInstances : [OclOperation] = [OclOperation]()
		
		func createOclOperation() -> OclOperation
		{ let result : OclOperation = OclOperation()
		  OclOperationAllInstances.append(result)
		  return result
		}
		
		func addOclOperation(instance : OclOperation)
		{ OclOperationAllInstances.append(instance) }
		
		func killOclOperation(obj: OclOperation)
		{ OclOperationAllInstances = OclOperationAllInstances.filter{ $0 !== obj } }
		
		
		
		class OclType
		{ private static var instance : OclType? = nil
		
		  init() { 
		  	//init
		  }
		
		  init(copyFrom: OclType) {
		    self.name = "copy" + copyFrom.name
		    self.attributes = Ocl.copySequence(s: copyFrom.attributes) 
		    self.operations = Ocl.copySequence(s: copyFrom.operations)
		    self.constructors = Ocl.copySequence(s: copyFrom.constructors)
		    self.innerClasses = Ocl.copySequence(s: copyFrom.innerClasses)
		    self.componentType = Ocl.copySequence(s: copyFrom.componentType)
		    self.superclasses = Ocl.copySequence(s: copyFrom.superclasses)
		  }
		
		  func copy() -> OclType
		  { let res : OclType = OclType(copyFrom: self)
		    addOclType(instance: res)
		    return res
		  }
		
		  static func defaultInstance() -> OclType
		  { if (instance == nil)
		    { instance = createOclType() }
		    return instance!
		  }
		
		  deinit
		  { killOclType(obj: self) }
		
		  var name : String = "" /* principal key */
		
		  static var oclTypeIndex : Dictionary<String,OclType> = [String:OclType]()
		
		  static func getByPKOclType(index : String) -> OclType?
		  { return oclTypeIndex[index] }
		
		  var attributes : [OclAttribute] = []
		  var operations : [OclOperation] = []
		  var constructors : [OclOperation] = []
		  var innerClasses : [OclType] = []
		  var componentType : [OclType] = []
		  var superclasses : [OclType] = []
		  var actualMetatype : Any.Type? = nil
		
		  func getName() -> String
		  {
		    return name
		  }
		
		
		  func getClasses() -> [OclType]
		  { return innerClasses }
		
		
		  func getDeclaredClasses() -> [OclType]
		  {
		    let result : [OclType] = Ocl.sequenceSubtract(s1: innerClasses, s2: Ocl.unionAll(s: superclasses.map({sc in sc.getClasses()})))
		    return result
		  }
		
		
		  func getComponentType() -> OclType
		  {
		    var result : OclType = OclType.defaultInstance()
		    if componentType.count > 0
		    {
		      result = Ocl.any(s: componentType)!
		    }
		    else {
		      if componentType.count == 0
		      {
		        result = createByPKOclType(key: "void")
		      }
		    }
		    return result
		  }
		
		
		  func getFields() -> [OclAttribute]
		  {
		    return attributes
		  }
		
		
		  func getDeclaredField(s : String) -> OclAttribute
		  {
		    let result : OclAttribute = OclAttribute.defaultInstance()
		    let x = Ocl.any(s: Ocl.select(s: attributes, f: { att in att.name == s }))
		    if x != nil
		    { return x! } 
		    return result
		  }
		
		
		  func getField(s : String) -> OclAttribute
		  {
		    let result : OclAttribute = OclAttribute.defaultInstance()
		    let x = Ocl.any(s: Ocl.select(s: attributes, f: { att in att.name == s }))
		    if x != nil
		    { return x! } 
		    return result
		  }
		
		
		  func getDeclaredFields() -> [OclAttribute]
		  {
		    let result : [OclAttribute] = Ocl.sequenceSubtract(s1: attributes, s2: Ocl.unionAll(s: superclasses.map({sc in sc.getFields()})))
		    return result
		  }
		
		
		  func getMethods() -> [OclOperation]
		  {
		    return operations
		  }
		
		
		  func getDeclaredMethods() -> [OclOperation]
		  {
		    let result : [OclOperation] = Ocl.sequenceSubtract(s1: operations, s2: Ocl.unionAll(s: superclasses.map({sc in sc.getMethods()})))
		    return result
		  }
		
		
		  func getConstructors() -> [OclOperation]
		  {
		    return constructors
		  }
		
		  func addSuperclass(sup: OclType) 
		  { superclasses.append(sup) } 
		
		  func getSuperclass() -> OclType
		  {
		    var result : OclType? = nil
		    if superclasses.count == 0
		    { result = createByPKOclType(key: "OclAny")
		      return result!
		    } 
		    result = Ocl.any(s: superclasses)
		    return result!
		  }
		
		}
		
		
		var OclTypeAllInstances : [OclType] = [OclType]()
		
		func createOclType() -> OclType
		{ let result : OclType = OclType()
		  OclTypeAllInstances.append(result)
		  return result
		}
		
		func addOclType(instance : OclType)
		{ OclTypeAllInstances.append(instance) }
		
		func killOclType(obj: OclType)
		{ OclTypeAllInstances = OclTypeAllInstances.filter{ $0 !== obj } }
		
		func createByPKOclType(key : String) -> OclType
		{ var result : OclType? = OclType.getByPKOclType(index: key)
		  if result != nil { 
		  	return result!
		  } 
		  result = OclType()
		  OclTypeAllInstances.append(result!)
		  OclType.oclTypeIndex[key] = result!
		  result!.name = key
		  return result! }
		
		func killOclType(key : String)
		{ OclType.oclTypeIndex[key] = nil
		  OclTypeAllInstances.removeAll(where: { $0.name == key })
		}
		'''
	}
}