import request from '@/utils/request'

// 查询文献数据库管理列表
export function listTdmWenXianShuJu(query) {
  return request({
    url: '/tdmdata/TdmWenXianShuJuSensitization/list',
    method: 'get',
    params: query
  })
}

// 查询文献数据库管理详细
export function getTdmWenXianShuJu(id) {
  return request({
    url: '/tdmdata/TdmWenXianShuJuSensitization/' + id,
    method: 'get'
  })
}

// 新增文献数据库管理
export function addTdmWenXianShuJu(data) {
  return request({
    url: '/tdmdata/TdmWenXianShuJuSensitization',
    method: 'post',
    data: data
  })
}

// 修改文献数据库管理
export function updateTdmWenXianShuJu(data) {
  return request({
    url: '/tdmdata/TdmWenXianShuJuSensitization',
    method: 'put',
    data: data
  })
}

// 删除文献数据库管理
export function delTdmWenXianShuJu(id) {
  return request({
    url: '/tdmdata/TdmWenXianShuJuSensitization/' + id,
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
