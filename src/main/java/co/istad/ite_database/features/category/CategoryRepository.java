package co.istad.ite_database.features.category;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {
    Boolean existsByName(String name);

    Page<Category> findCategoriesByParentCategoryId(Integer categoryParentId, Pageable pageable);
    Page<Category> findByIsDeleteFalse(Pageable pageable);
}
