package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmLianJieShuJuKu;

/**
 * ID-12 -21 -31 链接数据库Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmLianJieShuJuKuService 
{
    /**
     * 查询ID-12 -21 -31 链接数据库
     * 
     * @param id ID-12 -21 -31 链接数据库主键
     * @return ID-12 -21 -31 链接数据库
     */
    public TdmLianJieShuJuKu selectTdmLianJieShuJuKuById(Long id);

    /**
     * 查询ID-12 -21 -31 链接数据库列表
     * 
     * @param tdmLianJieShuJuKu ID-12 -21 -31 链接数据库
     * @return ID-12 -21 -31 链接数据库集合
     */
    public List<TdmLianJieShuJuKu> selectTdmLianJieShuJuKuList(TdmLianJieShuJuKu tdmLianJieShuJuKu);

    /**
     * 新增ID-12 -21 -31 链接数据库
     * 
     * @param tdmLianJieShuJuKu ID-12 -21 -31 链接数据库
     * @return 结果
     */
    public int insertTdmLianJieShuJuKu(TdmLianJieShuJuKu tdmLianJieShuJuKu);

    /**
     * 修改ID-12 -21 -31 链接数据库
     * 
     * @param tdmLianJieShuJuKu ID-12 -21 -31 链接数据库
     * @return 结果
     */
    public int updateTdmLianJieShuJuKu(TdmLianJieShuJuKu tdmLianJieShuJuKu);

    /**
     * 批量删除ID-12 -21 -31 链接数据库
     * 
     * @param ids 需要删除的ID-12 -21 -31 链接数据库主键集合
     * @return 结果
     */
    public int deleteTdmLianJieShuJuKuByIds(Long[] ids);

    /**
     * 删除ID-12 -21 -31 链接数据库信息
     * 
     * @param id ID-12 -21 -31 链接数据库主键
     * @return 结果
     */
    public int deleteTdmLianJieShuJuKuById(Long id);
}
