package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * KD值知识库管理对象 tdm_kd_zhi_shi_ku
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmKdZhiShiKu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 1：实验向导 2：分析理论 */
    @Excel(name = "1：实验向导 2：分析理论")
    private Integer fenLei;

    /** 知识名称 */
    @Excel(name = "知识名称")
    private String zhiShiMingCheng;

    /** 知识内容 */
    @Excel(name = "知识内容")
    private String zhiShiNeiRong;

    /** 参考链接 */
    @Excel(name = "参考链接")
    private String canKaoLianJie;

    /** 参考附件 */
    @Excel(name = "参考附件")
    private String canKaoFuJian;

    /** 创建人id */
    @Excel(name = "创建人id")
    private String createById;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createByName;

    /** 修改人id */
    @Excel(name = "修改人id")
    private String updateById;

    /** 修改人 */
    @Excel(name = "修改人")
    private String updateByName;

    /** 审核 */
    @Excel(name = "审核")
    private Long shenHe;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setFenLei(Integer fenLei) 
    {
        this.fenLei = fenLei;
    }

    public Integer getFenLei() 
    {
        return fenLei;
    }
    public void setZhiShiMingCheng(String zhiShiMingCheng) 
    {
        this.zhiShiMingCheng = zhiShiMingCheng;
    }

    public String getZhiShiMingCheng() 
    {
        return zhiShiMingCheng;
    }
    public void setZhiShiNeiRong(String zhiShiNeiRong) 
    {
        this.zhiShiNeiRong = zhiShiNeiRong;
    }

    public String getZhiShiNeiRong() 
    {
        return zhiShiNeiRong;
    }
    public void setCanKaoLianJie(String canKaoLianJie) 
    {
        this.canKaoLianJie = canKaoLianJie;
    }

    public String getCanKaoLianJie() 
    {
        return canKaoLianJie;
    }
    public void setCanKaoFuJian(String canKaoFuJian) 
    {
        this.canKaoFuJian = canKaoFuJian;
    }

    public String getCanKaoFuJian() 
    {
        return canKaoFuJian;
    }
    public void setCreateById(String createById) 
    {
        this.createById = createById;
    }

    public String getCreateById() 
    {
        return createById;
    }
    public void setCreateByName(String createByName) 
    {
        this.createByName = createByName;
    }

    public String getCreateByName() 
    {
        return createByName;
    }
    public void setUpdateById(String updateById) 
    {
        this.updateById = updateById;
    }

    public String getUpdateById() 
    {
        return updateById;
    }
    public void setUpdateByName(String updateByName) 
    {
        this.updateByName = updateByName;
    }

    public String getUpdateByName() 
    {
        return updateByName;
    }
    public void setShenHe(Long shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe() 
    {
        return shenHe;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("fenLei", getFenLei())
            .append("zhiShiMingCheng", getZhiShiMingCheng())
            .append("zhiShiNeiRong", getZhiShiNeiRong())
            .append("canKaoLianJie", getCanKaoLianJie())
            .append("canKaoFuJian", getCanKaoFuJian())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .append("typeId", getTypeId())
            .toString();
    }
}
