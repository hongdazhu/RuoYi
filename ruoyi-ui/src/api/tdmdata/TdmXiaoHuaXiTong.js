import request from '@/utils/request'

// 查询ID-05 -21 -34 消化系统药物列表
export function listTdmXiaoHuaXiTong(query) {
  return request({
    url: '/tdmdata/TdmXiaoHuaXiTong/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -34 消化系统药物详细
export function getTdmXiaoHuaXiTong(id) {
  return request({
    url: '/tdmdata/TdmXiaoHuaXiTong/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -34 消化系统药物
export function addTdmXiaoHuaXiTong(data) {
  return request({
    url: '/tdmdata/TdmXiaoHuaXiTong',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -34 消化系统药物
export function updateTdmXiaoHuaXiTong(data) {
  return request({
    url: '/tdmdata/TdmXiaoHuaXiTong',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -34 消化系统药物
export function delTdmXiaoHuaXiTong(id) {
  return request({
    url: '/tdmdata/TdmXiaoHuaXiTong/' + id,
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
