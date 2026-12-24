import request, { toPageData } from '@/utils/request'

// 预订渠道接口：channel（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getChannelList(params) {
  return request({
    url: '/api/demo/channel/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportChannel(params) {
  return request({
    url: '/api/demo/channel/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getChannelDetail(id) {
  return request({
    url: `/api/demo/channel/${id}`,
    method: 'get'
  })
}
export function createChannel(data) {
  return request({
    url: '/api/demo/channel',
    method: 'post',
    data
  })
}
export function updateChannel(id, data) {
  return request({
    url: '/api/demo/channel',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteChannel(id) {
  return request({
    url: `/api/demo/channel/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====