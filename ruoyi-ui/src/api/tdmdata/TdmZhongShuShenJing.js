import request from '@/utils/request'

// 查询ID-05 -21 31 中枢神经系统药物列表
export function listTdmZhongShuShenJing(query) {
  return request({
    url: '/tdmdata/TdmZhongShuShenJing/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 31 中枢神经系统药物详细
export function getTdmZhongShuShenJing(id) {
  return request({
    url: '/tdmdata/TdmZhongShuShenJing/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 31 中枢神经系统药物
export function addTdmZhongShuShenJing(data) {
  return request({
    url: '/tdmdata/TdmZhongShuShenJing',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 31 中枢神经系统药物
export function updateTdmZhongShuShenJing(data) {
  return request({
    url: '/tdmdata/TdmZhongShuShenJing',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 31 中枢神经系统药物
export function delTdmZhongShuShenJing(id) {
  return request({
    url: '/tdmdata/TdmZhongShuShenJing/' + id,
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
