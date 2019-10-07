package gymman.customers;

public class InvalidValueException extends Exception {

    /**
     *
     */
    private static final long serialVersionUID = 346125632221120511L;

    public InvalidValueException(String entity) {
        super(String.format("Inserito valore non valido nel campo '%s'", entity));
    }

}
