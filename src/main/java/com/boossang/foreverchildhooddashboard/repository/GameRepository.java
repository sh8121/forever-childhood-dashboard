package com.boossang.foreverchildhooddashboard.repository;

import com.boossang.foreverchildhooddashboard.domain.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {

}
