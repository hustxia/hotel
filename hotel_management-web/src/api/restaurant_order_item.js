import request, { toPageData } from '@/utils/request'

// 餐饮消费明细接口：restaurant_order_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRestaurantOrderItemList(params) {
  return request({
    url: '/api/demo/restaurant_order_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRestaurantOrderItemOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/restaurant_order_item/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRestaurantOrderItem(params) {
  return request({
    url: '/api/demo/restaurant_order_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRestaurantOrderItemDetail(id) {
  return request({
    url: `/api/demo/restaurant_order_item/${id}`,
    method: 'get'
  })
}
export function createRestaurantOrderItem(data) {
  return request({
    url: '/api/demo/restaurant_order_item',
    method: 'post',
    data
  })
}
export function updateRestaurantOrderItem(id, data) {
  return request({
    url: '/api/demo/restaurant_order_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRestaurantOrderItem(id) {
  return request({
    url: `/api/demo/restaurant_order_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====