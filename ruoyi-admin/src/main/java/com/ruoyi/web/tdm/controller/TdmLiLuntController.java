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
import com.ruoyi.web.tdm.domain.TdmLiLunt;
import com.ruoyi.web.tdm.service.ITdmLiLuntService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 色谱速率理论Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmLiLunt")
public class TdmLiLuntController extends BaseController
{
    @Autowired
    private ITdmLiLuntService tdmLiLuntService;

    /**
     * 查询色谱速率理论列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLunt:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmLiLunt tdmLiLunt)
    {
        startPage();
        List<TdmLiLunt> list = tdmLiLuntService.selectTdmLiLuntList(tdmLiLunt);
        return getDataTable(list);
    }

    /**
     * 导出色谱速率理论列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLunt:export')")
    @Log(title = "色谱速率理论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmLiLunt tdmLiLunt)
    {
        List<TdmLiLunt> list = tdmLiLuntService.selectTdmLiLuntList(tdmLiLunt);
        ExcelUtil<TdmLiLunt> util = new ExcelUtil<TdmLiLunt>(TdmLiLunt.class);
        util.exportExcel(response, list, "色谱速率理论数据");
    }

    /**
     * 获取色谱速率理论详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLunt:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmLiLuntService.selectTdmLiLuntById(id));
    }

    /**
     * 新增色谱速率理论
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLunt:add')")
    @Log(title = "色谱速率理论", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmLiLunt tdmLiLunt)
    {
        return toAjax(tdmLiLuntService.insertTdmLiLunt(tdmLiLunt));
    }

    /**
     * 修改色谱速率理论
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLunt:edit')")
    @Log(title = "色谱速率理论", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmLiLunt tdmLiLunt)
    {
        return toAjax(tdmLiLuntService.updateTdmLiLunt(tdmLiLunt));
    }

    /**
     * 删除色谱速率理论
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLunt:remove')")
    @Log(title = "色谱速率理论", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmLiLuntService.deleteTdmLiLuntByIds(ids));
    }
}
