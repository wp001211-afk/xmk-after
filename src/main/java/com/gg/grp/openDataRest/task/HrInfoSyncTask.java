package com.gg.grp.openDataRest.task;

import com.gg.grp.openDataRest.service.HrInfoGrtxfsEntityService;
import com.gg.grp.openDataRest.service.HrInfoMidEntityService;
import lombok.RequiredArgsConstructor;
import org.assertj.core.api.FactoryBasedNavigableListAssert;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: WangPeng
 * @createTime: 2026/01/27 10:55
 * @description: 人事信息同步定时任务
 * @version: v1.0
 */
@Component
@Configuration
@EnableScheduling
@RequiredArgsConstructor
public class HrInfoSyncTask {

    private final HrInfoMidEntityService hrInfoMidEntityService;
    private final HrInfoGrtxfsEntityService hrInfoGrtxfsEntityService;

    /**
     * 定时执行全量更新任务 - 每天凌晨2点执行
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void fullUpdateHrInfoTask() {
        System.out.println("开始执行人事信息全量同步任务...");
        try {
            Map<String, String> params = new HashMap<>();
            // 可以在这里添加特定的查询参数
            int count = hrInfoMidEntityService.fullUpdate(params);
            System.out.println("人事信息全量同步任务完成，更新了 " + count + " 条记录");
        } catch (Exception e) {
            System.err.println("人事信息全量同步任务失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 定时执行增量更新任务 - 每小时执行一次
     */
//    @Scheduled(cron = "0 0 * * * ?")
    public void incrementalUpdateHrInfoTask() {
        System.out.println("开始执行人事信息增量同步任务...");
        try {
            Map<String, String> params = new HashMap<>();
            // 可以在这里添加特定的查询参数
            int count = hrInfoMidEntityService.incrementalUpdate(params);
            System.out.println("人事信息增量同步任务完成，更新了 " + count + " 条记录");
        } catch (Exception e) {
            System.err.println("人事信息增量同步任务失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 定时执行全量更新任务 - 每天凌晨2点执行
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void fullUpdateHrInfoGrtxfsTask() {
        System.out.println("开始执行人事通讯信息全量同步任务...");
        try {
            Map<String, String> params = new HashMap<>();
            // 可以在这里添加特定的查询参数
            int count = hrInfoGrtxfsEntityService.fullUpdate(params);
            System.out.println("人事通讯信息全量同步任务完成，更新了 " + count + " 条记录");
        } catch (Exception e) {
            System.err.println("人事通讯信息全量同步任务失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 定时执行增量更新任务 - 每小时执行一次
     */
//    @Scheduled(cron = "0 0 * * * ?")
    public void incrementalUpdateHrInfoGrtxfsTask() {
        System.out.println("开始执行人事通讯信息增量同步任务...");
        try {
            Map<String, String> params = new HashMap<>();
            // 可以在这里添加特定的查询参数
            int count = hrInfoGrtxfsEntityService.incrementalUpdate(params);
            System.out.println("人事通讯信息增量同步任务完成，更新了 " + count + " 条记录");
        } catch (Exception e) {
            System.err.println("人事通讯信息增量同步任务失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
