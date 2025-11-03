package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.admin.mapper.TdmDiBiaoShouLuMapper;
import com.ruoyi.web.admin.domain.TdmDiBiaoShouLu;
import com.ruoyi.web.admin.service.ITdmDiBiaoShouLuService;

/**
 * 地标收录Service业务层处理
 * 
 * @author ly
 * @date 2022-03-10
 */
@Service
public class TdmDiBiaoShouLuServiceImpl implements ITdmDiBiaoShouLuService 
{
    @Autowired
    private TdmDiBiaoShouLuMapper tdmDiBiaoShouLuMapper;

    /**
     * 查询地标收录
     * 
     * @param id 地标收录主键
     * @return 地标收录
     */
    @Override
    public TdmDiBiaoShouLu selectTdmDiBiaoShouLuById(Long id)
    {
        return tdmDiBiaoShouLuMapper.selectTdmDiBiaoShouLuById(id);
    }

    /**
     * 查询地标收录列表
     * 
     * @param tdmDiBiaoShouLu 地标收录
     * @return 地标收录
     */
    @Override
    public List<TdmDiBiaoShouLu> selectTdmDiBiaoShouLuList(TdmDiBiaoShouLu tdmDiBiaoShouLu)
    {
        return tdmDiBiaoShouLuMapper.selectTdmDiBiaoShouLuList(tdmDiBiaoShouLu);
    }

    /**
     * 新增地标收录
     * 
     * @param tdmDiBiaoShouLu 地标收录
     * @return 结果
     */
    @Override
    public int insertTdmDiBiaoShouLu(TdmDiBiaoShouLu tdmDiBiaoShouLu)
    {
        tdmDiBiaoShouLu.setCreateTime(DateUtils.getNowDate());
        return tdmDiBiaoShouLuMapper.insertTdmDiBiaoShouLu(tdmDiBiaoShouLu);
    }

    /**
     * 修改地标收录
     * 
     * @param tdmDiBiaoShouLu 地标收录
     * @return 结果
     */
    @Override
    public int updateTdmDiBiaoShouLu(TdmDiBiaoShouLu tdmDiBiaoShouLu)
    {
        tdmDiBiaoShouLu.setUpdateTime(DateUtils.getNowDate());
        return tdmDiBiaoShouLuMapper.updateTdmDiBiaoShouLu(tdmDiBiaoShouLu);
    }

    /**
     * 批量删除地标收录
     * 
     * @param ids 需要删除的地标收录主键
     * @return 结果
     */
    @Override
    public int deleteTdmDiBiaoShouLuByIds(Long[] ids)
    {
        return tdmDiBiaoShouLuMapper.deleteTdmDiBiaoShouLuByIds(ids);
    }

    /**
     * 删除地标收录信息
     * 
     * @param id 地标收录主键
     * @return 结果
     */
    @Override
    public int deleteTdmDiBiaoShouLuById(Long id)
    {
        return tdmDiBiaoShouLuMapper.deleteTdmDiBiaoShouLuById(id);
    }
}
