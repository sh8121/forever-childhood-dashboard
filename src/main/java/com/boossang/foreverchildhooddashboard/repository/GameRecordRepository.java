package com.boossang.foreverchildhooddashboard.repository;

import com.boossang.foreverchildhooddashboard.domain.GameRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRecordRepository extends JpaRepository<GameRecord, Long> {

}
