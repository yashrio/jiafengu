<template>
    <LogViewer :logs="logs" />
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import LogViewer from '../components/LogViewer.vue';

const logs = ref<string[]>([]);

// 添加日志函数
const addLog = (message: string) => {
    const timestamp = new Date().toISOString();
    const logMessage = `[${timestamp}] ${message}`;
    logs.value.push(logMessage);
    console.log(logMessage);

    // 限制日志数量，避免占用过多内存
    if (logs.value.length > 100) {
        logs.value.shift();
    }
};

// 添加组件挂载时的调试信息
onMounted(() => {
    addLog("日志页面已加载");
    addLog("用户代理: " + navigator.userAgent);
    addLog("屏幕尺寸: " + screen.width + "x" + screen.height);
});
</script>