package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmGuoMinWuShuJu;

/**
 * 过敏物数据库管理Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmGuoMinWuShuJuService 
{
    /**
     * 查询过敏物数据库管理
     * 
     * @param id 过敏物数据库管理主键
     * @return 过敏物数据库管理
     */
    public TdmGuoMinWuShuJu selectTdmGuoMinWuShuJuById(Long id);

    /**
     * 查询过敏物数据库管理列表
     * 
     * @param tdmGuoMinWuShuJu 过敏物数据库管理
     * @return 过敏物数据库管理集合
     */
    public List<TdmGuoMinWuShuJu> selectTdmGuoMinWuShuJuList(TdmGuoMinWuShuJu tdmGuoMinWuShuJu);

    /**
     * 新增过敏物数据库管理
     * 
     * @param tdmGuoMinWuShuJu 过敏物数据库管理
     * @return 结果
     */
    public int insertTdmGuoMinWuShuJu(TdmGuoMinWuShuJu tdmGuoMinWuShuJu);

    /**
     * 修改过敏物数据库管理
     * 
     * @param tdmGuoMinWuShuJu 过敏物数据库管理
     * @return 结果
     */
    public int updateTdmGuoMinWuShuJu(TdmGuoMinWuShuJu tdmGuoMinWuShuJu);

    /**
     * 批量删除过敏物数据库管理
     * 
     * @param ids 需要删除的过敏物数据库管理主键集合
     * @return 结果
     */
    public int deleteTdmGuoMinWuShuJuByIds(Long[] ids);

    /**
     * 删除过敏物数据库管理信息
     * 
     * @param id 过敏物数据库管理主键
     * @return 结果
     */
    public int deleteTdmGuoMinWuShuJuById(Long id);
}
