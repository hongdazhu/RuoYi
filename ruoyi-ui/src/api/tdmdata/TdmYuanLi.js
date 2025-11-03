import request from '@/utils/request'

// 查询理论知识  原理列表
export function listTdmYuanLi(query) {
  return request({
    url: '/tdmdata/TdmYuanLi/list',
    method: 'get',
    params: query
  })
}

// 查询理论知识  原理详细
export function getTdmYuanLi(id) {
  return request({
    url: '/tdmdata/TdmYuanLi/' + id,
    method: 'get'
  })
}

// 新增理论知识  原理
export function addTdmYuanLi(data) {
  return request({
    url: '/tdmdata/TdmYuanLi',
    method: 'post',
    data: data
  })
}

// 修改理论知识  原理
export function updateTdmYuanLi(data) {
  return request({
    url: '/tdmdata/TdmYuanLi',
    method: 'put',
    data: data
  })
}

// 删除理论知识  原理
export function delTdmYuanLi(id) {
  return request({
    url: '/tdmdata/TdmYuanLi/' + id,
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
