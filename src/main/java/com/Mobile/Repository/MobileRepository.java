package com.Mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Mobile.entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity, Integer> {
	@Query(value = "select min(price) from mobiledb.mobiletable", nativeQuery = true)
	int getmin();

	@Query(value = "select * from mobiletable where price=50000", nativeQuery = true)
	List<MobileEntity> getmm();

	@Query(value = "select * from mobiletable where price=?1", nativeQuery = true)
	List<MobileEntity> getm(Integer a);

	@Query(value = "select * from mobiletable where price BETWEEN ?1 and ?2", nativeQuery = true)
	List<MobileEntity> getm1(Integer a, Integer b); 

	@Query(value = "select * from mobiletable where brand=?1", nativeQuery = true)
	List<MobileEntity> getname(String a);

	@Query(value = "select * from mobiletable where price=(select max(price) from mobiletable)", nativeQuery = true)
	List<MobileEntity> getPrice1();

	@Query(value = "select * from mobiletable where price Like '%0'", nativeQuery = true)
	List<MobileEntity> getPrice2();

	@Query(value = "select * from mobiletable where price Like '%a'", nativeQuery = true)
	List<MobileEntity> getnamee();

	@Query("select e.brand from MobileEntity e")
	List<String> getName2();

	@Query("select max(e.price) from MobileEntity e")
	public int getMaxii();

	@Query("select e.price from MobileEntity e where e.price=:a")
	List<Integer> getMaxx(@Param("a")Integer a);
	
	@Query(value = "select * from mobiletable Having price=(select sum(price) from mobiletable)", nativeQuery = true)
	List<MobileEntity>getmaximum();

	
	
	
	

}
