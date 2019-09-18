package gymman.tools;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    private List<Type> type;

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

    public ToolsImpl(String name, String desc, String numseriale, int maintenance, List<Type> type) {
        this.name = name;
        this.desc = desc;
        this.numseriale = numseriale;
        this.maintenance = maintenance;
        this.type = type;

    }



    public boolean hasTipologia(final Type tipologia) {
        return this.type.contains(tipologia);
    }

    public void addTipologia(final Type tipologia) {
        this.type.add(tipologia);
    }

    public void removeTipologia(final Type tipologia) {
        this.type.remove(tipologia);
    }

    public Set<Type> getTipologia() {
        return new HashSet<Type>(this.type);
    }
}
