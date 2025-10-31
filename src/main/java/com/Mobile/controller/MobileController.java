package com.Mobile.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Mobile.entity.MobileEntity;
import com.Mobile.service.MobileService;

@RestController
@RequestMapping(value = "/mob/api")
public class MobileController {
	@Autowired
	MobileService ms;

	@PostMapping(value = "/postvalue")
	public String postall(@RequestBody List<MobileEntity> a) {
		return ms.postall(a);
	}

	@GetMapping(value = "/getvalue")
	public List<MobileEntity> getall() {
		return ms.getall();
	}

	@GetMapping(value = "/getvalue1/{a}")
	public MobileEntity get(@PathVariable Integer a) {
		return ms.get(a);
	}

	@DeleteMapping(value = "/deletevalue/{a}")
	public String get1(@PathVariable Integer a) {
		return ms.get1(a);
		
	}

	@PutMapping(value = "/updatevalue/{a}")
	public String update(@RequestBody MobileEntity m, @PathVariable Integer a) {
		return ms.update(m, a);
	}

	@PatchMapping(value = "/singlevalue/{a}")
	public String single(@RequestBody MobileEntity m, @PathVariable Integer a) {
		return ms.single(m, a);
	}

	@DeleteMapping(value = "/deleteevalue")
	public String get2() {
		return ms.get2();
	}

	@GetMapping("/max")
	public int getmax() {
		return ms.getmax();
	}

	@GetMapping("/max1")
	public MobileEntity getmax1() {
		return ms.getmax1();
	}

	@GetMapping("/sort")
	public List<MobileEntity> getbrand() {
		return ms.getbrand();
	}

	@GetMapping("/max2")
	public MobileEntity getprice() {
		return ms.getprice();
	}

	@GetMapping("/getmin")
	public int getmin() {
		return ms.getmin();

	}

	@GetMapping("/getm/{a}")
	public List<MobileEntity> getmm(@PathVariable Integer a) {
		return ms.getmm(a);
	}

	@GetMapping("/getm1/{a}/{b}")
	public List<MobileEntity> getm1(@PathVariable Integer a, @PathVariable Integer b) {
		return ms.getm1(a, b);
	}

	@GetMapping("/getname")
	public List<MobileEntity> getname(@RequestParam String a) {
		return ms.getname(a);
	}

	@GetMapping("/maxx")
	public List<MobileEntity> getprice1() {
		return ms.getprice1();
	}

	@GetMapping("/maxxx")
	public List<MobileEntity> getprice2() {
		return ms.getPrice2();
	}

	@GetMapping("/namee")
	public List<MobileEntity> getnamee() {
		
		return ms.getnamee();
	}

	@GetMapping("/name2")
	public List<String> getname2() {
		return ms.getname2();
	}

	@GetMapping("/maxii")
	public int getmaxii() {
		return ms.getMaxii();
	}
	@GetMapping("/maxxxx/{a}")
	public List<Integer> getmaxx(@PathVariable Integer a) {
		return ms.getMaxx(a);
	}
	@GetMapping("/maximum")
	public List<MobileEntity> getmaximum() {
		return ms.getmaximum();
	}
	@GetMapping("/sai")
	public String getName() {
		return "sann";
	}
	
}
