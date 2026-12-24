import request, { toPageData } from '@/utils/request'

// 会员等级接口：member_level（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getMemberLevelList(params) {
  return request({
    url: '/api/demo/member_level/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportMemberLevel(params) {
  return request({
    url: '/api/demo/member_level/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getMemberLevelDetail(id) {
  return request({
    url: `/api/demo/member_level/${id}`,
    method: 'get'
  })
}
export function createMemberLevel(data) {
  return request({
    url: '/api/demo/member_level',
    method: 'post',
    data
  })
}
export function updateMemberLevel(id, data) {
  return request({
    url: '/api/demo/member_level',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteMemberLevel(id) {
  return request({
    url: `/api/demo/member_level/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====