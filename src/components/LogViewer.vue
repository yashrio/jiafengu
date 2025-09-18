<template>
    <div class="log-viewer">
        <div class="log-header">
            <h3>应用日志</h3>
            <button @click="clearLogs">清空日志</button>
            <button @click="refreshLogs">刷新日志</button>
        </div>
        <div class="log-content" ref="logContent">
            <div v-for="(log, index) in displayedLogs" :key="index" class="log-entry">
                {{ log }}
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue';

const logs = ref<string[]>([]);
const displayedLogs = ref<string[]>([]);
const logContent = ref<HTMLElement | null>(null);
const logFilePath = ref<string>('');

// 获取日志文件路径
const getLogFilePath = () => {
    // 在Android环境中，日志文件位于应用的外部存储目录
    return '/sdcard/Android/data/com.jiafengu2026.main/files/logs/tauri_app_log.txt';
};

// 读取日志文件
const readLogFile = async () => {
    try {
        logFilePath.value = getLogFilePath();
        // 注意：在实际的Tauri应用中，你需要使用Tauri的文件系统API来读取文件
        // 这里只是一个示例，实际实现可能需要调整
        console.log('尝试读取日志文件:', logFilePath.value);

        // 模拟日志数据
        const mockLogs = [
            '[2023-01-01 10:00:00.000] 应用启动',
            '[2023-01-01 10:00:01.000] MainActivity onCreate started',
            '[2023-01-01 10:00:02.000] MainActivity onCreate completed',
            '[2023-01-01 10:00:03.000] Vue组件挂载',
            '[2023-01-01 10:00:04.000] 页面渲染完成'
        ];

        logs.value = mockLogs;
        displayedLogs.value = [...mockLogs].reverse(); // 最新的日志在前面

        // 滚动到底部
        setTimeout(() => {
            if (logContent.value) {
                logContent.value.scrollTop = logContent.value.scrollHeight;
            }
        }, 100);
    } catch (error) {
        console.error('读取日志文件失败:', error);
    }
};

// 清空日志
const clearLogs = () => {
    logs.value = [];
    displayedLogs.value = [];
};

// 刷新日志
const refreshLogs = () => {
    readLogFile();
};

// 定时刷新日志
let refreshInterval: number | null = null;

onMounted(() => {
    readLogFile();
    refreshInterval = window.setInterval(refreshLogs, 5000); // 每5秒刷新一次
});

onUnmounted(() => {
    if (refreshInterval) {
        clearInterval(refreshInterval);
    }
});
</script>

<style scoped>
.log-viewer {
    margin: 20px 0;
    border: 1px solid #ccc;
    border-radius: 5px;
    background-color: #f9f9f9;
}

.log-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 10px;
    background-color: #e0e0e0;
    border-bottom: 1px solid #ccc;
}

.log-header h3 {
    margin: 0;
}

.log-header button {
    margin-left: 10px;
    padding: 5px 10px;
    border: 1px solid #999;
    background-color: #fff;
    border-radius: 3px;
    cursor: pointer;
}

.log-header button:hover {
    background-color: #e9e9e9;
}

.log-content {
    height: 300px;
    overflow-y: auto;
    padding: 10px;
    font-family: monospace;
    font-size: 12px;
    background-color: #fff;
}

.log-entry {
    margin: 2px 0;
    padding: 2px 0;
    border-bottom: 1px solid #f0f0f0;
}
</style>