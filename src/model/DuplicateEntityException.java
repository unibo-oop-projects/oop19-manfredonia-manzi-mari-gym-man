package model;

// TODO: Auto-generated Javadoc
/**
 * The Class DuplicateEntityException.
 */
public class DuplicateEntityException extends Exception {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 270211175010120511L;

    /**
     * Instantiates a new duplicate entity exception.
     *
     * @param newEntity the new entity
     * @param existingEntity the existing entity
     */
    public DuplicateEntityException(String newEntity, String existingEntity) {
        super(String.format("Tried to add '%s' but '%s' already exists", newEntity, existingEntity));
    }
}
