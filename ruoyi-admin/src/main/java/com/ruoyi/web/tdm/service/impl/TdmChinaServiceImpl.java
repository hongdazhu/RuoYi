package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmChinaMapper;
import com.ruoyi.web.tdm.domain.TdmChina;
import com.ruoyi.web.tdm.service.ITdmChinaService;

/**
 * -32中国天然产物化学成分库Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmChinaServiceImpl implements ITdmChinaService 
{
    @Autowired
    private TdmChinaMapper tdmChinaMapper;

    /**
     * 查询-32中国天然产物化学成分库
     * 
     * @param id -32中国天然产物化学成分库主键
     * @return -32中国天然产物化学成分库
     */
    @Override
    public TdmChina selectTdmChinaById(Long id)
    {
        return tdmChinaMapper.selectTdmChinaById(id);
    }

    /**
     * 查询-32中国天然产物化学成分库列表
     * 
     * @param tdmChina -32中国天然产物化学成分库
     * @return -32中国天然产物化学成分库
     */
    @Override
    public List<TdmChina> selectTdmChinaList(TdmChina tdmChina)
    {
        return tdmChinaMapper.selectTdmChinaList(tdmChina);
    }

    /**
     * 新增-32中国天然产物化学成分库
     * 
     * @param tdmChina -32中国天然产物化学成分库
     * @return 结果
     */
    @Override
    public int insertTdmChina(TdmChina tdmChina)
    {
        return tdmChinaMapper.insertTdmChina(tdmChina);
    }

    /**
     * 修改-32中国天然产物化学成分库
     * 
     * @param tdmChina -32中国天然产物化学成分库
     * @return 结果
     */
    @Override
    public int updateTdmChina(TdmChina tdmChina)
    {
        return tdmChinaMapper.updateTdmChina(tdmChina);
    }

    /**
     * 批量删除-32中国天然产物化学成分库
     * 
     * @param ids 需要删除的-32中国天然产物化学成分库主键
     * @return 结果
     */
    @Override
    public int deleteTdmChinaByIds(Long[] ids)
    {
        return tdmChinaMapper.deleteTdmChinaByIds(ids);
    }

    /**
     * 删除-32中国天然产物化学成分库信息
     * 
     * @param id -32中国天然产物化学成分库主键
     * @return 结果
     */
    @Override
    public int deleteTdmChinaById(Long id)
    {
        return tdmChinaMapper.deleteTdmChinaById(id);
    }
}
