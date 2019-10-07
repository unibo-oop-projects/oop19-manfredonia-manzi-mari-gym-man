package gymman.tool;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class ToolRepository extends MemoryRepository<Tool> {


    @Override
    public void add(Tool tool) throws DuplicateEntityException {
        Optional<Tool> existing = this.items.stream()
            .filter(e -> e.getName().equals(tool.getName()) && e.getNumseriale().equals(tool.getNumseriale()) && !e.getId().equals(tool.getId()))
            .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(tool.toString(), existing.get().toString());
        }
        super.add(tool);
    }

    public Optional<Tool> getByName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst();
    }

    public List<Tool> searchByName(String name) {
        return this.items.stream()
            .filter(e -> e.getName().contains(name))
            .collect(Collectors.toList());
    }
}
