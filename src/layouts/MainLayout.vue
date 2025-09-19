<template>
    <div class="flex h-screen bg-base-100">
        <!-- 左侧菜单 -->
        <div class="w-64 bg-base-200 text-base-content flex flex-col shadow-lg">
            <div class="p-4 text-xl font-bold border-b border-base-300 flex items-center">
                <div class="bg-primary w-8 h-8 rounded-lg flex items-center justify-center mr-3">
                    <i class="icon icon-home text-primary-content"></i>
                </div>
                <span>jiafengu 应用</span>
            </div>

            <!-- 使用 DaisyUI Menu 组件 -->
            <div class="flex-1 p-2">
                <ul class="menu bg-base-200 w-full rounded-box">
                    <li>
                        <router-link to="/" active-class="active" class="flex items-center">
                            <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24"
                                stroke="currentColor">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                    d="M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6" />
                            </svg>
                            首页
                        </router-link>
                    </li>
                    <li>
                        <router-link to="/logs" active-class="active" class="flex items-center">
                            <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24"
                                stroke="currentColor">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                    d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                            </svg>
                            日志
                        </router-link>
                    </li>
                    <li>
                        <router-link to="/settings" active-class="active" class="flex items-center">
                            <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24"
                                stroke="currentColor">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                    d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z" />
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                    d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
                            </svg>
                            设置
                        </router-link>
                    </li>
                    <li>
                        <router-link to="/about" active-class="active" class="flex items-center">
                            <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24"
                                stroke="currentColor">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                    d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                            </svg>
                            关于
                        </router-link>
                    </li>
                </ul>
            </div>

            <!-- 主题切换和版本信息 -->
            <div class="p-4 border-t border-base-300">
                <div class="flex items-center justify-between mb-2">
                    <span class="text-sm text-base-content text-opacity-50">主题</span>
                    <!-- 使用 DaisyUI 推荐的主题控制器方式 -->
                    <div class="dropdown dropdown-top">
                        <div tabindex="0" role="button" class="btn btn-xs btn-outline">
                            {{ currentTheme }}
                            <svg xmlns="http://www.w3.org/2000/svg" width="12" height="12" viewBox="0 0 2048 2048"
                                class="inline-block h-2 w-2 fill-current opacity-60">
                                <path d="M1799 349l242 241-1017 1017L7 590l242-241 775 775 775-775z"></path>
                            </svg>
                        </div>
                        <ul tabindex="0" class="dropdown-content menu bg-base-200 rounded-box z-1 w-32 p-2 shadow-2xl">
                            <li v-for="theme in availableThemes" :key="theme">
                                <input type="radio" name="theme-radios" class="theme-controller" :aria-label="theme"
                                    :value="theme" v-model="currentTheme" @change="changeTheme" />
                            </li>
                        </ul>
                    </div>
                </div>
                <div class="text-sm text-base-content text-opacity-50">
                    <p>版本 1.0.0</p>
                </div>
            </div>
        </div>

        <!-- 右侧内容区域 -->
        <div class="flex-1 flex flex-col overflow-hidden">
            <!-- 顶部导航栏 -->
            <div class="bg-base-300 p-4 flex justify-between items-center shadow">
                <h1 class="text-xl font-bold">
                    {{ currentTitle }}
                </h1>
                <div class="flex items-center space-x-2">
                    <div class="badge badge-primary">在线</div>
                </div>
            </div>

            <!-- 主要内容区域 -->
            <div class="flex-1 overflow-auto p-6 bg-base-100">
                <router-view />
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const currentTheme = ref('light')

// 只保留2个主题
const availableThemes = ['light', 'dark']

const currentTitle = computed(() => {
    const routeMap: Record<string, string> = {
        '/': '首页',
        '/logs': '日志',
        '/settings': '设置',
        '/about': '关于'
    }
    return routeMap[route.path] || '首页'
})

// 更改主题
const changeTheme = () => {
    document.documentElement.setAttribute('data-theme', currentTheme.value)
    // 保存主题到本地存储
    localStorage.setItem('theme', currentTheme.value)
}

// 组件挂载时设置主题
onMounted(() => {
    // 从本地存储获取保存的主题，如果没有则使用默认主题
    const savedTheme = localStorage.getItem('theme') || 'light'
    currentTheme.value = savedTheme
    changeTheme()
})
</script>

<style scoped>
/* 移除自定义图标样式，使用标准的SVG图标 */
</style>