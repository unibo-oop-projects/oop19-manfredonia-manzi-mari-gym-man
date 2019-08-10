package model;

import static model.Activity.Type.*;
import java.util.*;

public enum Activity {
	
	CARDIO(ENDURANCE, "cardio"),
	CORE(ENDURANCE, "core"),
	FULL_BODY(STRENGTH, "full_body"),
	FUNCTIONAL_TRAINING(STRENGTH, "functional_training"),
	OWN_BODY_WEIGHT(STRENGTH, "oun_body_weight"),
	STRETCHING(BALANCE, "stretching"),
	TONING(BALANCE, "toning");

	
	private final Type type;
	private final String actualName;
	
	private Activity(final Type type, final String actualName){
		this.type = type;
		this.actualName = actualName;
	}

	public Type getType(){
		return this.type;
	}
	
	public String toString(){
		return this.actualName;
	}
	
	
	enum Type {
		ENDURANCE, STRENGTH, BALANCE, FLEXIBILITY;
		
		public List<Activity> getActivities(){
			final ArrayList<Activity> list=new ArrayList<>();
			for (final Activity a: Activity.values()){
				if (a.getType()==this){
					list.add(a);
				}
			}
			return list;
		}
	}
 }

