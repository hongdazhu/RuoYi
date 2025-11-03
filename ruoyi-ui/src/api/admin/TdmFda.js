import request from '@/utils/request'

// 查询FDA数据库管理列表
export function listTdmFda(query) {
  return request({
    url: '/admin/TdmFda/list',
    method: 'get',
    params: query
  })
}

// 查询FDA数据库管理详细
export function getTdmFda(id) {
  return request({
    url: '/admin/TdmFda/' + id,
    method: 'get'
  })
}

// 新增FDA数据库管理
export function addTdmFda(data) {
  return request({
    url: '/admin/TdmFda',
    method: 'post',
    data: data
  })
}

// 修改FDA数据库管理
export function updateTdmFda(data) {
  return request({
    url: '/admin/TdmFda',
    method: 'put',
    data: data
  })
}

// 删除FDA数据库管理
export function delTdmFda(id) {
  return request({
    url: '/admin/TdmFda/' + id,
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
