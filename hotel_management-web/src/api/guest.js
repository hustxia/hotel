import request, { toPageData } from '@/utils/request'

// 客人档案接口：guest（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getGuestList(params) {
  return request({
    url: '/api/demo/guest/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportGuest(params) {
  return request({
    url: '/api/demo/guest/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getGuestDetail(id) {
  return request({
    url: `/api/demo/guest/${id}`,
    method: 'get'
  })
}
export function createGuest(data) {
  return request({
    url: '/api/demo/guest',
    method: 'post',
    data
  })
}
export function updateGuest(id, data) {
  return request({
    url: '/api/demo/guest',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteGuest(id) {
  return request({
    url: `/api/demo/guest/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====