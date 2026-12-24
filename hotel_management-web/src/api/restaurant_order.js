import request, { toPageData } from '@/utils/request'

// 餐饮消费单接口：restaurant_order（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRestaurantOrderList(params) {
  return request({
    url: '/api/demo/restaurant_order/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRestaurantOrderOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/restaurant_order/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRestaurantOrder(params) {
  return request({
    url: '/api/demo/restaurant_order/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRestaurantOrderDetail(id) {
  return request({
    url: `/api/demo/restaurant_order/${id}`,
    method: 'get'
  })
}
export function createRestaurantOrder(data) {
  return request({
    url: '/api/demo/restaurant_order',
    method: 'post',
    data
  })
}
export function updateRestaurantOrder(id, data) {
  return request({
    url: '/api/demo/restaurant_order',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRestaurantOrder(id) {
  return request({
    url: `/api/demo/restaurant_order/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====