package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKdZhiShuJu;

/**
 * 值数据库管理Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmKdZhiShuJuService 
{
    /**
     * 查询值数据库管理
     * 
     * @param id 值数据库管理主键
     * @return 值数据库管理
     */
    public TdmKdZhiShuJu selectTdmKdZhiShuJuById(Long id);

    /**
     * 查询值数据库管理列表
     * 
     * @param tdmKdZhiShuJu 值数据库管理
     * @return 值数据库管理集合
     */
    public List<TdmKdZhiShuJu> selectTdmKdZhiShuJuList(TdmKdZhiShuJu tdmKdZhiShuJu);

    /**
     * 新增值数据库管理
     * 
     * @param tdmKdZhiShuJu 值数据库管理
     * @return 结果
     */
    public int insertTdmKdZhiShuJu(TdmKdZhiShuJu tdmKdZhiShuJu);

    /**
     * 修改值数据库管理
     * 
     * @param tdmKdZhiShuJu 值数据库管理
     * @return 结果
     */
    public int updateTdmKdZhiShuJu(TdmKdZhiShuJu tdmKdZhiShuJu);

    /**
     * 批量删除值数据库管理
     * 
     * @param ids 需要删除的值数据库管理主键集合
     * @return 结果
     */
    public int deleteTdmKdZhiShuJuByIds(Long[] ids);

    /**
     * 删除值数据库管理信息
     * 
     * @param id 值数据库管理主键
     * @return 结果
     */
    public int deleteTdmKdZhiShuJuById(Long id);
}
