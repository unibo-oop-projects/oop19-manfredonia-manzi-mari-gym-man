package model;

public class MetricWithTimer implements Metric{
	
	private int minutes;
	
	MetricWithTimer(int min){
		this.minutes = min;
	}

	public int getMinutes() {
		return minutes;
	}

	public void setMinutes(int minutes) {
		this.minutes = minutes;
	}
	
}

