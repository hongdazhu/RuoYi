import request from '@/utils/request'

// 查询ID-05 -21 -37 抗生素列表
export function listTdmKangShengSu(query) {
  return request({
    url: '/tdm/TdmKangShengSu/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -37 抗生素详细
export function getTdmKangShengSu(id) {
  return request({
    url: '/tdm/TdmKangShengSu/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -37 抗生素
export function addTdmKangShengSu(data) {
  return request({
    url: '/tdm/TdmKangShengSu',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -37 抗生素
export function updateTdmKangShengSu(data) {
  return request({
    url: '/tdm/TdmKangShengSu',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -37 抗生素
export function delTdmKangShengSu(id) {
  return request({
    url: '/tdm/TdmKangShengSu/' + id,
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
