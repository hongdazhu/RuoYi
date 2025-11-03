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
import com.ruoyi.web.tdm.domain.TdmJiZhunShouTi;
import com.ruoyi.web.tdm.service.ITdmJiZhunShouTiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-09 -23 基准受体Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmJiZhunShouTi")
public class TdmJiZhunShouTiController extends BaseController
{
    @Autowired
    private ITdmJiZhunShouTiService tdmJiZhunShouTiService;

    /**
     * 查询ID-09 -23 基准受体列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiZhunShouTi:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmJiZhunShouTi tdmJiZhunShouTi)
    {
        startPage();
        List<TdmJiZhunShouTi> list = tdmJiZhunShouTiService.selectTdmJiZhunShouTiList(tdmJiZhunShouTi);
        return getDataTable(list);
    }

    /**
     * 导出ID-09 -23 基准受体列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiZhunShouTi:export')")
    @Log(title = "ID-09 -23 基准受体", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmJiZhunShouTi tdmJiZhunShouTi)
    {
        List<TdmJiZhunShouTi> list = tdmJiZhunShouTiService.selectTdmJiZhunShouTiList(tdmJiZhunShouTi);
        ExcelUtil<TdmJiZhunShouTi> util = new ExcelUtil<TdmJiZhunShouTi>(TdmJiZhunShouTi.class);
        util.exportExcel(response, list, "ID-09 -23 基准受体数据");
    }

    /**
     * 获取ID-09 -23 基准受体详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiZhunShouTi:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmJiZhunShouTiService.selectTdmJiZhunShouTiById(id));
    }

    /**
     * 新增ID-09 -23 基准受体
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiZhunShouTi:add')")
    @Log(title = "ID-09 -23 基准受体", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmJiZhunShouTi tdmJiZhunShouTi)
    {
        return toAjax(tdmJiZhunShouTiService.insertTdmJiZhunShouTi(tdmJiZhunShouTi));
    }

    /**
     * 修改ID-09 -23 基准受体
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiZhunShouTi:edit')")
    @Log(title = "ID-09 -23 基准受体", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmJiZhunShouTi tdmJiZhunShouTi)
    {
        return toAjax(tdmJiZhunShouTiService.updateTdmJiZhunShouTi(tdmJiZhunShouTi));
    }

    /**
     * 删除ID-09 -23 基准受体
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiZhunShouTi:remove')")
    @Log(title = "ID-09 -23 基准受体", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmJiZhunShouTiService.deleteTdmJiZhunShouTiByIds(ids));
    }
}
