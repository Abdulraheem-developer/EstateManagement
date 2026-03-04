package data.models.repositories;

import data.models.Residents;

import java.util.List;

public interface ResidentRepo {
    int count();
    Residents findById(int id);
    Residents findByObject(Residents repository);
    Residents save(Residents repository);
    void deleteAll(Residents repository);
    void deleteByObject(int id);
    void delete(int id);
    List<Residents> findAll();

}
