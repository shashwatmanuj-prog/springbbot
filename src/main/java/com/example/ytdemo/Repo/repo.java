package com.example.ytdemo.Repo;

import com.example.ytdemo.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface repo extends JpaRepository<Person,Long> {

}
