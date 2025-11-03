import request from '@/utils/request'

// 查询ID-07 三类医疗器械列表
export function listTdmSanYiLiaoQiXie(query) {
  return request({
    url: '/tdm/TdmSanYiLiaoQiXie/list',
    method: 'get',
    params: query
  })
}

// 查询ID-07 三类医疗器械详细
export function getTdmSanYiLiaoQiXie(id) {
  return request({
    url: '/tdm/TdmSanYiLiaoQiXie/' + id,
    method: 'get'
  })
}

// 新增ID-07 三类医疗器械
export function addTdmSanYiLiaoQiXie(data) {
  return request({
    url: '/tdm/TdmSanYiLiaoQiXie',
    method: 'post',
    data: data
  })
}

// 修改ID-07 三类医疗器械
export function updateTdmSanYiLiaoQiXie(data) {
  return request({
    url: '/tdm/TdmSanYiLiaoQiXie',
    method: 'put',
    data: data
  })
}

// 删除ID-07 三类医疗器械
export function delTdmSanYiLiaoQiXie(id) {
  return request({
    url: '/tdm/TdmSanYiLiaoQiXie/' + id,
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
