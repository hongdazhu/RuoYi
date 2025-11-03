package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmYuanLiMapper;
import com.ruoyi.web.tdmdata.domain.TdmYuanLi;
import com.ruoyi.web.tdmdata.service.ITdmYuanLiService;

/**
 * 理论知识  原理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmYuanLiServiceImpl implements ITdmYuanLiService 
{
    @Autowired
    private TdmYuanLiMapper tdmYuanLiMapper;

    /**
     * 查询理论知识  原理
     * 
     * @param id 理论知识  原理主键
     * @return 理论知识  原理
     */
    @Override
    public TdmYuanLi selectTdmYuanLiById(Long id)
    {
        return tdmYuanLiMapper.selectTdmYuanLiById(id);
    }

    /**
     * 查询理论知识  原理列表
     * 
     * @param tdmYuanLi 理论知识  原理
     * @return 理论知识  原理
     */
    @Override
    public List<TdmYuanLi> selectTdmYuanLiList(TdmYuanLi tdmYuanLi)
    {
        return tdmYuanLiMapper.selectTdmYuanLiList(tdmYuanLi);
    }

    /**
     * 新增理论知识  原理
     * 
     * @param tdmYuanLi 理论知识  原理
     * @return 结果
     */
    @Override
    public int insertTdmYuanLi(TdmYuanLi tdmYuanLi)
    {
        tdmYuanLi.setCreateTime(DateUtils.getNowDate());
        return tdmYuanLiMapper.insertTdmYuanLi(tdmYuanLi);
    }

    /**
     * 修改理论知识  原理
     * 
     * @param tdmYuanLi 理论知识  原理
     * @return 结果
     */
    @Override
    public int updateTdmYuanLi(TdmYuanLi tdmYuanLi)
    {
        tdmYuanLi.setUpdateTime(DateUtils.getNowDate());
        return tdmYuanLiMapper.updateTdmYuanLi(tdmYuanLi);
    }

    /**
     * 批量删除理论知识  原理
     * 
     * @param ids 需要删除的理论知识  原理主键
     * @return 结果
     */
    @Override
    public int deleteTdmYuanLiByIds(Long[] ids)
    {
        return tdmYuanLiMapper.deleteTdmYuanLiByIds(ids);
    }

    /**
     * 删除理论知识  原理信息
     * 
     * @param id 理论知识  原理主键
     * @return 结果
     */
    @Override
    public int deleteTdmYuanLiById(Long id)
    {
        return tdmYuanLiMapper.deleteTdmYuanLiById(id);
    }
}
