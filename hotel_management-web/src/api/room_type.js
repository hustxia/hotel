import request, { toPageData } from '@/utils/request'

// 房型接口：room_type（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRoomTypeList(params) {
  return request({
    url: '/api/demo/room_type/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportRoomType(params) {
  return request({
    url: '/api/demo/room_type/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRoomTypeDetail(id) {
  return request({
    url: `/api/demo/room_type/${id}`,
    method: 'get'
  })
}
export function createRoomType(data) {
  return request({
    url: '/api/demo/room_type',
    method: 'post',
    data
  })
}
export function updateRoomType(id, data) {
  return request({
    url: '/api/demo/room_type',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRoomType(id) {
  return request({
    url: `/api/demo/room_type/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====