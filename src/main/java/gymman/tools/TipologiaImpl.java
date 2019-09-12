package gymman.tools;

public class TipologiaImpl implements Tipologia {

   private final String name;

   public TipologiaImpl (final String name) {
       this.name = name;
   }

    @Override
    public String getName() {
        return this.name;
   }

    @Override
    public boolean equals(final Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof TipologiaImpl)) {
            return false;
        }
        return this.name.equals(((TipologiaImpl) other).getName());
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public String toString() {
        return String.format("%s", this.name);
    }

}
