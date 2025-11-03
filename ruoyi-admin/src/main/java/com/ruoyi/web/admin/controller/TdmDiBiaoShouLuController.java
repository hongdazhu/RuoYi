package com.ruoyi.web.admin.controller;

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
import com.ruoyi.web.admin.domain.TdmDiBiaoShouLu;
import com.ruoyi.web.admin.service.ITdmDiBiaoShouLuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 地标收录Controller
 * 
 * @author ly
 * @date 2022-03-10
 */
@RestController
@RequestMapping("/admin/TdmDiBiaoShouLu")
public class TdmDiBiaoShouLuController extends BaseController
{
    @Autowired
    private ITdmDiBiaoShouLuService tdmDiBiaoShouLuService;

    /**
     * 查询地标收录列表
     */
//    @PreAuthorize("@ss.hasPermi('admin:TdmDiBiaoShouLu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmDiBiaoShouLu tdmDiBiaoShouLu)
    {
        startPage();
        List<TdmDiBiaoShouLu> list = tdmDiBiaoShouLuService.selectTdmDiBiaoShouLuList(tdmDiBiaoShouLu);
        return getDataTable(list);
    }

    /**
     * 导出地标收录列表
     */
//    @PreAuthorize("@ss.hasPermi('admin:TdmDiBiaoShouLu:export')")
    @Log(title = "地标收录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmDiBiaoShouLu tdmDiBiaoShouLu)
    {
        List<TdmDiBiaoShouLu> list = tdmDiBiaoShouLuService.selectTdmDiBiaoShouLuList(tdmDiBiaoShouLu);
        ExcelUtil<TdmDiBiaoShouLu> util = new ExcelUtil<TdmDiBiaoShouLu>(TdmDiBiaoShouLu.class);
        util.exportExcel(response, list, "地标收录数据");
    }

    /**
     * 获取地标收录详细信息
     */
//    @PreAuthorize("@ss.hasPermi('admin:TdmDiBiaoShouLu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmDiBiaoShouLuService.selectTdmDiBiaoShouLuById(id));
    }

    /**
     * 新增地标收录
     */
//    @PreAuthorize("@ss.hasPermi('admin:TdmDiBiaoShouLu:add')")
    @Log(title = "地标收录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmDiBiaoShouLu tdmDiBiaoShouLu)
    {
        return toAjax(tdmDiBiaoShouLuService.insertTdmDiBiaoShouLu(tdmDiBiaoShouLu));
    }

    /**
     * 修改地标收录
     */
//    @PreAuthorize("@ss.hasPermi('admin:TdmDiBiaoShouLu:edit')")
    @Log(title = "地标收录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmDiBiaoShouLu tdmDiBiaoShouLu)
    {
        return toAjax(tdmDiBiaoShouLuService.updateTdmDiBiaoShouLu(tdmDiBiaoShouLu));
    }

    /**
     * 删除地标收录
     */
//    @PreAuthorize("@ss.hasPermi('admin:TdmDiBiaoShouLu:remove')")
    @Log(title = "地标收录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmDiBiaoShouLuService.deleteTdmDiBiaoShouLuByIds(ids));
    }
}
