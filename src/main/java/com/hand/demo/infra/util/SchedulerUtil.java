package com.hand.demo.infra.util;

import com.hand.demo.infra.constant.Email;
import org.hzero.boot.scheduler.infra.annotation.JobHandler;
import org.hzero.boot.scheduler.infra.enums.ReturnT;
import org.hzero.boot.scheduler.infra.handler.IJobHandler;
import org.hzero.boot.scheduler.infra.tool.SchedulerTool;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

/**
 * @author
 * @since 2025-08-01 10:33:01
 */
@JobHandler("TEST-TYY")
public class SchedulerUtil implements IJobHandler {
    @Autowired
    private EmailUtil emailUtil;

    @Override
    public ReturnT execute(Map<String, String> map, SchedulerTool tool) {
        tool.updateProgress(1, "任务开始...");

        // TODO 任务执行阶段1
       // emailUtil.email("register",0,"小","以");
         emailUtil.email("view",1,"小","以");
        tool.updateProgress(50, "任务执行50%...");

        // TODO 任务执行阶段2

        tool.updateProgress(100, "任务执行完毕...");
        tool.info("任务执行完毕了...");
        return ReturnT.SUCCESS;
    }

    @Override
    public void onCreate(SchedulerTool tool) {
        tool.info("任务执行前置onCreate...");
    }

    @Override
    public void onException(SchedulerTool tool) {
        tool.info("任务执行错误onException...");
    }

    @Override
    public void onFinish(SchedulerTool tool, ReturnT returnT) {
        tool.info("任务执行完毕onFinish...");
    }
}
