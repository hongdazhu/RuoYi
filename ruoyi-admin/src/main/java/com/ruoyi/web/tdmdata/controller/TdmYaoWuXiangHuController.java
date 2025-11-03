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
import com.ruoyi.web.tdmdata.domain.TdmYaoWuXiangHu;
import com.ruoyi.web.tdmdata.service.ITdmYaoWuXiangHuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * id_11   -24  药物相互作用Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmYaoWuXiangHu")
public class TdmYaoWuXiangHuController extends BaseController
{
    @Autowired
    private ITdmYaoWuXiangHuService tdmYaoWuXiangHuService;

    /**
     * 查询id_11   -24  药物相互作用列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoWuXiangHu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmYaoWuXiangHu tdmYaoWuXiangHu)
    {
        startPage();
        List<TdmYaoWuXiangHu> list = tdmYaoWuXiangHuService.selectTdmYaoWuXiangHuList(tdmYaoWuXiangHu);
        return getDataTable(list);
    }

    /**
     * 导出id_11   -24  药物相互作用列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoWuXiangHu:export')")
    @Log(title = "id_11   -24  药物相互作用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmYaoWuXiangHu tdmYaoWuXiangHu)
    {
        List<TdmYaoWuXiangHu> list = tdmYaoWuXiangHuService.selectTdmYaoWuXiangHuList(tdmYaoWuXiangHu);
        ExcelUtil<TdmYaoWuXiangHu> util = new ExcelUtil<TdmYaoWuXiangHu>(TdmYaoWuXiangHu.class);
        util.exportExcel(response, list, "id_11   -24  药物相互作用数据");
    }

    /**
     * 获取id_11   -24  药物相互作用详细信息
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoWuXiangHu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmYaoWuXiangHuService.selectTdmYaoWuXiangHuById(id));
    }

    /**
     * 新增id_11   -24  药物相互作用
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoWuXiangHu:add')")
    @Log(title = "id_11   -24  药物相互作用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmYaoWuXiangHu tdmYaoWuXiangHu)
    {
        return toAjax(tdmYaoWuXiangHuService.insertTdmYaoWuXiangHu(tdmYaoWuXiangHu));
    }

    /**
     * 修改id_11   -24  药物相互作用
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoWuXiangHu:edit')")
    @Log(title = "id_11   -24  药物相互作用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmYaoWuXiangHu tdmYaoWuXiangHu)
    {
        return toAjax(tdmYaoWuXiangHuService.updateTdmYaoWuXiangHu(tdmYaoWuXiangHu));
    }

    /**
     * 删除id_11   -24  药物相互作用
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoWuXiangHu:remove')")
    @Log(title = "id_11   -24  药物相互作用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmYaoWuXiangHuService.deleteTdmYaoWuXiangHuByIds(ids));
    }
}
