import request from '@/utils/request'

// 查询中国药典数据库管理列表
export function listTdmZhongGuoYaoDian(query) {
  return request({
    url: '/tdmdata/TdmZhongGuoYaoDian/list',
    method: 'get',
    params: query
  })
}

// 查询中国药典数据库管理详细
export function getTdmZhongGuoYaoDian(id) {
  return request({
    url: '/tdmdata/TdmZhongGuoYaoDian/' + id,
    method: 'get'
  })
}

// 新增中国药典数据库管理
export function addTdmZhongGuoYaoDian(data) {
  return request({
    url: '/tdmdata/TdmZhongGuoYaoDian',
    method: 'post',
    data: data
  })
}

// 修改中国药典数据库管理
export function updateTdmZhongGuoYaoDian(data) {
  return request({
    url: '/tdmdata/TdmZhongGuoYaoDian',
    method: 'put',
    data: data
  })
}

// 删除中国药典数据库管理
export function delTdmZhongGuoYaoDian(id) {
  return request({
    url: '/tdmdata/TdmZhongGuoYaoDian/' + id,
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
