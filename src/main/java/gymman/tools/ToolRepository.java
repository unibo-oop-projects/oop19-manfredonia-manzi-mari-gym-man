package gymman.tools;

import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

public interface ToolRepository extends Repository<Tools> {
    Optional<Tools> getByName(String name);
    List<Tools> searchByName(String name);
}
