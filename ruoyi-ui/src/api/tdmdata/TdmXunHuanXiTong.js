import request from '@/utils/request'

// 查询ID-05 -21 -33 循环系统药物列表
export function listTdmXunHuanXiTong(query) {
  return request({
    url: '/tdmdata/TdmXunHuanXiTong/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -33 循环系统药物详细
export function getTdmXunHuanXiTong(id) {
  return request({
    url: '/tdmdata/TdmXunHuanXiTong/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -33 循环系统药物
export function addTdmXunHuanXiTong(data) {
  return request({
    url: '/tdmdata/TdmXunHuanXiTong',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -33 循环系统药物
export function updateTdmXunHuanXiTong(data) {
  return request({
    url: '/tdmdata/TdmXunHuanXiTong',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -33 循环系统药物
export function delTdmXunHuanXiTong(id) {
  return request({
    url: '/tdmdata/TdmXunHuanXiTong/' + id,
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
