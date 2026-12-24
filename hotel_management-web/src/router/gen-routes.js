/* eslint-disable */
// 该文件由代码生成器自动维护，请勿手工编辑。
// 菜单按酒店业务场景分组：酒店设置 / 客户会员 / 客房 / 预订接待 / 收银账务 / 餐饮 / 人力 / 报表。
import Layout from '@/layout/index.vue'
import { h } from 'vue'
import { RouterView } from 'vue-router'
const GroupView = { name: 'GroupView', render: () => h(RouterView) }

export default [
  {
    path: '/hotel_management',
    component: Layout,
    meta: { title: '酒店管理系统', i18nKey: 'menu.hotel_management' },
    children: [
      {
        path: 'hotel',
        component: GroupView,
        meta: { title: '酒店设置', i18nKey: 'menu.hotel_management.hotel' },
        children: [
          {
            path: 'hotel_info/list',
            name: 'HotelInfo',
            component: () => import('@/views/hotel_info/index.vue'),
            meta: { title: '酒店信息', i18nKey: 'menu.hotel_management.hotel.hotel_info' }
          },
          {
            path: 'hotel_building/list',
            name: 'HotelBuilding',
            component: () => import('@/views/hotel_building/index.vue'),
            meta: { title: '酒店楼栋', i18nKey: 'menu.hotel_management.hotel.hotel_building' }
          },
          {
            path: 'room_type/list',
            name: 'RoomType',
            component: () => import('@/views/room_type/index.vue'),
            meta: { title: '房型', i18nKey: 'menu.hotel_management.hotel.room_type' }
          },
          {
            path: 'room_price/list',
            name: 'RoomPrice',
            component: () => import('@/views/room_price/index.vue'),
            meta: { title: '房价日历', i18nKey: 'menu.hotel_management.hotel.room_price' }
          },
          {
            path: 'channel/list',
            name: 'Channel',
            component: () => import('@/views/channel/index.vue'),
            meta: { title: '预订渠道', i18nKey: 'menu.hotel_management.hotel.channel' }
          }
        ]
      },
      {
        path: 'guest',
        component: GroupView,
        meta: { title: '客户与会员', i18nKey: 'menu.hotel_management.guest' },
        children: [
          {
            path: 'guest/list',
            name: 'Guest',
            component: () => import('@/views/guest/index.vue'),
            meta: { title: '客人档案', i18nKey: 'menu.hotel_management.guest.guest' }
          },
          {
            path: 'member/list',
            name: 'Member',
            component: () => import('@/views/member/index.vue'),
            meta: { title: '会员信息', i18nKey: 'menu.hotel_management.guest.member' }
          },
          {
            path: 'member_level/list',
            name: 'MemberLevel',
            component: () => import('@/views/member_level/index.vue'),
            meta: { title: '会员等级', i18nKey: 'menu.hotel_management.guest.member_level' }
          },
          {
            path: 'corporate/list',
            name: 'Corporate',
            component: () => import('@/views/corporate/index.vue'),
            meta: { title: '协议单位', i18nKey: 'menu.hotel_management.guest.corporate' }
          }
        ]
      },
      {
        path: 'room',
        component: GroupView,
        meta: { title: '客房管理', i18nKey: 'menu.hotel_management.room' },
        children: [
          {
            path: 'room/list',
            name: 'Room',
            component: () => import('@/views/room/index.vue'),
            meta: { title: '客房房间', i18nKey: 'menu.hotel_management.room.room' }
          },
          {
            path: 'housekeeping_task/list',
            name: 'HousekeepingTask',
            component: () => import('@/views/housekeeping_task/index.vue'),
            meta: { title: '客房清洁任务', i18nKey: 'menu.hotel_management.room.housekeeping_task' }
          },
          {
            path: 'maintenance_order/list',
            name: 'MaintenanceOrder',
            component: () => import('@/views/maintenance_order/index.vue'),
            meta: { title: '维修工单', i18nKey: 'menu.hotel_management.room.maintenance_order' }
          }
        ]
      },
      {
        path: 'frontdesk',
        component: GroupView,
        meta: { title: '预订接待', i18nKey: 'menu.hotel_management.frontdesk' },
        children: [
          {
            path: 'reservation/list',
            name: 'Reservation',
            component: () => import('@/views/reservation/index.vue'),
            meta: { title: '客房预订', i18nKey: 'menu.hotel_management.frontdesk.reservation' }
          },
          {
            path: 'reservation_room/list',
            name: 'ReservationRoom',
            component: () => import('@/views/reservation_room/index.vue'),
            meta: { title: '预订房间明细', i18nKey: 'menu.hotel_management.frontdesk.reservation_room' }
          },
          {
            path: 'check_in/list',
            name: 'CheckIn',
            component: () => import('@/views/check_in/index.vue'),
            meta: { title: '入住登记单', i18nKey: 'menu.hotel_management.frontdesk.check_in' }
          },
          {
            path: 'check_in_guest/list',
            name: 'CheckInGuest',
            component: () => import('@/views/check_in_guest/index.vue'),
            meta: { title: '同住人登记', i18nKey: 'menu.hotel_management.frontdesk.check_in_guest' }
          },
          {
            path: 'room_change/list',
            name: 'RoomChange',
            component: () => import('@/views/room_change/index.vue'),
            meta: { title: '换房记录', i18nKey: 'menu.hotel_management.frontdesk.room_change' }
          },
          {
            path: 'complaint/list',
            name: 'Complaint',
            component: () => import('@/views/complaint/index.vue'),
            meta: { title: '客人投诉', i18nKey: 'menu.hotel_management.frontdesk.complaint' }
          },
          {
            path: 'lost_found/list',
            name: 'LostFound',
            component: () => import('@/views/lost_found/index.vue'),
            meta: { title: '失物招领', i18nKey: 'menu.hotel_management.frontdesk.lost_found' }
          }
        ]
      },
      {
        path: 'cashier',
        component: GroupView,
        meta: { title: '收银账务', i18nKey: 'menu.hotel_management.cashier' },
        children: [
          {
            path: 'bill/list',
            name: 'Bill',
            component: () => import('@/views/bill/index.vue'),
            meta: { title: '客人账单', i18nKey: 'menu.hotel_management.cashier.bill' }
          },
          {
            path: 'bill_item/list',
            name: 'BillItem',
            component: () => import('@/views/bill_item/index.vue'),
            meta: { title: '账单消费明细', i18nKey: 'menu.hotel_management.cashier.bill_item' }
          },
          {
            path: 'payment/list',
            name: 'Payment',
            component: () => import('@/views/payment/index.vue'),
            meta: { title: '收款单', i18nKey: 'menu.hotel_management.cashier.payment' }
          },
          {
            path: 'refund/list',
            name: 'Refund',
            component: () => import('@/views/refund/index.vue'),
            meta: { title: '退款单', i18nKey: 'menu.hotel_management.cashier.refund' }
          },
          {
            path: 'night_audit/list',
            name: 'NightAudit',
            component: () => import('@/views/night_audit/index.vue'),
            meta: { title: '夜审记录', i18nKey: 'menu.hotel_management.cashier.night_audit' }
          }
        ]
      },
      {
        path: 'fnb',
        component: GroupView,
        meta: { title: '餐饮服务', i18nKey: 'menu.hotel_management.fnb' },
        children: [
          {
            path: 'restaurant_order/list',
            name: 'RestaurantOrder',
            component: () => import('@/views/restaurant_order/index.vue'),
            meta: { title: '餐饮消费单', i18nKey: 'menu.hotel_management.fnb.restaurant_order' }
          },
          {
            path: 'restaurant_order_item/list',
            name: 'RestaurantOrderItem',
            component: () => import('@/views/restaurant_order_item/index.vue'),
            meta: { title: '餐饮消费明细', i18nKey: 'menu.hotel_management.fnb.restaurant_order_item' }
          },
          {
            path: 'mini_bar_item/list',
            name: 'MiniBarItem',
            component: () => import('@/views/mini_bar_item/index.vue'),
            meta: { title: '迷你吧商品', i18nKey: 'menu.hotel_management.fnb.mini_bar_item' }
          }
        ]
      },
      {
        path: 'hr',
        component: GroupView,
        meta: { title: '人力资源', i18nKey: 'menu.hotel_management.hr' },
        children: [
          {
            path: 'employee/list',
            name: 'Employee',
            component: () => import('@/views/employee/index.vue'),
            meta: { title: '员工信息', i18nKey: 'menu.hotel_management.hr.employee' }
          },
          {
            path: 'shift_schedule/list',
            name: 'ShiftSchedule',
            component: () => import('@/views/shift_schedule/index.vue'),
            meta: { title: '员工排班', i18nKey: 'menu.hotel_management.hr.shift_schedule' }
          }
        ]
      },
      {
        path: 'report',
        component: GroupView,
        meta: { title: '报表分析', i18nKey: 'menu.hotel_management.report' },
        children: [
          {
            path: 'daily_report/list',
            name: 'DailyReport',
            component: () => import('@/views/daily_report/index.vue'),
            meta: { title: '营业日报', i18nKey: 'menu.hotel_management.report.daily_report' }
          }
        ]
      },
    ]
  },
]
