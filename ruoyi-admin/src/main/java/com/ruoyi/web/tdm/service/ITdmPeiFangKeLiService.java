package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmPeiFangKeLi;

/**
 * 配方颗粒Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmPeiFangKeLiService 
{
    /**
     * 查询配方颗粒
     * 
     * @param id 配方颗粒主键
     * @return 配方颗粒
     */
    public TdmPeiFangKeLi selectTdmPeiFangKeLiById(Long id);

    /**
     * 查询配方颗粒列表
     * 
     * @param tdmPeiFangKeLi 配方颗粒
     * @return 配方颗粒集合
     */
    public List<TdmPeiFangKeLi> selectTdmPeiFangKeLiList(TdmPeiFangKeLi tdmPeiFangKeLi);

    /**
     * 新增配方颗粒
     * 
     * @param tdmPeiFangKeLi 配方颗粒
     * @return 结果
     */
    public int insertTdmPeiFangKeLi(TdmPeiFangKeLi tdmPeiFangKeLi);

    /**
     * 修改配方颗粒
     * 
     * @param tdmPeiFangKeLi 配方颗粒
     * @return 结果
     */
    public int updateTdmPeiFangKeLi(TdmPeiFangKeLi tdmPeiFangKeLi);

    /**
     * 批量删除配方颗粒
     * 
     * @param ids 需要删除的配方颗粒主键集合
     * @return 结果
     */
    public int deleteTdmPeiFangKeLiByIds(Long[] ids);

    /**
     * 删除配方颗粒信息
     * 
     * @param id 配方颗粒主键
     * @return 结果
     */
    public int deleteTdmPeiFangKeLiById(Long id);
}
