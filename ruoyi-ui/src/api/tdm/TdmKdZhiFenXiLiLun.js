import request from '@/utils/request'

// 查询KD值分析理论列表
export function listTdmKdZhiFenXiLiLun(query) {
  return request({
    url: '/tdm/TdmKdZhiFenXiLiLun/list',
    method: 'get',
    params: query
  })
}

// 查询KD值分析理论详细
export function getTdmKdZhiFenXiLiLun(id) {
  return request({
    url: '/tdm/TdmKdZhiFenXiLiLun/' + id,
    method: 'get'
  })
}

// 新增KD值分析理论
export function addTdmKdZhiFenXiLiLun(data) {
  return request({
    url: '/tdm/TdmKdZhiFenXiLiLun',
    method: 'post',
    data: data
  })
}

// 修改KD值分析理论
export function updateTdmKdZhiFenXiLiLun(data) {
  return request({
    url: '/tdm/TdmKdZhiFenXiLiLun',
    method: 'put',
    data: data
  })
}

// 删除KD值分析理论
export function delTdmKdZhiFenXiLiLun(id) {
  return request({
    url: '/tdm/TdmKdZhiFenXiLiLun/' + id,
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
