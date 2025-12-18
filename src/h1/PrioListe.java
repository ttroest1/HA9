package h1;

import java.util.ArrayList;


public class PrioListe {
	ArrayList<Patient> myList = new ArrayList<>();

	public void addPatient(Patient p) {
		int prio = p.prio;
		int i = 0;
		while(i<myList.size() && prio>myList.get(i).prio) {
			i++;
		}
		myList.add(i,p);
	}

	public Patient getNextPatient() {
		if(myList.isEmpty()) {
			return null;
		}
		Patient p = myList.get(0);
		myList.remove(0);
		return p;
	}
	
	public int getPosition(Patient p) {
		int position=0;
		for(Patient i:myList) {	
			if(i==p) {
				return position;
			}
			position++;
		}
		return -1;
	}
		
}
