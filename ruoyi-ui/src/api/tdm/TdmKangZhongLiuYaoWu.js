import request from '@/utils/request'

// 查询ID-05 -21 -36 抗肿瘤药物列表
export function listTdmKangZhongLiuYaoWu(query) {
  return request({
    url: '/tdm/TdmKangZhongLiuYaoWu/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -36 抗肿瘤药物详细
export function getTdmKangZhongLiuYaoWu(id) {
  return request({
    url: '/tdm/TdmKangZhongLiuYaoWu/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -36 抗肿瘤药物
export function addTdmKangZhongLiuYaoWu(data) {
  return request({
    url: '/tdm/TdmKangZhongLiuYaoWu',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -36 抗肿瘤药物
export function updateTdmKangZhongLiuYaoWu(data) {
  return request({
    url: '/tdm/TdmKangZhongLiuYaoWu',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -36 抗肿瘤药物
export function delTdmKangZhongLiuYaoWu(id) {
  return request({
    url: '/tdm/TdmKangZhongLiuYaoWu/' + id,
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
