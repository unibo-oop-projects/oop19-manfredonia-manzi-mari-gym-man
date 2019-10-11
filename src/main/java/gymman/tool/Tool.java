package gymman.tool;

import gymman.common.BaseEntity;
import gymman.customers.InvalidValueException;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

public class Tool extends BaseEntity {


    @Getter @Setter private String name;
    @Getter @Setter private String desc;
    @Getter @Setter private String numseriale;
    @Getter @Setter private Integer maintenance;

    /**
     * The Class ToolImpl.
     */

    private Tool() {}

    @Builder
    public static Tool of(
            String id,
            String name,
            String desc,
            String numseriale,
            Integer maintenance
            ) throws InvalidValueException {
        Tool tool = new Tool();
        if (id!= null) {
            tool.id = id;
        }
        if(checkValue(maintenance)) {
            throw new NumberFormatException("maintenance");
        }
        if(!isNameValueValid(name)) {
            throw new InvalidValueException("nome");
        }
        tool.name = name;
        tool.desc = desc;
        tool.numseriale = numseriale;
        tool.maintenance = maintenance;
        return tool;
    }

    private static boolean isNameValueValid(String name) {
        return name.trim().matches("[a-zA-Z]*");
    }

    public static boolean checkValue(int text) {
        return ((text > 12) || (text < 0 ));
    }

}
