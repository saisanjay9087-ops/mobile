package com.Mobile.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Mobile.dao.MobileDao;
import com.Mobile.entity.MobileEntity;

@Service
public class MobileService {
	@Autowired
	MobileDao md;
	private Stream<MobileEntity> collectors;

	public String postall(List<MobileEntity> a) {
		return md.postall(a);
	}

	public List<MobileEntity> getall() {
		return md.getall();

	}

	public MobileEntity get(Integer a) {

		return md.get(a);
	}

	public String get1(Integer a) {

		return md.get1(a);
	}

	public String update(MobileEntity m, Integer a) {

		return md.update(m, a);
	}

	public String single(MobileEntity m, Integer a) {

		return md.single(m, a);
	}

	public String get2() {

		return md.get2();
	}

	public int getmax() {
		List<MobileEntity> a = md.getall();

		return a.stream().map(x -> x.getPrice()).max(Comparable::compareTo).get();
	}

	public MobileEntity getmax1() {
		List<MobileEntity> a1 = md.getall();

		return a1.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	}

	public List<MobileEntity> getbrand() {
		List<MobileEntity> b = md.getall();
		return b.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
	}

	public MobileEntity getprice() {
		List<MobileEntity> c = md.getall();

		return c.stream().sorted(Comparator.comparing(MobileEntity::getPrice).reversed()).distinct().skip(1).limit(1)
				.findFirst().get();
	}

	public int getmin() {

		return md.getmin();
	}

	public List<MobileEntity> getmm(Integer a) {

		return md.getmm();
	}

	public List<MobileEntity> getm1(Integer a, Integer b) {
		return md.getm1(a, b);
	}

	public List<MobileEntity> getname(String a) {

		return md.getname(a);
	}

	public List<MobileEntity> getprice1() {

		return md.getprice1();
	}

	public List<MobileEntity> getPrice2() {

		return md.getprice2();
	}

	public List<MobileEntity> getnamee() {

		return md.getnamee();
	}

	public List<String> getname2() {

		return md.getname2();
	}

	public int getMaxii() {

		return md.maxii();
	}

	public List<Integer> getMaxx(Integer a) {

		return md.getmaxx(a);
	}

	public List<MobileEntity> getmaximum() {
		
		return md.getmaximum();
	}

	

}
