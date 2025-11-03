package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYaoDaiDongLiXue;

/**
 * 药代动力学管理Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmYaoDaiDongLiXueService 
{
    /**
     * 查询药代动力学管理
     * 
     * @param id 药代动力学管理主键
     * @return 药代动力学管理
     */
    public TdmYaoDaiDongLiXue selectTdmYaoDaiDongLiXueById(Long id);

    /**
     * 查询药代动力学管理列表
     * 
     * @param tdmYaoDaiDongLiXue 药代动力学管理
     * @return 药代动力学管理集合
     */
    public List<TdmYaoDaiDongLiXue> selectTdmYaoDaiDongLiXueList(TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue);

    /**
     * 新增药代动力学管理
     * 
     * @param tdmYaoDaiDongLiXue 药代动力学管理
     * @return 结果
     */
    public int insertTdmYaoDaiDongLiXue(TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue);

    /**
     * 修改药代动力学管理
     * 
     * @param tdmYaoDaiDongLiXue 药代动力学管理
     * @return 结果
     */
    public int updateTdmYaoDaiDongLiXue(TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue);

    /**
     * 批量删除药代动力学管理
     * 
     * @param ids 需要删除的药代动力学管理主键集合
     * @return 结果
     */
    public int deleteTdmYaoDaiDongLiXueByIds(Long[] ids);

    /**
     * 删除药代动力学管理信息
     * 
     * @param id 药代动力学管理主键
     * @return 结果
     */
    public int deleteTdmYaoDaiDongLiXueById(Long id);
}
