package com.kj.demoRESTproject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.sql.*;

public class AlienRepository {
   List<Alien> aliens;
   
   Connection conn= null;
   
   public AlienRepository() {

	   
   }
   
   public List<Alien> getAliens(){
	   return aliens;
   }
   
   public Alien getAlien(int id) {
	   
	   for(Alien a: aliens)
	   {
		   if(a.getId()==id) return a;
	   }
	   return null;
   }
   
   public void create(Alien a) {
	   aliens.add(a);
   }
   
   
}
