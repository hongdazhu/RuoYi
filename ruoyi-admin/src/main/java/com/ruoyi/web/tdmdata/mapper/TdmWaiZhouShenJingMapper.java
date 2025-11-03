package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmWaiZhouShenJing;

/**
 * ID-05 -21 -32 外周神经系统药物Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmWaiZhouShenJingMapper 
{
    /**
     * 查询ID-05 -21 -32 外周神经系统药物
     * 
     * @param id ID-05 -21 -32 外周神经系统药物主键
     * @return ID-05 -21 -32 外周神经系统药物
     */
    public TdmWaiZhouShenJing selectTdmWaiZhouShenJingById(Long id);

    /**
     * 查询ID-05 -21 -32 外周神经系统药物列表
     * 
     * @param tdmWaiZhouShenJing ID-05 -21 -32 外周神经系统药物
     * @return ID-05 -21 -32 外周神经系统药物集合
     */
    public List<TdmWaiZhouShenJing> selectTdmWaiZhouShenJingList(TdmWaiZhouShenJing tdmWaiZhouShenJing);

    /**
     * 新增ID-05 -21 -32 外周神经系统药物
     * 
     * @param tdmWaiZhouShenJing ID-05 -21 -32 外周神经系统药物
     * @return 结果
     */
    public int insertTdmWaiZhouShenJing(TdmWaiZhouShenJing tdmWaiZhouShenJing);

    /**
     * 修改ID-05 -21 -32 外周神经系统药物
     * 
     * @param tdmWaiZhouShenJing ID-05 -21 -32 外周神经系统药物
     * @return 结果
     */
    public int updateTdmWaiZhouShenJing(TdmWaiZhouShenJing tdmWaiZhouShenJing);

    /**
     * 删除ID-05 -21 -32 外周神经系统药物
     * 
     * @param id ID-05 -21 -32 外周神经系统药物主键
     * @return 结果
     */
    public int deleteTdmWaiZhouShenJingById(Long id);

    /**
     * 批量删除ID-05 -21 -32 外周神经系统药物
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmWaiZhouShenJingByIds(Long[] ids);
}
