package com.clawyn.demomeal.dal.repositories;

import com.clawyn.demomeal.dl.entities.MealPlan;
import com.clawyn.demomeal.dl.entities.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface MealPlanRepository extends JpaRepository<MealPlan, Long>, JpaSpecificationExecutor<MealPlan> {
    Optional<MealPlan> findById(Long id);
    boolean existsById(Long id);
    List<MealPlan> findByIsOpen (boolean isOpen);

}
