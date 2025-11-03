package com.ruoyi.web.tdmdata.controller;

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
import com.ruoyi.web.tdmdata.domain.TdmWeiShengSu;
import com.ruoyi.web.tdmdata.service.ITdmWeiShengSuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -311 维生素Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmWeiShengSu")
public class TdmWeiShengSuController extends BaseController
{
    @Autowired
    private ITdmWeiShengSuService tdmWeiShengSuService;

    /**
     * 查询ID-05 -21 -311 维生素列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmWeiShengSu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmWeiShengSu tdmWeiShengSu)
    {
        startPage();
        List<TdmWeiShengSu> list = tdmWeiShengSuService.selectTdmWeiShengSuList(tdmWeiShengSu);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -311 维生素列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmWeiShengSu:export')")
    @Log(title = "ID-05 -21 -311 维生素", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmWeiShengSu tdmWeiShengSu)
    {
        List<TdmWeiShengSu> list = tdmWeiShengSuService.selectTdmWeiShengSuList(tdmWeiShengSu);
        ExcelUtil<TdmWeiShengSu> util = new ExcelUtil<TdmWeiShengSu>(TdmWeiShengSu.class);
        util.exportExcel(response, list, "ID-05 -21 -311 维生素数据");
    }

    /**
     * 获取ID-05 -21 -311 维生素详细信息
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmWeiShengSu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmWeiShengSuService.selectTdmWeiShengSuById(id));
    }

    /**
     * 新增ID-05 -21 -311 维生素
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmWeiShengSu:add')")
    @Log(title = "ID-05 -21 -311 维生素", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmWeiShengSu tdmWeiShengSu)
    {
        return toAjax(tdmWeiShengSuService.insertTdmWeiShengSu(tdmWeiShengSu));
    }

    /**
     * 修改ID-05 -21 -311 维生素
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmWeiShengSu:edit')")
    @Log(title = "ID-05 -21 -311 维生素", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmWeiShengSu tdmWeiShengSu)
    {
        return toAjax(tdmWeiShengSuService.updateTdmWeiShengSu(tdmWeiShengSu));
    }

    /**
     * 删除ID-05 -21 -311 维生素
     */
//    @PreAuthorize("@ss.hasPermi('tdmdata:TdmWeiShengSu:remove')")
    @Log(title = "ID-05 -21 -311 维生素", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmWeiShengSuService.deleteTdmWeiShengSuByIds(ids));
    }
}
