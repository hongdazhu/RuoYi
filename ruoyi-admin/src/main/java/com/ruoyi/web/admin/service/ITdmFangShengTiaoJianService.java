package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmFangShengTiaoJian;

/**
 * 仿生条件Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmFangShengTiaoJianService 
{
    /**
     * 查询仿生条件
     * 
     * @param id 仿生条件主键
     * @return 仿生条件
     */
    public TdmFangShengTiaoJian selectTdmFangShengTiaoJianById(Long id);

    /**
     * 查询仿生条件列表
     * 
     * @param tdmFangShengTiaoJian 仿生条件
     * @return 仿生条件集合
     */
    public List<TdmFangShengTiaoJian> selectTdmFangShengTiaoJianList(TdmFangShengTiaoJian tdmFangShengTiaoJian);

    /**
     * 新增仿生条件
     * 
     * @param tdmFangShengTiaoJian 仿生条件
     * @return 结果
     */
    public int insertTdmFangShengTiaoJian(TdmFangShengTiaoJian tdmFangShengTiaoJian);

    /**
     * 修改仿生条件
     * 
     * @param tdmFangShengTiaoJian 仿生条件
     * @return 结果
     */
    public int updateTdmFangShengTiaoJian(TdmFangShengTiaoJian tdmFangShengTiaoJian);

    /**
     * 批量删除仿生条件
     * 
     * @param ids 需要删除的仿生条件主键集合
     * @return 结果
     */
    public int deleteTdmFangShengTiaoJianByIds(Long[] ids);

    /**
     * 删除仿生条件信息
     * 
     * @param id 仿生条件主键
     * @return 结果
     */
    public int deleteTdmFangShengTiaoJianById(Long id);
}
