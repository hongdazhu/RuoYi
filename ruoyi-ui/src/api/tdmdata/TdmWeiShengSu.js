import request from '@/utils/request'

// 查询ID-05 -21 -311 维生素列表
export function listTdmWeiShengSu(query) {
  return request({
    url: '/tdmdata/TdmWeiShengSu/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -311 维生素详细
export function getTdmWeiShengSu(id) {
  return request({
    url: '/tdmdata/TdmWeiShengSu/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -311 维生素
export function addTdmWeiShengSu(data) {
  return request({
    url: '/tdmdata/TdmWeiShengSu',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -311 维生素
export function updateTdmWeiShengSu(data) {
  return request({
    url: '/tdmdata/TdmWeiShengSu',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -311 维生素
export function delTdmWeiShengSu(id) {
  return request({
    url: '/tdmdata/TdmWeiShengSu/' + id,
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
