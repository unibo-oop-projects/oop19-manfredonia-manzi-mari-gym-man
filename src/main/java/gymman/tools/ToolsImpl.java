package gymman.tools;

import gymman.common.BaseEntity;

public class ToolsImpl extends BaseEntity implements Tools {

    /** Name */
    private String name;
    /** Desc tool */
    private String desc;
    /** Serial Number tool */
    private String numseriale;
    /** maintenance period */
    private int maintenance;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getNumSerial() {
        return this.numseriale;
    }

    @Override
    public String getDesc() {
        return this.desc;
    }

    @Override
    public Integer getMaintenance() {
        return this.maintenance;
    }



    @Override
    public boolean isActive() {
        return false;
    }

    public ToolsImpl(String name, String desc, String numseriale, int maintenance) {
        this(null, name, desc, numseriale, maintenance);
    }

    public ToolsImpl(String id, String name, String desc, String numseriale, int maintenance) {
        if (id != null) {
            this.id = id;
        }
        this.name = name;
        this.desc = desc;
        this.numseriale = numseriale;
        this.maintenance = maintenance;
        if(!checkValue(this.maintenance)) {
            throw new NumberFormatException();
        }
    }

    public boolean checkValue(int text) {
        try {
            if(!(text > 12) || (text < 0 )){
                return true;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        return false;
   }




}
