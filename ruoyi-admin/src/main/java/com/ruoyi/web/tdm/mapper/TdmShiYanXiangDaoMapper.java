package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmShiYanXiangDao;

/**
 * 实验向导Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmShiYanXiangDaoMapper 
{
    /**
     * 查询实验向导
     * 
     * @param id 实验向导主键
     * @return 实验向导
     */
    public TdmShiYanXiangDao selectTdmShiYanXiangDaoById(Long id);

    /**
     * 查询实验向导列表
     * 
     * @param tdmShiYanXiangDao 实验向导
     * @return 实验向导集合
     */
    public List<TdmShiYanXiangDao> selectTdmShiYanXiangDaoList(TdmShiYanXiangDao tdmShiYanXiangDao);

    /**
     * 新增实验向导
     * 
     * @param tdmShiYanXiangDao 实验向导
     * @return 结果
     */
    public int insertTdmShiYanXiangDao(TdmShiYanXiangDao tdmShiYanXiangDao);

    /**
     * 修改实验向导
     * 
     * @param tdmShiYanXiangDao 实验向导
     * @return 结果
     */
    public int updateTdmShiYanXiangDao(TdmShiYanXiangDao tdmShiYanXiangDao);

    /**
     * 删除实验向导
     * 
     * @param id 实验向导主键
     * @return 结果
     */
    public int deleteTdmShiYanXiangDaoById(Long id);

    /**
     * 批量删除实验向导
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmShiYanXiangDaoByIds(Long[] ids);
}
