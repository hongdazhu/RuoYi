package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKangZhongLiuYaoWu;

/**
 * ID-05 -21 -36 抗肿瘤药物Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmKangZhongLiuYaoWuService 
{
    /**
     * 查询ID-05 -21 -36 抗肿瘤药物
     * 
     * @param id ID-05 -21 -36 抗肿瘤药物主键
     * @return ID-05 -21 -36 抗肿瘤药物
     */
    public TdmKangZhongLiuYaoWu selectTdmKangZhongLiuYaoWuById(Long id);

    /**
     * 查询ID-05 -21 -36 抗肿瘤药物列表
     * 
     * @param tdmKangZhongLiuYaoWu ID-05 -21 -36 抗肿瘤药物
     * @return ID-05 -21 -36 抗肿瘤药物集合
     */
    public List<TdmKangZhongLiuYaoWu> selectTdmKangZhongLiuYaoWuList(TdmKangZhongLiuYaoWu tdmKangZhongLiuYaoWu);

    /**
     * 新增ID-05 -21 -36 抗肿瘤药物
     * 
     * @param tdmKangZhongLiuYaoWu ID-05 -21 -36 抗肿瘤药物
     * @return 结果
     */
    public int insertTdmKangZhongLiuYaoWu(TdmKangZhongLiuYaoWu tdmKangZhongLiuYaoWu);

    /**
     * 修改ID-05 -21 -36 抗肿瘤药物
     * 
     * @param tdmKangZhongLiuYaoWu ID-05 -21 -36 抗肿瘤药物
     * @return 结果
     */
    public int updateTdmKangZhongLiuYaoWu(TdmKangZhongLiuYaoWu tdmKangZhongLiuYaoWu);

    /**
     * 批量删除ID-05 -21 -36 抗肿瘤药物
     * 
     * @param ids 需要删除的ID-05 -21 -36 抗肿瘤药物主键集合
     * @return 结果
     */
    public int deleteTdmKangZhongLiuYaoWuByIds(Long[] ids);

    /**
     * 删除ID-05 -21 -36 抗肿瘤药物信息
     * 
     * @param id ID-05 -21 -36 抗肿瘤药物主键
     * @return 结果
     */
    public int deleteTdmKangZhongLiuYaoWuById(Long id);
}
