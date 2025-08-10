package com.healthcare;

import java.time.LocalDate;

public class AppointmentSer {

	    private DoctorRepo doctorRepository;

	    // Setter for Spring injection
	    public void setDoctorRepository(DoctorRepo doctorRepository) {
	        this.doctorRepository = doctorRepository;
	    }

	    public String book(String doctorId, String dateStr) {
	        LocalDate date = LocalDate.parse(dateStr);
	        if (doctorRepository.isAvailable(doctorId, date)) {
	            return "Appointment confirmed";
	        } else {
	            return "Doctor not available";
	        }
	    }
}
