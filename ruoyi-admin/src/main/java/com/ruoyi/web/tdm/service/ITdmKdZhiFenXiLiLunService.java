package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKdZhiFenXiLiLun;

/**
 * KD值分析理论Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmKdZhiFenXiLiLunService 
{
    /**
     * 查询KD值分析理论
     * 
     * @param id KD值分析理论主键
     * @return KD值分析理论
     */
    public TdmKdZhiFenXiLiLun selectTdmKdZhiFenXiLiLunById(Long id);

    /**
     * 查询KD值分析理论列表
     * 
     * @param tdmKdZhiFenXiLiLun KD值分析理论
     * @return KD值分析理论集合
     */
    public List<TdmKdZhiFenXiLiLun> selectTdmKdZhiFenXiLiLunList(TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun);

    /**
     * 新增KD值分析理论
     * 
     * @param tdmKdZhiFenXiLiLun KD值分析理论
     * @return 结果
     */
    public int insertTdmKdZhiFenXiLiLun(TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun);

    /**
     * 修改KD值分析理论
     * 
     * @param tdmKdZhiFenXiLiLun KD值分析理论
     * @return 结果
     */
    public int updateTdmKdZhiFenXiLiLun(TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun);

    /**
     * 批量删除KD值分析理论
     * 
     * @param ids 需要删除的KD值分析理论主键集合
     * @return 结果
     */
    public int deleteTdmKdZhiFenXiLiLunByIds(Long[] ids);

    /**
     * 删除KD值分析理论信息
     * 
     * @param id KD值分析理论主键
     * @return 结果
     */
    public int deleteTdmKdZhiFenXiLiLunById(Long id);
}
