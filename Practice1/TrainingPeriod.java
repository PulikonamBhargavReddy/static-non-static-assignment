package com.Practice1;

public class TrainingPeriod {
	static void trainingTiming(String trainerName, int hoursPerDay, int days) {
        int totalHours = hoursPerDay * days;
        System.out.println("Trainer Name: " + trainerName);
        System.out.println("Hours per Day: " + hoursPerDay);
        System.out.println("Days: " + days);
        System.out.println("Total Training Hours: " + totalHours);
	}

	public static void main(String[] args) {
		trainingTiming("Ravi Sir",3,180);
		

	}

}
