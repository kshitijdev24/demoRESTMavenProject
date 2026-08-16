package com.kj.demoRESTproject;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("aliens")
public class AlienResource 
{
   @GET
   public Alien getAlien()
   {
	   Alien a1 = new Alien();
	   a1.setName("Kshitij");
	   a1.setPoints(60);
	   
	   return a1;;
   }
}
