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
import com.ruoyi.web.tdm.domain.TdmJiSuLei;
import com.ruoyi.web.tdm.service.ITdmJiSuLeiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -310 激素类药物Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmJiSuLei")
public class TdmJiSuLeiController extends BaseController
{
    @Autowired
    private ITdmJiSuLeiService tdmJiSuLeiService;

    /**
     * 查询ID-05 -21 -310 激素类药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiSuLei:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmJiSuLei tdmJiSuLei)
    {
        startPage();
        List<TdmJiSuLei> list = tdmJiSuLeiService.selectTdmJiSuLeiList(tdmJiSuLei);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -310 激素类药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiSuLei:export')")
    @Log(title = "ID-05 -21 -310 激素类药物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmJiSuLei tdmJiSuLei)
    {
        List<TdmJiSuLei> list = tdmJiSuLeiService.selectTdmJiSuLeiList(tdmJiSuLei);
        ExcelUtil<TdmJiSuLei> util = new ExcelUtil<TdmJiSuLei>(TdmJiSuLei.class);
        util.exportExcel(response, list, "ID-05 -21 -310 激素类药物数据");
    }

    /**
     * 获取ID-05 -21 -310 激素类药物详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiSuLei:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmJiSuLeiService.selectTdmJiSuLeiById(id));
    }

    /**
     * 新增ID-05 -21 -310 激素类药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiSuLei:add')")
    @Log(title = "ID-05 -21 -310 激素类药物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmJiSuLei tdmJiSuLei)
    {
        return toAjax(tdmJiSuLeiService.insertTdmJiSuLei(tdmJiSuLei));
    }

    /**
     * 修改ID-05 -21 -310 激素类药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiSuLei:edit')")
    @Log(title = "ID-05 -21 -310 激素类药物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmJiSuLei tdmJiSuLei)
    {
        return toAjax(tdmJiSuLeiService.updateTdmJiSuLei(tdmJiSuLei));
    }

    /**
     * 删除ID-05 -21 -310 激素类药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiSuLei:remove')")
    @Log(title = "ID-05 -21 -310 激素类药物", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmJiSuLeiService.deleteTdmJiSuLeiByIds(ids));
    }
}
