import request from '@/utils/request'

// 查询ID-09 -23 基准受体列表
export function listTdmJiZhunShouTi(query) {
  return request({
    url: '/tdm/TdmJiZhunShouTi/list',
    method: 'get',
    params: query
  })
}

// 查询ID-09 -23 基准受体详细
export function getTdmJiZhunShouTi(id) {
  return request({
    url: '/tdm/TdmJiZhunShouTi/' + id,
    method: 'get'
  })
}

// 新增ID-09 -23 基准受体
export function addTdmJiZhunShouTi(data) {
  return request({
    url: '/tdm/TdmJiZhunShouTi',
    method: 'post',
    data: data
  })
}

// 修改ID-09 -23 基准受体
export function updateTdmJiZhunShouTi(data) {
  return request({
    url: '/tdm/TdmJiZhunShouTi',
    method: 'put',
    data: data
  })
}

// 删除ID-09 -23 基准受体
export function delTdmJiZhunShouTi(id) {
  return request({
    url: '/tdm/TdmJiZhunShouTi/' + id,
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
