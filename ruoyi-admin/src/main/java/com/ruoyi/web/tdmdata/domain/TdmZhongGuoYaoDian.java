package com.ruoyi.web.tdmdata.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 中国药典数据库管理对象 tdm_zhong_guo_yao_dian
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmZhongGuoYaoDian extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 化合物名称 */
    @Excel(name = "化合物名称")
    private String huaHeWuMingCheng;

    /** 形状 */
    @Excel(name = "形状")
    private String xingZhuang;

    /** 物理特性 */
    @Excel(name = "物理特性")
    private String wuLiTeXing;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }
    public void setHuaHeWuMingCheng(String huaHeWuMingCheng) 
    {
        this.huaHeWuMingCheng = huaHeWuMingCheng;
    }

    public String getHuaHeWuMingCheng() 
    {
        return huaHeWuMingCheng;
    }
    public void setXingZhuang(String xingZhuang) 
    {
        this.xingZhuang = xingZhuang;
    }

    public String getXingZhuang() 
    {
        return xingZhuang;
    }
    public void setWuLiTeXing(String wuLiTeXing) 
    {
        this.wuLiTeXing = wuLiTeXing;
    }

    public String getWuLiTeXing() 
    {
        return wuLiTeXing;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("typeId", getTypeId())
            .append("huaHeWuMingCheng", getHuaHeWuMingCheng())
            .append("xingZhuang", getXingZhuang())
            .append("wuLiTeXing", getWuLiTeXing())
            .append("jianBieFangFa", getJianBieFangFa())
            .append("jianCha", getJianCha())
            .append("hanLiangCeDing", getHanLiangCeDing())
            .append("leiBie", getLeiBie())
            .append("zhuCang", getZhuCang())
            .append("canKaoLianJie", getCanKaoLianJie())
            .append("canKaoFuJian", getCanKaoFuJian())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .toString();
    }
}
