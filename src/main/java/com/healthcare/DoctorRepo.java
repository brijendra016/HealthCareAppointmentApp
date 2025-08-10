package com.healthcare;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DoctorRepo {
	
	private Map<String, List<LocalDate>> doctorSchedule;
	
	public DoctorRepo() {
		doctorSchedule = new HashMap<>();
		doctorSchedule.put("DOC101", Arrays.asList(LocalDate.of(2025, 4, 10), LocalDate.of(2025, 4, 12)));
		doctorSchedule.put("DOC102", Arrays.asList(LocalDate.of(2025, 4, 11))); 
	}
	public boolean isAvailable(String doctorId, LocalDate date) {
        return doctorSchedule.containsKey(doctorId) && doctorSchedule.get(doctorId).contains(date);
	
	}


}
