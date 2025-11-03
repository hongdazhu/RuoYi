import request from '@/utils/request'

// 查询ID-05 -21 -38 合成抗菌药物及其他抗感染药物列表
export function listTdmKangJunYaoWu(query) {
  return request({
    url: '/tdm/TdmKangJunYaoWu/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -38 合成抗菌药物及其他抗感染药物详细
export function getTdmKangJunYaoWu(id) {
  return request({
    url: '/tdm/TdmKangJunYaoWu/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -38 合成抗菌药物及其他抗感染药物
export function addTdmKangJunYaoWu(data) {
  return request({
    url: '/tdm/TdmKangJunYaoWu',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -38 合成抗菌药物及其他抗感染药物
export function updateTdmKangJunYaoWu(data) {
  return request({
    url: '/tdm/TdmKangJunYaoWu',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -38 合成抗菌药物及其他抗感染药物
export function delTdmKangJunYaoWu(id) {
  return request({
    url: '/tdm/TdmKangJunYaoWu/' + id,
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
