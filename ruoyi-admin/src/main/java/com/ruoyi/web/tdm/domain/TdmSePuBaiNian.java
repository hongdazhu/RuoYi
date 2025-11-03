package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 色谱百年对象 tdm_se_pu_bai_nian
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmSePuBaiNian extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createByName;

    /** 修改人 */
    @Excel(name = "修改人")
    private String updateByName;

    /** 1 柱吸附色谱技术、2 气-液分配色谱、3 液-固吸附色谱、4 生物色谱分析技术 */
    @Excel(name = "1 柱吸附色谱技术、2 气-液分配色谱、3 液-固吸附色谱、4 生物色谱分析技术")
    private Long baiNianType;

    /** 文件内容 */
    @Excel(name = "文件内容")
    private String content;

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
    public void setCreateByName(String createByName)
    {
        this.createByName = createByName;
    }

    public String getCreateByName()
    {
        return createByName;
    }
    public void setUpdateByName(String updateByName)
    {
        this.updateByName = updateByName;
    }

    public String getUpdateByName()
    {
        return updateByName;
    }
    public void setBaiNianType(Long baiNianType)
    {
        this.baiNianType = baiNianType;
    }

    public Long getBaiNianType()
    {
        return baiNianType;
    }
    public void setContent(String content)
    {
        this.content = content;
    }

    public String getContent()
    {
        return content;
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
                .append("createByName", getCreateByName())
                .append("createTime", getCreateTime())
                .append("updateByName", getUpdateByName())
                .append("updateTime", getUpdateTime())
                .append("baiNianType", getBaiNianType())
                .append("content", getContent())
                .append("shenHe", getShenHe())
                .append("typeId", getTypeId())
                .toString();
    }
}