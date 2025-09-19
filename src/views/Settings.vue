<template>
    <div class="space-y-6">
        <div class="card bg-base-100 shadow-xl">
            <div class="card-body">
                <h2 class="card-title">应用设置</h2>
                <p>这里是应用的设置页面。</p>
                <div class="space-y-4">
                    <div class="form-control">
                        <label class="label cursor-pointer">
                            <span class="label-text">启用通知</span>
                            <input type="checkbox" class="toggle toggle-primary" checked />
                        </label>
                    </div>
                    <div class="form-control">
                        <label class="label cursor-pointer">
                            <span class="label-text">自动更新</span>
                            <input type="checkbox" class="toggle toggle-primary" />
                        </label>
                    </div>
                    <div class="form-control">
                        <label class="label cursor-pointer">
                            <span class="label-text">夜间模式</span>
                            <input type="checkbox" class="toggle toggle-primary" />
                        </label>
                    </div>
                </div>
            </div>
        </div>

        <div class="card bg-base-100 shadow-xl">
            <div class="card-body">
                <h2 class="card-title">系统信息</h2>
                <div class="overflow-x-auto">
                    <table class="table">
                        <tbody>
                            <tr>
                                <td>应用版本</td>
                                <td>1.0.0</td>
                            </tr>
                            <tr>
                                <td>操作系统</td>
                                <td>{{ osInfo }}</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';

// 操作系统信息
const osInfo = ref("未知");

// 检查操作系统信息
if (typeof navigator !== 'undefined') {
    osInfo.value = navigator.userAgent.includes('Android') ? 'Android' : '未知';
}
</script>