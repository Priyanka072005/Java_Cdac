package com.vehicle;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class Program {
	
	//read the vehicles
	public static void readVehicle() {
		
		List<Vehicle> list = new ArrayList<>();
		try(FileInputStream fin = new FileInputStream("Vehicles.db")){
			try(BufferedInputStream bin = new BufferedInputStream(fin)){
				try(DataInputStream din = new DataInputStream(bin)){ 
					while(true) {
						Vehicle v = new Vehicle();
						v.setVehicleId(din.readInt());
						v.setModel(din.readUTF());
						v.setType(din.readUTF());
						v.setPrice(din.readDouble());
						list.add(v);
					}
				}//din closed
			}//bin closed
		}//fin closed
		catch(Exception e) {
			
		}
		System.out.println("Sort by price");
		list.sort((x,y) -> -Double.compare(x.getPrice(), y.getPrice()));
		list.forEach(e -> System.out.println(e));
	}
	
	//write the vehicles
	public static void writeVehicles() {
		List<Vehicle> list = new ArrayList<>();
		list.add(new Vehicle(1, "ID.4", "SUV", 40000));
		list.add(new Vehicle(2, "ID.Buzz", "Van", 50000));
		list.add(new Vehicle(3, "ID.3", "Hatchback", 35000));
		list.add(new Vehicle(4, "ID.S", "Suzuki",-55000));
			
		try(FileOutputStream fout = new FileOutputStream("Vehicles.db")){
			try(BufferedOutputStream bout = new BufferedOutputStream(fout)){
				try(DataOutputStream dout = new DataOutputStream(fout)){
					for(Vehicle v : list) {
						if(v.getPrice() > 0) {
							dout.writeInt(v.getVehicleId());
							dout.writeUTF(v.getModel());
							dout.writeUTF(v.getType());
							dout.writeDouble(v.getPrice());
						}
					}
				}//dout closed
			}//bout closed
				System.out.println("Vehicles saved");
		}//fout closed
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}

	
	public static void main(String[] args) {
		writeVehicles();
		readVehicle();
		
				
		
	}
	
	
	
	
}
