package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKangTiYaoWu;

/**
 * 抗体药物Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmKangTiYaoWuService 
{
    /**
     * 查询抗体药物
     * 
     * @param id 抗体药物主键
     * @return 抗体药物
     */
    public TdmKangTiYaoWu selectTdmKangTiYaoWuById(Long id);

    /**
     * 查询抗体药物列表
     * 
     * @param tdmKangTiYaoWu 抗体药物
     * @return 抗体药物集合
     */
    public List<TdmKangTiYaoWu> selectTdmKangTiYaoWuList(TdmKangTiYaoWu tdmKangTiYaoWu);

    /**
     * 新增抗体药物
     * 
     * @param tdmKangTiYaoWu 抗体药物
     * @return 结果
     */
    public int insertTdmKangTiYaoWu(TdmKangTiYaoWu tdmKangTiYaoWu);

    /**
     * 修改抗体药物
     * 
     * @param tdmKangTiYaoWu 抗体药物
     * @return 结果
     */
    public int updateTdmKangTiYaoWu(TdmKangTiYaoWu tdmKangTiYaoWu);

    /**
     * 批量删除抗体药物
     * 
     * @param ids 需要删除的抗体药物主键集合
     * @return 结果
     */
    public int deleteTdmKangTiYaoWuByIds(Long[] ids);

    /**
     * 删除抗体药物信息
     * 
     * @param id 抗体药物主键
     * @return 结果
     */
    public int deleteTdmKangTiYaoWuById(Long id);
}
