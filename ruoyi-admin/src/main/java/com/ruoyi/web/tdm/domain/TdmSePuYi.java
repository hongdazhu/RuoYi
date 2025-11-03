package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 色谱仪对象 tdm_se_pu_yi
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmSePuYi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 色谱仪类型 1:Shimadzu 2:Agilent 3: Waters 4:依利特 */
    @Excel(name = "色谱仪类型 1:Shimadzu 2:Agilent 3: Waters 4:依利特")
    private Long mingCheng;

    /** 色谱仪名称 */
    @Excel(name = "色谱仪名称")
    private String sePuYiMingChen;

    /** 进样系统 */
    @Excel(name = "进样系统")
    private String jinYangXiTong;

    /** 输液系统 */
    @Excel(name = "输液系统")
    private String shuYeXiTong;

    /** 检查系统 */
    @Excel(name = "检查系统")
    private String jianCeXiTong;

    /** 特色功能 */
    @Excel(name = "特色功能")
    private String teSeGongNeng;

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
    public void setMingCheng(Long mingCheng) 
    {
        this.mingCheng = mingCheng;
    }

    public Long getMingCheng() 
    {
        return mingCheng;
    }
    public void setSePuYiMingChen(String sePuYiMingChen) 
    {
        this.sePuYiMingChen = sePuYiMingChen;
    }

    public String getSePuYiMingChen() 
    {
        return sePuYiMingChen;
    }
    public void setJinYangXiTong(String jinYangXiTong) 
    {
        this.jinYangXiTong = jinYangXiTong;
    }

    public String getJinYangXiTong() 
    {
        return jinYangXiTong;
    }
    public void setShuYeXiTong(String shuYeXiTong) 
    {
        this.shuYeXiTong = shuYeXiTong;
    }

    public String getShuYeXiTong() 
    {
        return shuYeXiTong;
    }
    public void setJianCeXiTong(String jianCeXiTong) 
    {
        this.jianCeXiTong = jianCeXiTong;
    }

    public String getJianCeXiTong() 
    {
        return jianCeXiTong;
    }
    public void setTeSeGongNeng(String teSeGongNeng) 
    {
        this.teSeGongNeng = teSeGongNeng;
    }

    public String getTeSeGongNeng() 
    {
        return teSeGongNeng;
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
            .append("mingCheng", getMingCheng())
            .append("sePuYiMingChen", getSePuYiMingChen())
            .append("jinYangXiTong", getJinYangXiTong())
            .append("shuYeXiTong", getShuYeXiTong())
            .append("jianCeXiTong", getJianCeXiTong())
            .append("teSeGongNeng", getTeSeGongNeng())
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
