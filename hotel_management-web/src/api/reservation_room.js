import request, { toPageData } from '@/utils/request'

// 预订房间明细接口：reservation_room（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getReservationRoomList(params) {
  return request({
    url: '/api/demo/reservation_room/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getReservationRoomOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/reservation_room/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportReservationRoom(params) {
  return request({
    url: '/api/demo/reservation_room/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getReservationRoomDetail(id) {
  return request({
    url: `/api/demo/reservation_room/${id}`,
    method: 'get'
  })
}
export function createReservationRoom(data) {
  return request({
    url: '/api/demo/reservation_room',
    method: 'post',
    data
  })
}
export function updateReservationRoom(id, data) {
  return request({
    url: '/api/demo/reservation_room',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteReservationRoom(id) {
  return request({
    url: `/api/demo/reservation_room/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====