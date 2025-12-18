package h1;

import java.util.Arrays;
import java.util.ArrayList;


public class PrioListe {
	ArrayList<Patient> myList = new ArrayList<>();

	public void addPatient(Patient p) {
		int prio = p.prio;
		int i = 0;
		while(i<myList.size() && prio<myList.get(i).prio) {
			i++;
		}
		myList.add(i,p);
	}


}
