package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmYiMiaoMapper;
import com.ruoyi.web.tdmdata.domain.TdmYiMiao;
import com.ruoyi.web.tdmdata.service.ITdmYiMiaoService;

/**
 * 疫苗Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmYiMiaoServiceImpl implements ITdmYiMiaoService 
{
    @Autowired
    private TdmYiMiaoMapper tdmYiMiaoMapper;

    /**
     * 查询疫苗
     * 
     * @param id 疫苗主键
     * @return 疫苗
     */
    @Override
    public TdmYiMiao selectTdmYiMiaoById(Long id)
    {
        return tdmYiMiaoMapper.selectTdmYiMiaoById(id);
    }

    /**
     * 查询疫苗列表
     * 
     * @param tdmYiMiao 疫苗
     * @return 疫苗
     */
    @Override
    public List<TdmYiMiao> selectTdmYiMiaoList(TdmYiMiao tdmYiMiao)
    {
        return tdmYiMiaoMapper.selectTdmYiMiaoList(tdmYiMiao);
    }

    /**
     * 新增疫苗
     * 
     * @param tdmYiMiao 疫苗
     * @return 结果
     */
    @Override
    public int insertTdmYiMiao(TdmYiMiao tdmYiMiao)
    {
        tdmYiMiao.setCreateTime(DateUtils.getNowDate());
        return tdmYiMiaoMapper.insertTdmYiMiao(tdmYiMiao);
    }

    /**
     * 修改疫苗
     * 
     * @param tdmYiMiao 疫苗
     * @return 结果
     */
    @Override
    public int updateTdmYiMiao(TdmYiMiao tdmYiMiao)
    {
        tdmYiMiao.setUpdateTime(DateUtils.getNowDate());
        return tdmYiMiaoMapper.updateTdmYiMiao(tdmYiMiao);
    }

    /**
     * 批量删除疫苗
     * 
     * @param ids 需要删除的疫苗主键
     * @return 结果
     */
    @Override
    public int deleteTdmYiMiaoByIds(Long[] ids)
    {
        return tdmYiMiaoMapper.deleteTdmYiMiaoByIds(ids);
    }

    /**
     * 删除疫苗信息
     * 
     * @param id 疫苗主键
     * @return 结果
     */
    @Override
    public int deleteTdmYiMiaoById(Long id)
    {
        return tdmYiMiaoMapper.deleteTdmYiMiaoById(id);
    }
}
