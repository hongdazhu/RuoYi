package com.ruoyi.web.tdm.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.web.tdm.domain.TdmLinChuangYouXiao;
import com.ruoyi.web.tdm.service.ITdmLinChuangYouXiaoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-11 -23 临床有效浓度Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmLinChuangYouXiao")
public class TdmLinChuangYouXiaoController extends BaseController
{
    @Autowired
    private ITdmLinChuangYouXiaoService tdmLinChuangYouXiaoService;

    /**
     * 查询ID-11 -23 临床有效浓度列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLinChuangYouXiao:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmLinChuangYouXiao tdmLinChuangYouXiao)
    {
        startPage();
        List<TdmLinChuangYouXiao> list = tdmLinChuangYouXiaoService.selectTdmLinChuangYouXiaoList(tdmLinChuangYouXiao);
        return getDataTable(list);
    }

    /**
     * 导出ID-11 -23 临床有效浓度列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLinChuangYouXiao:export')")
    @Log(title = "ID-11 -23 临床有效浓度", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmLinChuangYouXiao tdmLinChuangYouXiao)
    {
        List<TdmLinChuangYouXiao> list = tdmLinChuangYouXiaoService.selectTdmLinChuangYouXiaoList(tdmLinChuangYouXiao);
        ExcelUtil<TdmLinChuangYouXiao> util = new ExcelUtil<TdmLinChuangYouXiao>(TdmLinChuangYouXiao.class);
        util.exportExcel(response, list, "ID-11 -23 临床有效浓度数据");
    }

    /**
     * 获取ID-11 -23 临床有效浓度详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLinChuangYouXiao:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmLinChuangYouXiaoService.selectTdmLinChuangYouXiaoById(id));
    }

    /**
     * 新增ID-11 -23 临床有效浓度
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLinChuangYouXiao:add')")
    @Log(title = "ID-11 -23 临床有效浓度", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmLinChuangYouXiao tdmLinChuangYouXiao)
    {
        return toAjax(tdmLinChuangYouXiaoService.insertTdmLinChuangYouXiao(tdmLinChuangYouXiao));
    }

    /**
     * 修改ID-11 -23 临床有效浓度
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLinChuangYouXiao:edit')")
    @Log(title = "ID-11 -23 临床有效浓度", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmLinChuangYouXiao tdmLinChuangYouXiao)
    {
        return toAjax(tdmLinChuangYouXiaoService.updateTdmLinChuangYouXiao(tdmLinChuangYouXiao));
    }

    /**
     * 删除ID-11 -23 临床有效浓度
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLinChuangYouXiao:remove')")
    @Log(title = "ID-11 -23 临床有效浓度", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmLinChuangYouXiaoService.deleteTdmLinChuangYouXiaoByIds(ids));
    }
}
