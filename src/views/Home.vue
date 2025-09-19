<template>
    <div class="space-y-6">
        <div class="card bg-base-100 shadow-xl">
            <div class="card-body">
                <h2 class="card-title">欢迎使用 jiafengu!</h2>
                <p>这是一个基于 Tauri + Vue + TypeScript 构建的应用程序。</p>
                <div class="card-actions justify-end">
                    <button class="btn btn-primary">了解更多</button>
                </div>
            </div>
        </div>

        <div class="card bg-base-100 shadow-xl">
            <div class="card-body">
                <h2 class="card-title">Greet 功能</h2>
                <div class="form-control w-full max-w-xs">
                    <form class="flex space-x-2" @submit.prevent="greet">
                        <input id="greet-input" v-model="name" placeholder="输入您的姓名..."
                            class="input input-bordered w-full max-w-xs" />
                        <button type="submit" class="btn btn-primary">Greet</button>
                    </form>
                    <div v-if="greetMsg" class="mt-4 p-2 bg-success text-success-content rounded">
                        {{ greetMsg }}
                    </div>
                    <div v-if="error" class="mt-4 p-2 bg-error text-error-content rounded">
                        {{ error }}
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref } from "vue";
import { invoke } from "@tauri-apps/api/core";

// greet相关状态
const greetMsg = ref("");
const name = ref("");
const error = ref("");

// 添加错误处理
async function greet() {
    try {
        // Learn more about Tauri commands at https://tauri.app/develop/calling-rust/
        greetMsg.value = await invoke("greet", { name: name.value });
        error.value = "";
    } catch (err: any) {
        error.value = "调用Rust函数时出错: " + err;
        console.error("调用Rust函数时出错:", err);
    }
};
</script>