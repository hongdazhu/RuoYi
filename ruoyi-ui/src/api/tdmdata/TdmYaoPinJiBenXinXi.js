import request from '@/utils/request'

// 查询药品基本信息管理列表
export function listTdmYaoPinJiBenXinXi(query) {
  return request({
    url: '/tdmdata/TdmYaoPinJiBenXinXi/list',
    method: 'get',
    params: query
  })
}

// 查询药品基本信息管理详细
export function getTdmYaoPinJiBenXinXi(id) {
  return request({
    url: '/tdmdata/TdmYaoPinJiBenXinXi/' + id,
    method: 'get'
  })
}

// 新增药品基本信息管理
export function addTdmYaoPinJiBenXinXi(data) {
  return request({
    url: '/tdmdata/TdmYaoPinJiBenXinXi',
    method: 'post',
    data: data
  })
}

// 修改药品基本信息管理
export function updateTdmYaoPinJiBenXinXi(data) {
  return request({
    url: '/tdmdata/TdmYaoPinJiBenXinXi',
    method: 'put',
    data: data
  })
}

// 删除药品基本信息管理
export function delTdmYaoPinJiBenXinXi(id) {
  return request({
    url: '/tdmdata/TdmYaoPinJiBenXinXi/' + id,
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
