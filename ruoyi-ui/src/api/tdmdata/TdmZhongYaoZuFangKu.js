import request from '@/utils/request'

// 查询中药组方剂列表
export function listTdmZhongYaoZuFangKu(query) {
  return request({
    url: '/tdmdata/TdmZhongYaoZuFangKu/list',
    method: 'get',
    params: query
  })
}

// 查询中药组方剂详细
export function getTdmZhongYaoZuFangKu(id) {
  return request({
    url: '/tdmdata/TdmZhongYaoZuFangKu/' + id,
    method: 'get'
  })
}

// 新增中药组方剂
export function addTdmZhongYaoZuFangKu(data) {
  return request({
    url: '/tdmdata/TdmZhongYaoZuFangKu',
    method: 'post',
    data: data
  })
}

// 修改中药组方剂
export function updateTdmZhongYaoZuFangKu(data) {
  return request({
    url: '/tdmdata/TdmZhongYaoZuFangKu',
    method: 'put',
    data: data
  })
}

// 删除中药组方剂
export function delTdmZhongYaoZuFangKu(id) {
  return request({
    url: '/tdmdata/TdmZhongYaoZuFangKu/' + id,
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
