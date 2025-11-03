package com.ruoyi.web.admin.mapper;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmErYiLiaoQiXie;

/**
 * 二类医疗器械Mapper接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface TdmErYiLiaoQiXieMapper 
{
    /**
     * 查询二类医疗器械
     * 
     * @param id 二类医疗器械主键
     * @return 二类医疗器械
     */
    public TdmErYiLiaoQiXie selectTdmErYiLiaoQiXieById(Long id);

    /**
     * 查询二类医疗器械列表
     * 
     * @param tdmErYiLiaoQiXie 二类医疗器械
     * @return 二类医疗器械集合
     */
    public List<TdmErYiLiaoQiXie> selectTdmErYiLiaoQiXieList(TdmErYiLiaoQiXie tdmErYiLiaoQiXie);

    /**
     * 新增二类医疗器械
     * 
     * @param tdmErYiLiaoQiXie 二类医疗器械
     * @return 结果
     */
    public int insertTdmErYiLiaoQiXie(TdmErYiLiaoQiXie tdmErYiLiaoQiXie);

    /**
     * 修改二类医疗器械
     * 
     * @param tdmErYiLiaoQiXie 二类医疗器械
     * @return 结果
     */
    public int updateTdmErYiLiaoQiXie(TdmErYiLiaoQiXie tdmErYiLiaoQiXie);

    /**
     * 删除二类医疗器械
     * 
     * @param id 二类医疗器械主键
     * @return 结果
     */
    public int deleteTdmErYiLiaoQiXieById(Long id);

    /**
     * 批量删除二类医疗器械
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmErYiLiaoQiXieByIds(Long[] ids);
}
