package gymman.tools;

import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class ToolsRepositoryImpl extends MemoryRepository<Tools> {

    @Override
    public void add(Tools tools) throws DuplicateEntityException {
        Optional<Tools> existing = this.items.stream()
            .filter(e -> e.getName().equals(tools.getName()) && !e.getNumSerial().equals(tools.getNumSerial()))
            .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(tools.toString(), existing.toString());
        }
        super.add(tools);
    }

    public Optional<Tools> getbyName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst();
    }
}
