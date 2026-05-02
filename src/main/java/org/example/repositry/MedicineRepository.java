package org.example.repositry;
import jakarta.transaction.Transactional;
import org.example.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine,Integer> {
    @Query("SELECT m FROM Medicine m WHERE m.name = :medName")
    List<Medicine> findMedicinesByName(@Param("medName") String medName);

    @Query("SELECT m FROM Medicine m WHERE m.company.name = :comName")
    List<Medicine> findMedicinesByCompany(@Param("comName") String comName);

    @Modifying
    @Transactional
    @Query("UPDATE Medicine m SET m.price = :newPrice WHERE m.id = :id")
    void updateMedicinePrice(@Param("id")int id, @Param("newPrice") int newPrice);

    @Modifying
    @Transactional
    @Query("DELETE FROM Medicine m WHERE m.company.id = :id")
    void deleteMedicinesByCompanyId(@Param("id") int id);

    @Modifying
    @Transactional
    @Query("DELETE FROM Medicine m WHERE m.company.name = :name")
    void deleteMedicinesByCompanyName(@Param("name") String name);
}
