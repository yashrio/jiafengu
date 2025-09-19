<template>
    <div class="card bg-base-100 shadow-xl">
        <div class="card-body">
            <div class="flex justify-between items-center mb-4">
                <h2 class="card-title">应用日志</h2>
                <div class="flex space-x-2">
                    <button class="btn btn-sm btn-outline" @click="clearLogs">清空日志</button>
                    <button class="btn btn-sm btn-outline" @click="refreshLogs">刷新日志</button>
                </div>
            </div>
            <div class="log-content bg-base-200 rounded-box p-4 h-96 overflow-y-auto font-mono text-sm">
                <div v-for="(log, index) in displayedLogs" :key="index" class="log-entry py-1 border-b border-base-300">
                    {{ log }}
                </div>
                <div v-if="displayedLogs.length === 0" class="text-center py-8 text-base-content text-opacity-50">
                    暂无日志数据
                </div>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref, onMounted, watch } from 'vue';

const props = defineProps<{
    logs: string[];
}>();

const displayedLogs = ref<string[]>([]);

// 读取日志文件
const readLogFile = async () => {
    try {
        // 使用传入的日志数据
        displayedLogs.value = [...props.logs].reverse(); // 最新的日志在前面

        // 滚动到底部
        setTimeout(() => {
            const logContentElement = document.querySelector('.log-content');
            if (logContentElement) {
                logContentElement.scrollTop = logContentElement.scrollHeight;
            }
        }, 100);
    } catch (error) {
        console.error('处理日志数据失败:', error);
    }
};

// 清空日志
const clearLogs = () => {
    displayedLogs.value = [];
};

// 刷新日志
const refreshLogs = () => {
    readLogFile();
};

// 监听日志变化
watch(() => props.logs, () => {
    readLogFile();
}, { deep: true });

onMounted(() => {
    readLogFile();
});
</script>

<style scoped>
.log-content {
    font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
}

.log-entry {
    word-break: break-all;
    line-height: 1.4;
}
</style>