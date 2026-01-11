package com.zou.backend.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author Zou
 * 自动控制何时更新数据库特定字段
 */
@Component
public class TimeHandler implements MetaObjectHandler {
    @Override
    public void insertFill(MetaObject metaObject) {
        // 处理 INSERT 填充策略的字段
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "operateTime", LocalDateTime.class, LocalDateTime.now());

        // 处理 INSERT_UPDATE 填充策略的字段（在插入时也需要填充）
        this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "reportTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "processTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "completeTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "finishTime", LocalDateTime.class, LocalDateTime.now());

    }

    @Override
    public void updateFill(MetaObject metaObject) {
        // 处理 INSERT_UPDATE 填充策略的字段（在更新时填充）
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
        this.strictUpdateFill(metaObject, "reportTime", LocalDateTime.class, LocalDateTime.now());
        this.strictUpdateFill(metaObject, "processTime", LocalDateTime.class, LocalDateTime.now());
        this.strictUpdateFill(metaObject, "completeTime", LocalDateTime.class, LocalDateTime.now());
        this.strictUpdateFill(metaObject, "finishTime", LocalDateTime.class, LocalDateTime.now());


        // 注意：createTime 和 operateTime 不应该在更新时填充
    }
}
