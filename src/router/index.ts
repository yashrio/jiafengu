import { createRouter, createWebHistory } from 'vue-router'
import MainLayout from '../layouts/MainLayout.vue'
import Home from '../views/Home.vue'
import Logs from '../views/Logs.vue'
import Settings from '../views/Settings.vue'
import About from '../views/About.vue'

const routes = [
    {
        path: '/',
        component: MainLayout,
        children: [
            {
                path: '',
                name: 'Home',
                component: Home
            },
            {
                path: '/logs',
                name: 'Logs',
                component: Logs
            },
            {
                path: '/settings',
                name: 'Settings',
                component: Settings
            },
            {
                path: '/about',
                name: 'About',
                component: About
            }
        ]
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router