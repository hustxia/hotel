import request, { toPageData } from '@/utils/request'

// 迷你吧商品接口：mini_bar_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getMiniBarItemList(params) {
  return request({
    url: '/api/demo/mini_bar_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportMiniBarItem(params) {
  return request({
    url: '/api/demo/mini_bar_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getMiniBarItemDetail(id) {
  return request({
    url: `/api/demo/mini_bar_item/${id}`,
    method: 'get'
  })
}
export function createMiniBarItem(data) {
  return request({
    url: '/api/demo/mini_bar_item',
    method: 'post',
    data
  })
}
export function updateMiniBarItem(id, data) {
  return request({
    url: '/api/demo/mini_bar_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteMiniBarItem(id) {
  return request({
    url: `/api/demo/mini_bar_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====