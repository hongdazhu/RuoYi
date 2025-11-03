package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 过敏物数据库管理对象 tdm_guo_min_wu_shu_ju
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmGuoMinWuShuJu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物 */
    @Excel(name = "10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物")
    private String typeId;

    /** 1：中药注射剂 2：复杂体系目标物 */
    @Excel(name = "1：中药注射剂 2：复杂体系目标物")
    private Integer guoMinWuFenLei;

    /** 名称 */
    @Excel(name = "名称")
    private String mingCheng;

    /** 英文名 */
    @Excel(name = "英文名")
    private String yingWenMing;

    /** 详细内容 */
    @Excel(name = "详细内容")
    private String xiangXiNeiRong;

    /** 组分 */
    @Excel(name = "组分")
    private String zuFen;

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

    /** 状态 */
    @Excel(name = "状态")
    private Long zhuangTai;

    /** 备注 */
    @Excel(name = "备注")
    private String beiZhu;

    /** 审核状态 */
    @Excel(name = "审核状态")
    private Long shenHe;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public Integer getGuoMinWuFenLei()
    {
        return guoMinWuFenLei;
    }
    public void setMingCheng(String mingCheng) 
    {
        this.mingCheng = mingCheng;
    }

    public String getMingCheng() 
    {
        return mingCheng;
    }
    public void setYingWenMing(String yingWenMing) 
    {
        this.yingWenMing = yingWenMing;
    }

    public String getYingWenMing() 
    {
        return yingWenMing;
    }
    public void setXiangXiNeiRong(String xiangXiNeiRong) 
    {
        this.xiangXiNeiRong = xiangXiNeiRong;
    }

    public String getXiangXiNeiRong() 
    {
        return xiangXiNeiRong;
    }
    public void setZuFen(String zuFen) 
    {
        this.zuFen = zuFen;
    }

    public String getZuFen() 
    {
        return zuFen;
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
    public void setZhuangTai(Long zhuangTai) 
    {
        this.zhuangTai = zhuangTai;
    }

    public Long getZhuangTai() 
    {
        return zhuangTai;
    }
    public void setBeiZhu(String beiZhu) 
    {
        this.beiZhu = beiZhu;
    }

    public String getBeiZhu() 
    {
        return beiZhu;
    }
    public void setShenHe(Long shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe() 
    {
        return shenHe;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("typeId", getTypeId())
            .append("guoMinWuFenLei", getGuoMinWuFenLei())
            .append("mingCheng", getMingCheng())
            .append("yingWenMing", getYingWenMing())
            .append("xiangXiNeiRong", getXiangXiNeiRong())
            .append("zuFen", getZuFen())
            .append("canKaoLianJie", getCanKaoLianJie())
            .append("canKaoFuJian", getCanKaoFuJian())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("zhuangTai", getZhuangTai())
            .append("beiZhu", getBeiZhu())
            .append("shenHe", getShenHe())
            .toString();
    }
}
