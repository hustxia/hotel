import request, { toPageData } from '@/utils/request'

// 夜审记录接口：night_audit（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getNightAuditList(params) {
  return request({
    url: '/api/demo/night_audit/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportNightAudit(params) {
  return request({
    url: '/api/demo/night_audit/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getNightAuditDetail(id) {
  return request({
    url: `/api/demo/night_audit/${id}`,
    method: 'get'
  })
}
export function createNightAudit(data) {
  return request({
    url: '/api/demo/night_audit',
    method: 'post',
    data
  })
}
export function updateNightAudit(id, data) {
  return request({
    url: '/api/demo/night_audit',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteNightAudit(id) {
  return request({
    url: `/api/demo/night_audit/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====