import request, { toPageData } from '@/utils/request'

// 房价日历接口：room_price（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRoomPriceList(params) {
  return request({
    url: '/api/demo/room_price/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRoomPriceOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/room_price/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRoomPrice(params) {
  return request({
    url: '/api/demo/room_price/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRoomPriceDetail(id) {
  return request({
    url: `/api/demo/room_price/${id}`,
    method: 'get'
  })
}
export function createRoomPrice(data) {
  return request({
    url: '/api/demo/room_price',
    method: 'post',
    data
  })
}
export function updateRoomPrice(id, data) {
  return request({
    url: '/api/demo/room_price',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRoomPrice(id) {
  return request({
    url: `/api/demo/room_price/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====