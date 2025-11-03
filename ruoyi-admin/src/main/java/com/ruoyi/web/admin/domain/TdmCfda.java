package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CFDA数据库对象 tdm_cfda
 * 
 * @author ly
 * @date 2022-03-10
 */
public class TdmCfda extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 化合物名称 */
    @Excel(name = "化合物名称")
    private String huaHeWuMingChen;

    /** 形状 */
    @Excel(name = "形状")
    private String xingZhuang;

    /** 物理特征 */
    @Excel(name = "物理特征")
    private String wuLiTeZheng;

    /** 鉴别方法 */
    @Excel(name = "鉴别方法")
    private String jianBieFangFa;

    /** 检查 */
    @Excel(name = "检查")
    private String jianCha;

    /** 含量测定 */
    @Excel(name = "含量测定")
    private String hanLiangCeDing;

    /** 类别 */
    @Excel(name = "类别")
    private String leiBie;

    /** 贮藏 */
    @Excel(name = "贮藏")
    private String zhuCang;

    /** 正文链接 */
    @Excel(name = "正文链接")
    private String zhengWenLianJie;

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

    /** 10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物 */
    @Excel(name = "10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物")
    private String typeId;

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
    public void setHuaHeWuMingChen(String huaHeWuMingChen) 
    {
        this.huaHeWuMingChen = huaHeWuMingChen;
    }

    public String getHuaHeWuMingChen() 
    {
        return huaHeWuMingChen;
    }
    public void setXingZhuang(String xingZhuang) 
    {
        this.xingZhuang = xingZhuang;
    }

    public String getXingZhuang() 
    {
        return xingZhuang;
    }
    public void setWuLiTeZheng(String wuLiTeZheng) 
    {
        this.wuLiTeZheng = wuLiTeZheng;
    }

    public String getWuLiTeZheng() 
    {
        return wuLiTeZheng;
    }
    public void setJianBieFangFa(String jianBieFangFa) 
    {
        this.jianBieFangFa = jianBieFangFa;
    }

    public String getJianBieFangFa() 
    {
        return jianBieFangFa;
    }
    public void setJianCha(String jianCha) 
    {
        this.jianCha = jianCha;
    }

    public String getJianCha() 
    {
        return jianCha;
    }
    public void setHanLiangCeDing(String hanLiangCeDing) 
    {
        this.hanLiangCeDing = hanLiangCeDing;
    }

    public String getHanLiangCeDing() 
    {
        return hanLiangCeDing;
    }
    public void setLeiBie(String leiBie) 
    {
        this.leiBie = leiBie;
    }

    public String getLeiBie() 
    {
        return leiBie;
    }
    public void setZhuCang(String zhuCang) 
    {
        this.zhuCang = zhuCang;
    }

    public String getZhuCang() 
    {
        return zhuCang;
    }
    public void setZhengWenLianJie(String zhengWenLianJie) 
    {
        this.zhengWenLianJie = zhengWenLianJie;
    }

    public String getZhengWenLianJie() 
    {
        return zhengWenLianJie;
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
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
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
            .append("huaHeWuMingChen", getHuaHeWuMingChen())
            .append("xingZhuang", getXingZhuang())
            .append("wuLiTeZheng", getWuLiTeZheng())
            .append("jianBieFangFa", getJianBieFangFa())
            .append("jianCha", getJianCha())
            .append("hanLiangCeDing", getHanLiangCeDing())
            .append("leiBie", getLeiBie())
            .append("zhuCang", getZhuCang())
            .append("zhengWenLianJie", getZhengWenLianJie())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
