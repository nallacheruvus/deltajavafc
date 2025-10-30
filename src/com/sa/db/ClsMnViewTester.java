package com.sa.db;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.sa.recs.Prods;
import com.sa.recs.Register;

public class ClsMnViewTester {
	public static void main(String[] args) {
		DbClsNew clsn=new DbClsNew();
		List<Register> lr=clsn.retRegsProc();
		List<Prods> lp=clsn.retProds();
//		lp.parallelStream().forEach(n->{
//			System.out.println(n);
//		});
//		lp.stream().forEach(System.out::println);
//		lr.parallelStream().forEach(System.out::println);
		List<Integer> ls=Stream.iterate(1, e->e+1).limit(100).collect(Collectors.toList());
//		System.out.println(ls);
//		ls.stream().forEach(System.out::println);
		ls.parallelStream().forEach(System.out::println);
	}

	private static void selMethB(DbClsNew clsn, List<Prods> lp) {
		//select max(price) as a from prods;
		List<Double> ld=new ArrayList<Double>();
		lp.stream().map(p->p.price()).forEach(n->{
			ld.add(n);
		});
		System.out.println(ld);
		List<Double> ldd=lp.stream().map(n->n.price()).collect(Collectors.toList());
		System.out.println(ldd);
		System.out.println(clsn.retMaxPrice());
		var pb=lp.stream().map(n->n.price()).max((a,b)->Double.compare(a, b)).get().doubleValue();
		System.out.println(pb);
		var pc=ldd.stream().collect(Collectors.maxBy((a,b)->Double.compare(a, b)));
		System.out.println(pc.get());
	}

	private static void selMethB(List<Prods> lp) {
		//		select name,price from prods;
		Map<Object, Object> mapStr=lp
				.stream()
				.collect(Collectors.toMap(p->p.name(),p->p.price()));
		System.out.println(mapStr);
//		select id,name from prods;
		Map<Object, Object> mapStra=lp
				.stream()
				.collect(Collectors.toMap(p->p.id(), p->p.name()));
		System.out.println(mapStra);
	}

	private static void selMetha(List<Prods> lp) {
		//select sum(price) as a from prods;
		Double totPricea=lp.stream().map(p->p.price())
				.reduce(0.0, (a,p)->a+p);
		System.out.println(totPricea+"₹");
		//2
		Double totPriceb=lp.stream().collect(Collectors.summingDouble(p->p.price()));
		System.out.println(totPriceb+"₹");
	}

	private static void methSele(List<Register> lr) {
		var dl=lr.stream().map(n->n.id()).reduce(0,(a,b)->a+b);
		var p=lr.stream().count();
		System.out.println(dl/p);
	}

	private static void methSeld(List<Register> lr) {
		//		select max(id) as a from register;
		int aa=lr.stream().map(n->n.id()).max((a,b)->a-b).get().intValue();
		System.out.println(aa);
//		select min(id) as a from register;
		int ab=lr.stream().map(n->n.id()).min((a,b)->a-b).get().intValue();
		System.out.println(ab);
//		select (max(id)-min(id)) as a from register;
		System.out.println("The range of ids is "+(aa-ab));
	}

	private static void methSelC(List<Register> lr) {
		//select * from register where id in (1,3,5,7,9);
		Predicate<Register> preda=(a)->{
			return a.id()==1||a.id()==3||a.id()==5||a.id()==7||a.id()==9;
		};
		//negate
		lr.stream().filter(preda).forEach(n->{
			System.out.println(n);
		});
		System.out.println("*".repeat(50));
		lr.stream().filter(preda.negate()).forEach(System.out::println);
	}

	private static void methSelB(List<Register> lr) {
		lr.stream().limit(5).forEach(n->{
			System.out.println(n);
		});
	}
	
	private static void methSel(List<Register> lr) {
		lr.stream().sorted((a,b)->b.id()-a.id()).forEach(System.out::println);
	}
	//Granite4

	private static void methA(DbClsNew clsn) {
		Comparator<RegDetView> compr=(a,b)->a.id()-b.id();
		clsn.retView().stream().sorted(compr).forEach(n->{
			System.out.println(n);
		});
	}
}
