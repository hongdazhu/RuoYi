package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmHuaHeWuKuMapper;
import com.ruoyi.web.tdm.domain.TdmHuaHeWuKu;
import com.ruoyi.web.tdm.service.ITdmHuaHeWuKuService;

/**
 *  ID-05 -23 化合物库Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmHuaHeWuKuServiceImpl implements ITdmHuaHeWuKuService 
{
    @Autowired
    private TdmHuaHeWuKuMapper tdmHuaHeWuKuMapper;

    /**
     * 查询 ID-05 -23 化合物库
     * 
     * @param id  ID-05 -23 化合物库主键
     * @return  ID-05 -23 化合物库
     */
    @Override
    public TdmHuaHeWuKu selectTdmHuaHeWuKuById(Long id)
    {
        return tdmHuaHeWuKuMapper.selectTdmHuaHeWuKuById(id);
    }

    /**
     * 查询 ID-05 -23 化合物库列表
     * 
     * @param tdmHuaHeWuKu  ID-05 -23 化合物库
     * @return  ID-05 -23 化合物库
     */
    @Override
    public List<TdmHuaHeWuKu> selectTdmHuaHeWuKuList(TdmHuaHeWuKu tdmHuaHeWuKu)
    {
        return tdmHuaHeWuKuMapper.selectTdmHuaHeWuKuList(tdmHuaHeWuKu);
    }

    /**
     * 新增 ID-05 -23 化合物库
     * 
     * @param tdmHuaHeWuKu  ID-05 -23 化合物库
     * @return 结果
     */
    @Override
    public int insertTdmHuaHeWuKu(TdmHuaHeWuKu tdmHuaHeWuKu)
    {
        tdmHuaHeWuKu.setCreateTime(DateUtils.getNowDate());
        return tdmHuaHeWuKuMapper.insertTdmHuaHeWuKu(tdmHuaHeWuKu);
    }

    /**
     * 修改 ID-05 -23 化合物库
     * 
     * @param tdmHuaHeWuKu  ID-05 -23 化合物库
     * @return 结果
     */
    @Override
    public int updateTdmHuaHeWuKu(TdmHuaHeWuKu tdmHuaHeWuKu)
    {
        tdmHuaHeWuKu.setUpdateTime(DateUtils.getNowDate());
        return tdmHuaHeWuKuMapper.updateTdmHuaHeWuKu(tdmHuaHeWuKu);
    }

    /**
     * 批量删除 ID-05 -23 化合物库
     * 
     * @param ids 需要删除的 ID-05 -23 化合物库主键
     * @return 结果
     */
    @Override
    public int deleteTdmHuaHeWuKuByIds(Long[] ids)
    {
        return tdmHuaHeWuKuMapper.deleteTdmHuaHeWuKuByIds(ids);
    }

    /**
     * 删除 ID-05 -23 化合物库信息
     * 
     * @param id  ID-05 -23 化合物库主键
     * @return 结果
     */
    @Override
    public int deleteTdmHuaHeWuKuById(Long id)
    {
        return tdmHuaHeWuKuMapper.deleteTdmHuaHeWuKuById(id);
    }
}
