package gymman.fitness;

import java.util.*;
import java.util.stream.*;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class TrainingProgramPlanTepositoryImpl extends MemoryRepository<TrainingProgram> implements TrainingProgramPlanRepository {

    @Override
    public Optional<TrainingProgram> getByKey(int key) {
        return this.items.stream()
                .filter(e -> e.getKey() == key)
                .findFirst();
    }

    @Override
    public Set<TrainingProgram> getByUsername(String username) {
        return  this.items.stream()
                    .filter(e -> e.getCustomer().getUsername().equals(username))
                    .collect(Collectors.toSet());
    }

    @Override
    public boolean thereIsKey(int key) {
        return this.items.stream()
                .filter(e -> e.getKey() == key)
                .findFirst().isPresent();
    }

    /* (non-Javadoc)
     * @see model.MemoryRepository#add(model.Entity)
     */
    @Override
    public void add(TrainingProgram program) throws DuplicateEntityException {
        Optional<TrainingProgram> existing = this.items.stream()
            .filter(e -> e.getKey() == program.getKey())
            .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(program.toString(), existing.toString());
        }
        super.add(program);
    }


}