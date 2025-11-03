package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmYaoWuXiangHuMapper;
import com.ruoyi.web.tdmdata.domain.TdmYaoWuXiangHu;
import com.ruoyi.web.tdmdata.service.ITdmYaoWuXiangHuService;

/**
 * id_11   -24  药物相互作用Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmYaoWuXiangHuServiceImpl implements ITdmYaoWuXiangHuService 
{
    @Autowired
    private TdmYaoWuXiangHuMapper tdmYaoWuXiangHuMapper;

    /**
     * 查询id_11   -24  药物相互作用
     * 
     * @param id id_11   -24  药物相互作用主键
     * @return id_11   -24  药物相互作用
     */
    @Override
    public TdmYaoWuXiangHu selectTdmYaoWuXiangHuById(Long id)
    {
        return tdmYaoWuXiangHuMapper.selectTdmYaoWuXiangHuById(id);
    }

    /**
     * 查询id_11   -24  药物相互作用列表
     * 
     * @param tdmYaoWuXiangHu id_11   -24  药物相互作用
     * @return id_11   -24  药物相互作用
     */
    @Override
    public List<TdmYaoWuXiangHu> selectTdmYaoWuXiangHuList(TdmYaoWuXiangHu tdmYaoWuXiangHu)
    {
        return tdmYaoWuXiangHuMapper.selectTdmYaoWuXiangHuList(tdmYaoWuXiangHu);
    }

    /**
     * 新增id_11   -24  药物相互作用
     * 
     * @param tdmYaoWuXiangHu id_11   -24  药物相互作用
     * @return 结果
     */
    @Override
    public int insertTdmYaoWuXiangHu(TdmYaoWuXiangHu tdmYaoWuXiangHu)
    {
        return tdmYaoWuXiangHuMapper.insertTdmYaoWuXiangHu(tdmYaoWuXiangHu);
    }

    /**
     * 修改id_11   -24  药物相互作用
     * 
     * @param tdmYaoWuXiangHu id_11   -24  药物相互作用
     * @return 结果
     */
    @Override
    public int updateTdmYaoWuXiangHu(TdmYaoWuXiangHu tdmYaoWuXiangHu)
    {
        return tdmYaoWuXiangHuMapper.updateTdmYaoWuXiangHu(tdmYaoWuXiangHu);
    }

    /**
     * 批量删除id_11   -24  药物相互作用
     * 
     * @param ids 需要删除的id_11   -24  药物相互作用主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoWuXiangHuByIds(Long[] ids)
    {
        return tdmYaoWuXiangHuMapper.deleteTdmYaoWuXiangHuByIds(ids);
    }

    /**
     * 删除id_11   -24  药物相互作用信息
     * 
     * @param id id_11   -24  药物相互作用主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoWuXiangHuById(Long id)
    {
        return tdmYaoWuXiangHuMapper.deleteTdmYaoWuXiangHuById(id);
    }
}
