import request, { toPageData } from '@/utils/request'

// 会员信息接口：member（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getMemberList(params) {
  return request({
    url: '/api/demo/member/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getMemberOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/member/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportMember(params) {
  return request({
    url: '/api/demo/member/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getMemberDetail(id) {
  return request({
    url: `/api/demo/member/${id}`,
    method: 'get'
  })
}
export function createMember(data) {
  return request({
    url: '/api/demo/member',
    method: 'post',
    data
  })
}
export function updateMember(id, data) {
  return request({
    url: '/api/demo/member',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteMember(id) {
  return request({
    url: `/api/demo/member/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====