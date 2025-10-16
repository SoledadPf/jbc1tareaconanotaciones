package edu.cibertec.repository.impl;

import edu.cibertec.entity.Animal;
import edu.cibertec.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

@Repository
public class AnimalRepositoryImpl implements AnimalRepository {

    private final Animal animal;

    public AnimalRepositoryImpl(@Qualifier("gato") Animal animal) {
        this.animal = animal;
    }

    @Override
    public Animal obtenerAnimal() {
        return animal;
    }
}
