package io.github.jijiucha.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrashModClient implements ClientModInitializer {

    private boolean hasRun = false;
    public static final String MOD_ID = "minecraft-crash";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (hasRun) return;
            hasRun = true;

            try {
                // 修改字符串可以改变打开的网页
                String url = "https://jijiucha.github.io/activity.html";
                Util.getPlatform().openUri(url);
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            // 修改日志
            LOGGER.error("这个错误是由minecraft-crash Mod故意触发的");
            LOGGER.error("不出意外你的设备已经开始下载原神了");
            
            
            //改为false可以不触发崩溃
            if (true) {
                Object obj = null;
                obj.toString();
            }
        });
    }
}