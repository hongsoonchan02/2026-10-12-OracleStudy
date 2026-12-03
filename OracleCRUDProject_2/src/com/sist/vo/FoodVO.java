package com.sist.vo;
/*
 * no       NUMBER PRIMARY KEY,
	    name     VARCHAR2(100) NOT NULL,
	    type     VARCHAR2(200) NOT NULL,
	    phone    VARCHAR2(20) NOT NULL,
	    address  VARCHAR2(500) NOT NULL,
	    price    VARCHAR2(30),
	    score    NUMBER(2,1),
	    theme    CLOB NOT NULL,
	    time     VARCHAR2(50),
	    reserve  VARCHAR2(100),
	    parking  VARCHAR2(100) NOT NULL,
	    content  CLOB NOT NULL,
	    poster   VARCHAR2(260) NOT NULL,
	    images   CLOB,
	    hit      NUMBER DEFAULT 0
 */

public class FoodVO {
   private int no,hit;
   private String name,type,phone,address,price,theme,time,reserve,parking,content,poster,images;
   private double score;
   public int getNo() {
	return no;
   }
   public void setNo(int no) {
	this.no = no;
   }
   public int getHit() {
	return hit;
   }
   public void setHit(int hit) {
	this.hit = hit;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public String getType() {
	return type;
   }
   public void setType(String type) {
	this.type = type;
   }
   public String getPhone() {
	return phone;
   }
   public void setPhone(String phone) {
	this.phone = phone;
   }
   public String getAddress() {
	return address;
   }
   public void setAddress(String address) {
	this.address = address;
   }
   public String getPrice() {
	return price;
   }
   public void setPrice(String price) {
	this.price = price;
   }
   public String getTheme() {
	return theme;
   }
   public void setTheme(String theme) {
	this.theme = theme;
   }
   public String getTime() {
	return time;
   }
   public void setTime(String time) {
	this.time = time;
   }
   public String getReserve() {
	return reserve;
   }
   public void setReserve(String reserve) {
	this.reserve = reserve;
   }
   public String getParking() {
	return parking;
   }
   public void setParking(String parking) {
	this.parking = parking;
   }
   public String getContent() {
	return content;
   }
   public void setContent(String content) {
	this.content = content;
   }
   public String getPoster() {
	return poster;
   }
   public void setPoster(String poster) {
	this.poster = poster;
   }
   public String getImages() {
	return images;
   }
   public void setImages(String images) {
	this.images = images;
   }
   public double getScore() {
	return score;
   }
   public void setScore(double score) {
	this.score = score;
   }
   
}
