package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmSanYiLiaoQiXie;

/**
 * ID-07 三类医疗器械Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmSanYiLiaoQiXieService 
{
    /**
     * 查询ID-07 三类医疗器械
     * 
     * @param id ID-07 三类医疗器械主键
     * @return ID-07 三类医疗器械
     */
    public TdmSanYiLiaoQiXie selectTdmSanYiLiaoQiXieById(Long id);

    /**
     * 查询ID-07 三类医疗器械列表
     * 
     * @param tdmSanYiLiaoQiXie ID-07 三类医疗器械
     * @return ID-07 三类医疗器械集合
     */
    public List<TdmSanYiLiaoQiXie> selectTdmSanYiLiaoQiXieList(TdmSanYiLiaoQiXie tdmSanYiLiaoQiXie);

    /**
     * 新增ID-07 三类医疗器械
     * 
     * @param tdmSanYiLiaoQiXie ID-07 三类医疗器械
     * @return 结果
     */
    public int insertTdmSanYiLiaoQiXie(TdmSanYiLiaoQiXie tdmSanYiLiaoQiXie);

    /**
     * 修改ID-07 三类医疗器械
     * 
     * @param tdmSanYiLiaoQiXie ID-07 三类医疗器械
     * @return 结果
     */
    public int updateTdmSanYiLiaoQiXie(TdmSanYiLiaoQiXie tdmSanYiLiaoQiXie);

    /**
     * 批量删除ID-07 三类医疗器械
     * 
     * @param ids 需要删除的ID-07 三类医疗器械主键集合
     * @return 结果
     */
    public int deleteTdmSanYiLiaoQiXieByIds(Long[] ids);

    /**
     * 删除ID-07 三类医疗器械信息
     * 
     * @param id ID-07 三类医疗器械主键
     * @return 结果
     */
    public int deleteTdmSanYiLiaoQiXieById(Long id);
}
