import request, { toPageData } from '@/utils/request'

// 换房记录接口：room_change（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRoomChangeList(params) {
  return request({
    url: '/api/demo/room_change/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRoomChangeOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/room_change/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRoomChange(params) {
  return request({
    url: '/api/demo/room_change/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRoomChangeDetail(id) {
  return request({
    url: `/api/demo/room_change/${id}`,
    method: 'get'
  })
}
export function createRoomChange(data) {
  return request({
    url: '/api/demo/room_change',
    method: 'post',
    data
  })
}
export function updateRoomChange(id, data) {
  return request({
    url: '/api/demo/room_change',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRoomChange(id) {
  return request({
    url: `/api/demo/room_change/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====