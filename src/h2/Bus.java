package h2;

import java.util.ArrayList;

public class Bus {
	
	ArrayList<Passenger> passengers;
	public Bus() {
		passengers=new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	
	private void exitBus() {
		for(int i=passengers.size()-1; i>=0;i--) {
			Passenger p = passengers.get(i);
			if(p.planned==p.visited) {
				passengers.remove(i);
			}
		}
	}
	public void nextStop(Passenger[] boarding) {
		for(Passenger p:passengers) {
			p.visited+=1;
		}
		exitBus();
		if(boarding!=null) {
			for(Passenger b:boarding) {
				enterBus(b);
			}
		}
	}
	public void nextStop() {
		nextStop(null);
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> removed = new ArrayList<>();
		for(int i=passengers.size()-1; i>=0;i--) {
			Passenger p = passengers.get(i);
			if(!p.ticket) {
				removed.add(0,p);
				passengers.remove(i);
			}
		}
		return removed;
	}
	
	public void transferPassengers(Bus otherBus,String[] passengerNames) {
		for (int i = passengers.size()-1;i>=0;i--) {
			Passenger p = passengers.get(i);
			for(String name:passengerNames) {
				if(p.name.equals(name)) {
					passengers.remove(i);
					otherBus.enterBus(p);
					break;
				}
			}
		}
	}
}




