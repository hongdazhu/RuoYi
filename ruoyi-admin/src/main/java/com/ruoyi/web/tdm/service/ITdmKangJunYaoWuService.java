package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKangJunYaoWu;

/**
 * ID-05 -21 -38 合成抗菌药物及其他抗感染药物Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmKangJunYaoWuService 
{
    /**
     * 查询ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param id ID-05 -21 -38 合成抗菌药物及其他抗感染药物主键
     * @return ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     */
    public TdmKangJunYaoWu selectTdmKangJunYaoWuById(Long id);

    /**
     * 查询ID-05 -21 -38 合成抗菌药物及其他抗感染药物列表
     * 
     * @param tdmKangJunYaoWu ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * @return ID-05 -21 -38 合成抗菌药物及其他抗感染药物集合
     */
    public List<TdmKangJunYaoWu> selectTdmKangJunYaoWuList(TdmKangJunYaoWu tdmKangJunYaoWu);

    /**
     * 新增ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param tdmKangJunYaoWu ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * @return 结果
     */
    public int insertTdmKangJunYaoWu(TdmKangJunYaoWu tdmKangJunYaoWu);

    /**
     * 修改ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param tdmKangJunYaoWu ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * @return 结果
     */
    public int updateTdmKangJunYaoWu(TdmKangJunYaoWu tdmKangJunYaoWu);

    /**
     * 批量删除ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param ids 需要删除的ID-05 -21 -38 合成抗菌药物及其他抗感染药物主键集合
     * @return 结果
     */
    public int deleteTdmKangJunYaoWuByIds(Long[] ids);

    /**
     * 删除ID-05 -21 -38 合成抗菌药物及其他抗感染药物信息
     * 
     * @param id ID-05 -21 -38 合成抗菌药物及其他抗感染药物主键
     * @return 结果
     */
    public int deleteTdmKangJunYaoWuById(Long id);
}
