package gymman.tools;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class ToolsRepositoryImpl extends MemoryRepository<Tools> implements ToolRepository {


    @Override
    public void add(Tools tools) throws DuplicateEntityException {
        Optional<Tools> existing = this.items.stream()
            .filter(e -> e.getName().equals(tools.getName()) && e.getNumSerial().equals(tools.getNumSerial()) && !e.getId().equals(tools.getId()))
            .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(tools.toString(), existing.get().toString());
        }
        super.add(tools);
    }


    @Override
    public List<Tools> searchByName(String name) {
        return this.items.stream()
            .filter(e -> e.getName().contains(name))
            .collect(Collectors.toList());
    }

    @Override
    public Optional<Tools> getByName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst();
    }
}
