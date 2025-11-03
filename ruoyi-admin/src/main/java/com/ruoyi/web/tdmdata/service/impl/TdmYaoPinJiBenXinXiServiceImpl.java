package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmYaoPinJiBenXinXiMapper;
import com.ruoyi.web.tdmdata.domain.TdmYaoPinJiBenXinXi;
import com.ruoyi.web.tdmdata.service.ITdmYaoPinJiBenXinXiService;

/**
 * 药品基本信息管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmYaoPinJiBenXinXiServiceImpl implements ITdmYaoPinJiBenXinXiService 
{
    @Autowired
    private TdmYaoPinJiBenXinXiMapper tdmYaoPinJiBenXinXiMapper;

    /**
     * 查询药品基本信息管理
     * 
     * @param id 药品基本信息管理主键
     * @return 药品基本信息管理
     */
    @Override
    public TdmYaoPinJiBenXinXi selectTdmYaoPinJiBenXinXiById(Long id)
    {
        return tdmYaoPinJiBenXinXiMapper.selectTdmYaoPinJiBenXinXiById(id);
    }

    /**
     * 查询药品基本信息管理列表
     * 
     * @param tdmYaoPinJiBenXinXi 药品基本信息管理
     * @return 药品基本信息管理
     */
    @Override
    public List<TdmYaoPinJiBenXinXi> selectTdmYaoPinJiBenXinXiList(TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi)
    {
        return tdmYaoPinJiBenXinXiMapper.selectTdmYaoPinJiBenXinXiList(tdmYaoPinJiBenXinXi);
    }

    /**
     * 新增药品基本信息管理
     * 
     * @param tdmYaoPinJiBenXinXi 药品基本信息管理
     * @return 结果
     */
    @Override
    public int insertTdmYaoPinJiBenXinXi(TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi)
    {
        tdmYaoPinJiBenXinXi.setCreateTime(DateUtils.getNowDate());
        return tdmYaoPinJiBenXinXiMapper.insertTdmYaoPinJiBenXinXi(tdmYaoPinJiBenXinXi);
    }

    /**
     * 修改药品基本信息管理
     * 
     * @param tdmYaoPinJiBenXinXi 药品基本信息管理
     * @return 结果
     */
    @Override
    public int updateTdmYaoPinJiBenXinXi(TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi)
    {
        tdmYaoPinJiBenXinXi.setUpdateTime(DateUtils.getNowDate());
        return tdmYaoPinJiBenXinXiMapper.updateTdmYaoPinJiBenXinXi(tdmYaoPinJiBenXinXi);
    }

    /**
     * 批量删除药品基本信息管理
     * 
     * @param ids 需要删除的药品基本信息管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoPinJiBenXinXiByIds(Long[] ids)
    {
        return tdmYaoPinJiBenXinXiMapper.deleteTdmYaoPinJiBenXinXiByIds(ids);
    }

    /**
     * 删除药品基本信息管理信息
     * 
     * @param id 药品基本信息管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoPinJiBenXinXiById(Long id)
    {
        return tdmYaoPinJiBenXinXiMapper.deleteTdmYaoPinJiBenXinXiById(id);
    }
}
