package gymman.tool;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

public class Tool extends BaseEntity {


    @Getter @Setter private String name;
    @Getter @Setter private String desc;
    @Getter @Setter private String numseriale;
    @Getter @Setter private Integer maintenance;


    private Tool() {}

    @Builder
    public static Tool of(
            String id,
            String name,
            String desc,
            String numseriale,
            Integer maintenance
            ) {
        Tool tool = new Tool();
        if (id!= null) {
            tool.id = id;
        }
        if(checkValue(maintenance)) {
            throw new NumberFormatException();
        }
        tool.name = name;
        tool.desc = desc;
        tool.numseriale = numseriale;
        tool.maintenance = maintenance;
        return tool;
    }


    public static boolean checkValue(int text) {
        return ((text > 12) || (text < 0 ));
    }

}
