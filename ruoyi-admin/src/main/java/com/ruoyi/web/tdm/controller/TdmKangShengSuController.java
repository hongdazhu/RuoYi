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
import com.ruoyi.web.tdm.domain.TdmKangShengSu;
import com.ruoyi.web.tdm.service.ITdmKangShengSuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -37 抗生素Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmKangShengSu")
public class TdmKangShengSuController extends BaseController
{
    @Autowired
    private ITdmKangShengSuService tdmKangShengSuService;

    /**
     * 查询ID-05 -21 -37 抗生素列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangShengSu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmKangShengSu tdmKangShengSu)
    {
        startPage();
        List<TdmKangShengSu> list = tdmKangShengSuService.selectTdmKangShengSuList(tdmKangShengSu);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -37 抗生素列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangShengSu:export')")
    @Log(title = "ID-05 -21 -37 抗生素", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmKangShengSu tdmKangShengSu)
    {
        List<TdmKangShengSu> list = tdmKangShengSuService.selectTdmKangShengSuList(tdmKangShengSu);
        ExcelUtil<TdmKangShengSu> util = new ExcelUtil<TdmKangShengSu>(TdmKangShengSu.class);
        util.exportExcel(response, list, "ID-05 -21 -37 抗生素数据");
    }

    /**
     * 获取ID-05 -21 -37 抗生素详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangShengSu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmKangShengSuService.selectTdmKangShengSuById(id));
    }

    /**
     * 新增ID-05 -21 -37 抗生素
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangShengSu:add')")
    @Log(title = "ID-05 -21 -37 抗生素", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmKangShengSu tdmKangShengSu)
    {
        return toAjax(tdmKangShengSuService.insertTdmKangShengSu(tdmKangShengSu));
    }

    /**
     * 修改ID-05 -21 -37 抗生素
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangShengSu:edit')")
    @Log(title = "ID-05 -21 -37 抗生素", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmKangShengSu tdmKangShengSu)
    {
        return toAjax(tdmKangShengSuService.updateTdmKangShengSu(tdmKangShengSu));
    }

    /**
     * 删除ID-05 -21 -37 抗生素
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangShengSu:remove')")
    @Log(title = "ID-05 -21 -37 抗生素", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmKangShengSuService.deleteTdmKangShengSuByIds(ids));
    }
}
