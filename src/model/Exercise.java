package model;

public class Exercise implements ExercisePlan{
	
	private String name;
	private int nrSets;
	private int weight;
	private int repetions;
	private Activity activity;
	private Execution execution;
	

	
	public Exercise(int nrSets, int weight, int repetions, String name) {
		this.nrSets = nrSets;
		this.weight = weight;
		this.repetions = repetions;
		this.name = name;
	}
	

	public int getNrSets() {
		return this.nrSets;
	}
	
	@Override
	public void setNrSets(int nrS) {
		this.nrSets = nrS;
	}
	
	public int getWeight() {
		return this.weight;
	}
	
	@Override
	public void setWeight(int we) {
		this.weight = we;
	}
	
	public int getNrRepetions() {
		return this.repetions;
	}
	
	@Override
	public void setNrRepetions(int nrRe) {
		this.repetions = nrRe;
	}
	
	public String getName() {
		return this.name;
	}
	
	@Override
	public void setName(String name) {
		this.name = name;
	}

}
