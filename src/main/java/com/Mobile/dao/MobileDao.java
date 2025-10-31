package com.Mobile.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Mobile.Repository.MobileRepository;
import com.Mobile.entity.MobileEntity;

@Repository
public class MobileDao {
	@Autowired
	MobileRepository mr;

	public String postall(List<MobileEntity> a) {
		mr.saveAll(a);
		return "save succesfully";
	}

	public List<MobileEntity> getall() {
		return mr.findAll();

	}

	public MobileEntity get(Integer a) {

		return mr.findById(a).orElse(null);
	}

	public String get1(Integer a) {
		mr.deleteById(a);
		return "delete succesfully";
	}

	public String update(MobileEntity m, Integer a) {
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		mr.save(x);

		return "updated Succesfuly";
	}

	public String single(MobileEntity m, Integer a) {
		MobileEntity x1 = mr.findById(a).get();
		x1.setBrand(m.getBrand());
		mr.save(x1);
		return "single field updated";
	}

	public String get2() {
		mr.deleteAll();
		return "delete sucesfully";
	}

	public int getmin() {

		return mr.getmin();
	}

	public List<MobileEntity> getmm() {

		return mr.getmm();
	}

	public List<MobileEntity> getm(Integer a) {

		return mr.getm(a);
	}

	public List<MobileEntity> getm1(Integer a, Integer b) {

		return mr.getm1(a, b);
	}

	public List<MobileEntity> getname(String a) {

		return mr.getname(a);
	}

	public List<MobileEntity> getprice1() {

		return mr.getPrice1();
	}

	public List<MobileEntity> getprice2() {

		return mr.getPrice2();
	}

	public List<MobileEntity> getnamee() {

		return mr.getnamee();
	}

	public List<String> getname2() {

		return mr.getName2();
	}

	public int maxii() {

		return mr.getMaxii();
	}

	public List<Integer> getmaxx(Integer a) {

		return mr.getMaxx(a);
	}

	public List<MobileEntity> getmaximum() {
		
		return mr.getmaximum();
	}

	

}
