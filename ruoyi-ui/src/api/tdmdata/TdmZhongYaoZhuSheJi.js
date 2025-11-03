import request from '@/utils/request'

// 查询ID-10 -21 中药注射剂列表
export function listTdmZhongYaoZhuSheJi(query) {
  return request({
    url: '/tdmdata/TdmZhongYaoZhuSheJi/list',
    method: 'get',
    params: query
  })
}

// 查询ID-10 -21 中药注射剂详细
export function getTdmZhongYaoZhuSheJi(id) {
  return request({
    url: '/tdmdata/TdmZhongYaoZhuSheJi/' + id,
    method: 'get'
  })
}

// 新增ID-10 -21 中药注射剂
export function addTdmZhongYaoZhuSheJi(data) {
  return request({
    url: '/tdmdata/TdmZhongYaoZhuSheJi',
    method: 'post',
    data: data
  })
}

// 修改ID-10 -21 中药注射剂
export function updateTdmZhongYaoZhuSheJi(data) {
  return request({
    url: '/tdmdata/TdmZhongYaoZhuSheJi',
    method: 'put',
    data: data
  })
}

// 删除ID-10 -21 中药注射剂
export function delTdmZhongYaoZhuSheJi(id) {
  return request({
    url: '/tdmdata/TdmZhongYaoZhuSheJi/' + id,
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
