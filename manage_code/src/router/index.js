import {createRouter, createWebHashHistory} from 'vue-router'
import news from '@/views/news/list'
import cheweiyuyue from '@/views/cheweiyuyue/list'
import quxiaojilu from '@/views/quxiaojilu/list'
import syslog from '@/views/syslog/list'
import shebeixinxi from '@/views/shebeixinxi/list'
import storeup from '@/views/storeup/list'
import users from '@/views/users/list'
import cheweixinxi from '@/views/cheweixinxi/list'
import systemintro from '@/views/systemintro/list'
import chat from '@/views/chat/list'
import yonghu from '@/views/yonghu/list'
import chuchangxinxi from '@/views/chuchangxinxi/list'
import ruchangxinxi from '@/views/ruchangxinxi/list'
import config from '@/views/config/list'
import usersCenter from '@/views/users/center'

export const routes = [{
    path: '/login',
    name: 'login',
    component: () => import('../views/login.vue')
}, {
    path: '/',
    name: '首页',
    component: () => import('../views/index'),
    children: [{
        path: '/',
        name: '首页1',
        component: () => import('../views/HomeView.vue'),
        meta: {
            affix: true
        }
    }, {
        path: '/updatepassword',
        name: '修改密码',
        component: () => import('../views/updatepassword.vue')
    }

        , {
            path: '/usersCenter',
            name: '管理员个人中心',
            component: usersCenter
        }
        , {
            path: '/news',
            name: '新闻资讯',
            component: news
        }
        , {
            path: '/cheweiyuyue',
            name: '车位预约',
            component: cheweiyuyue
        }
        , {
            path: '/quxiaojilu',
            name: '取消记录',
            component: quxiaojilu
        }
        , {
            path: '/syslog',
            name: '操作日志',
            component: syslog
        }
        , {
            path: '/shebeixinxi',
            name: '设备信息',
            component: shebeixinxi
        }
        , {
            path: '/storeup',
            name: '我的收藏',
            component: storeup
        }
        , {
            path: '/users',
            name: '管理员',
            component: users
        }
        , {
            path: '/cheweixinxi',
            name: '车位信息',
            component: cheweixinxi
        }
        , {
            path: '/systemintro',
            name: '网站介绍',
            component: systemintro
        }
        , {
            path: '/chat',
            name: '客服聊天',
            component: chat
        }
        , {
            path: '/yonghu',
            name: '用户',
            component: yonghu
        }
        , {
            path: '/chuchangxinxi',
            name: '出场信息',
            component: chuchangxinxi
        }
        , {
            path: '/ruchangxinxi',
            name: '入场信息',
            component: ruchangxinxi
        }
        , {
            path: '/config',
            name: '轮播图',
            component: config
        }
    ]
},
]

const router = createRouter({
    history: createWebHashHistory(process.env.BASE_URL),
    routes
})

export default router
