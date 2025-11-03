package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmKangJunYaoWuMapper;
import com.ruoyi.web.tdm.domain.TdmKangJunYaoWu;
import com.ruoyi.web.tdm.service.ITdmKangJunYaoWuService;

/**
 * ID-05 -21 -38 合成抗菌药物及其他抗感染药物Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmKangJunYaoWuServiceImpl implements ITdmKangJunYaoWuService 
{
    @Autowired
    private TdmKangJunYaoWuMapper tdmKangJunYaoWuMapper;

    /**
     * 查询ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param id ID-05 -21 -38 合成抗菌药物及其他抗感染药物主键
     * @return ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     */
    @Override
    public TdmKangJunYaoWu selectTdmKangJunYaoWuById(Long id)
    {
        return tdmKangJunYaoWuMapper.selectTdmKangJunYaoWuById(id);
    }

    /**
     * 查询ID-05 -21 -38 合成抗菌药物及其他抗感染药物列表
     * 
     * @param tdmKangJunYaoWu ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * @return ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     */
    @Override
    public List<TdmKangJunYaoWu> selectTdmKangJunYaoWuList(TdmKangJunYaoWu tdmKangJunYaoWu)
    {
        return tdmKangJunYaoWuMapper.selectTdmKangJunYaoWuList(tdmKangJunYaoWu);
    }

    /**
     * 新增ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param tdmKangJunYaoWu ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * @return 结果
     */
    @Override
    public int insertTdmKangJunYaoWu(TdmKangJunYaoWu tdmKangJunYaoWu)
    {
        tdmKangJunYaoWu.setCreateTime(DateUtils.getNowDate());
        return tdmKangJunYaoWuMapper.insertTdmKangJunYaoWu(tdmKangJunYaoWu);
    }

    /**
     * 修改ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param tdmKangJunYaoWu ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * @return 结果
     */
    @Override
    public int updateTdmKangJunYaoWu(TdmKangJunYaoWu tdmKangJunYaoWu)
    {
        tdmKangJunYaoWu.setUpdateTime(DateUtils.getNowDate());
        return tdmKangJunYaoWuMapper.updateTdmKangJunYaoWu(tdmKangJunYaoWu);
    }

    /**
     * 批量删除ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     * 
     * @param ids 需要删除的ID-05 -21 -38 合成抗菌药物及其他抗感染药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmKangJunYaoWuByIds(Long[] ids)
    {
        return tdmKangJunYaoWuMapper.deleteTdmKangJunYaoWuByIds(ids);
    }

    /**
     * 删除ID-05 -21 -38 合成抗菌药物及其他抗感染药物信息
     * 
     * @param id ID-05 -21 -38 合成抗菌药物及其他抗感染药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmKangJunYaoWuById(Long id)
    {
        return tdmKangJunYaoWuMapper.deleteTdmKangJunYaoWuById(id);
    }
}
