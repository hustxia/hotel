import request, { toPageData } from '@/utils/request'

// 客房房间接口：room（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRoomList(params) {
  return request({
    url: '/api/demo/room/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRoomOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/room/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRoom(params) {
  return request({
    url: '/api/demo/room/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRoomDetail(id) {
  return request({
    url: `/api/demo/room/${id}`,
    method: 'get'
  })
}
export function createRoom(data) {
  return request({
    url: '/api/demo/room',
    method: 'post',
    data
  })
}
export function updateRoom(id, data) {
  return request({
    url: '/api/demo/room',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRoom(id) {
  return request({
    url: `/api/demo/room/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====