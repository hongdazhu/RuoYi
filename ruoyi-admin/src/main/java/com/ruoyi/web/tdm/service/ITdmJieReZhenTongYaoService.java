package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmJieReZhenTongYao;

/**
 * ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmJieReZhenTongYaoService 
{
    /**
     * 查询ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     * 
     * @param id ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药主键
     * @return ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     */
    public TdmJieReZhenTongYao selectTdmJieReZhenTongYaoById(Long id);

    /**
     * 查询ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药列表
     * 
     * @param tdmJieReZhenTongYao ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     * @return ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药集合
     */
    public List<TdmJieReZhenTongYao> selectTdmJieReZhenTongYaoList(TdmJieReZhenTongYao tdmJieReZhenTongYao);

    /**
     * 新增ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     * 
     * @param tdmJieReZhenTongYao ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     * @return 结果
     */
    public int insertTdmJieReZhenTongYao(TdmJieReZhenTongYao tdmJieReZhenTongYao);

    /**
     * 修改ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     * 
     * @param tdmJieReZhenTongYao ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     * @return 结果
     */
    public int updateTdmJieReZhenTongYao(TdmJieReZhenTongYao tdmJieReZhenTongYao);

    /**
     * 批量删除ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     * 
     * @param ids 需要删除的ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药主键集合
     * @return 结果
     */
    public int deleteTdmJieReZhenTongYaoByIds(Long[] ids);

    /**
     * 删除ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药信息
     * 
     * @param id ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药主键
     * @return 结果
     */
    public int deleteTdmJieReZhenTongYaoById(Long id);
}
