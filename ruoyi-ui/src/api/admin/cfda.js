import request from '@/utils/request'

// 查询CFDA数据库列表
export function listCfda(query) {
  return request({
    url: '/admin/cfda/list',
    method: 'get',
    params: query
  })
}

// 查询CFDA数据库详细
export function getCfda(id) {
  return request({
    url: '/admin/cfda/' + id,
    method: 'get'
  })
}

// 新增CFDA数据库
export function addCfda(data) {
  return request({
    url: '/admin/cfda',
    method: 'post',
    data: data
  })
}

// 修改CFDA数据库
export function updateCfda(data) {
  return request({
    url: '/admin/cfda',
    method: 'put',
    data: data
  })
}

// 删除CFDA数据库
export function delCfda(id) {
  return request({
    url: '/admin/cfda/' + id,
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
