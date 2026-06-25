package com.piyomana.piyomana_web.repository;

import com.piyomana.piyomana_web.model.ActionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public interface ActionLogRepository extends JpaRepository<ActionLog, Long> {
    List<ActionLog> findAllByOrderByStartTimeDesc();

    // 💡【新規追加】全データを高速に物理削除する
    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE action_logs", nativeQuery = true)
    void truncateTable();
}