import request, { toPageData } from '@/utils/request'

// 协议单位接口：corporate（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCorporateList(params) {
  return request({
    url: '/api/demo/corporate/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCorporate(params) {
  return request({
    url: '/api/demo/corporate/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCorporateDetail(id) {
  return request({
    url: `/api/demo/corporate/${id}`,
    method: 'get'
  })
}
export function createCorporate(data) {
  return request({
    url: '/api/demo/corporate',
    method: 'post',
    data
  })
}
export function updateCorporate(id, data) {
  return request({
    url: '/api/demo/corporate',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCorporate(id) {
  return request({
    url: `/api/demo/corporate/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====