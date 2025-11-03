package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.admin.mapper.TdmBenCaoGangMuMapper;
import com.ruoyi.web.admin.domain.TdmBenCaoGangMu;
import com.ruoyi.web.admin.service.ITdmBenCaoGangMuService;

/**
 * 本草纲目Service业务层处理
 * 
 * @author ly
 * @date 2022-03-10
 */
@Service
public class TdmBenCaoGangMuServiceImpl implements ITdmBenCaoGangMuService 
{
    @Autowired
    private TdmBenCaoGangMuMapper tdmBenCaoGangMuMapper;

    /**
     * 查询本草纲目
     * 
     * @param id 本草纲目主键
     * @return 本草纲目
     */
    @Override
    public TdmBenCaoGangMu selectTdmBenCaoGangMuById(Integer id)
    {
        return tdmBenCaoGangMuMapper.selectTdmBenCaoGangMuById(id);
    }

    /**
     * 查询本草纲目列表
     * 
     * @param tdmBenCaoGangMu 本草纲目
     * @return 本草纲目
     */
    @Override
    public List<TdmBenCaoGangMu> selectTdmBenCaoGangMuList(TdmBenCaoGangMu tdmBenCaoGangMu)
    {
        return tdmBenCaoGangMuMapper.selectTdmBenCaoGangMuList(tdmBenCaoGangMu);
    }

    /**
     * 新增本草纲目
     * 
     * @param tdmBenCaoGangMu 本草纲目
     * @return 结果
     */
    @Override
    public int insertTdmBenCaoGangMu(TdmBenCaoGangMu tdmBenCaoGangMu)
    {
        tdmBenCaoGangMu.setCreateTime(DateUtils.getNowDate());
        return tdmBenCaoGangMuMapper.insertTdmBenCaoGangMu(tdmBenCaoGangMu);
    }

    /**
     * 修改本草纲目
     * 
     * @param tdmBenCaoGangMu 本草纲目
     * @return 结果
     */
    @Override
    public int updateTdmBenCaoGangMu(TdmBenCaoGangMu tdmBenCaoGangMu)
    {
        tdmBenCaoGangMu.setUpdateTime(DateUtils.getNowDate());
        return tdmBenCaoGangMuMapper.updateTdmBenCaoGangMu(tdmBenCaoGangMu);
    }

    /**
     * 批量删除本草纲目
     * 
     * @param ids 需要删除的本草纲目主键
     * @return 结果
     */
    @Override
    public int deleteTdmBenCaoGangMuByIds(Integer[] ids)
    {
        return tdmBenCaoGangMuMapper.deleteTdmBenCaoGangMuByIds(ids);
    }

    /**
     * 删除本草纲目信息
     * 
     * @param id 本草纲目主键
     * @return 结果
     */
    @Override
    public int deleteTdmBenCaoGangMuById(Integer id)
    {
        return tdmBenCaoGangMuMapper.deleteTdmBenCaoGangMuById(id);
    }
}
