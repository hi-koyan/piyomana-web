package com.piyomana.piyomana_web.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "action_logs")
@Data
public class ActionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 💡 actionTime を「開始日時」として明確化（カレンダーの表示開始位置になります）
    private LocalDateTime startTime;

    // 💡 追加：終了日時（睡眠や外出など、時間の幅がある行動用。ミルクならstartTimeと同じでOK）
    private LocalDateTime endTime;

    // 行動タイプ（例: MILK, DIAPER, SLEEP など、半角英数字の定数にしておくとJavaScript側で扱いやすくなります）
    private String actionType;

    // 💡 追加：量や数値（ミルクの「200」ml、体重の「5.2」kg などを入れる用）
    private Integer actionValue;

    // メモ・詳細
    private String memo;
}