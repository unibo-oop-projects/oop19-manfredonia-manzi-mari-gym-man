package gymman.fitness;

import static gymman.fitness.Category.Type.*;

import java.util.*;

public enum Category {

	CARDIO(ENDURANCE, "Cardio"),
	CORE(ENDURANCE, "Core"),
	FULL_BODY(STRENGTH, "Full body"),
	FUNCTIONAL_TRAINING(STRENGTH, "Functional training"),
	OWN_BODY_WEIGHT(STRENGTH, "Own body weight"),
	STRETCHING(BALANCE, "Stretching"),
	TONING(BALANCE, "Toning");


	private final Type type;
	private final String actualName;

	private Category(final Type type, final String actualName){
		this.type = type;
		this.actualName = actualName;
	}

	public Type getType(){
		return this.type;
	}

	@Override
	public String toString(){
		return this.actualName;
	}


	public enum Type {

		ENDURANCE("Endurance"),
		STRENGTH("Strength"),
		BALANCE("Balance"),
		FLEXIBILITY("Flwxibility");

	    private final String type;

        private Type(final String typeName) {
            this.type = typeName;
        }

        public List<Category> getCategories() {
            final ArrayList<Category> list = new ArrayList<>();
            for (final Category c : Category.values()) {
                if (c.getType() == this) {
                    list.add(c);
                }
            }
            return list;
        }

        @Override
        public String toString() {
            return this.type;
        }
    }
}

