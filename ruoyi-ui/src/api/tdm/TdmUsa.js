import request from '@/utils/request'

// 查询-31美国化学文摘网络版列表
export function listTdmUsa(query) {
  return request({
    url: '/tdm/TdmUsa/list',
    method: 'get',
    params: query
  })
}

// 查询-31美国化学文摘网络版详细
export function getTdmUsa(id) {
  return request({
    url: '/tdm/TdmUsa/' + id,
    method: 'get'
  })
}

// 新增-31美国化学文摘网络版
export function addTdmUsa(data) {
  return request({
    url: '/tdm/TdmUsa',
    method: 'post',
    data: data
  })
}

// 修改-31美国化学文摘网络版
export function updateTdmUsa(data) {
  return request({
    url: '/tdm/TdmUsa',
    method: 'put',
    data: data
  })
}

// 删除-31美国化学文摘网络版
export function delTdmUsa(id) {
  return request({
    url: '/tdm/TdmUsa/' + id,
    method: 'delete'
  })
}
// 审核
export function to_examine(id,shenHe,pinZhong) {
  const data = {id, shenHe,pinZhong}
  return request({
    url: '/admin/examine',
    method: 'put',
    data:data
  })
}
