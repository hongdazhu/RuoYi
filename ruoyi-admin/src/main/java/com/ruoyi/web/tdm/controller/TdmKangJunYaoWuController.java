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
import com.ruoyi.web.tdm.domain.TdmKangJunYaoWu;
import com.ruoyi.web.tdm.service.ITdmKangJunYaoWuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -38 合成抗菌药物及其他抗感染药物Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmKangJunYaoWu")
public class TdmKangJunYaoWuController extends BaseController
{
    @Autowired
    private ITdmKangJunYaoWuService tdmKangJunYaoWuService;

    /**
     * 查询ID-05 -21 -38 合成抗菌药物及其他抗感染药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangJunYaoWu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmKangJunYaoWu tdmKangJunYaoWu)
    {
        startPage();
        List<TdmKangJunYaoWu> list = tdmKangJunYaoWuService.selectTdmKangJunYaoWuList(tdmKangJunYaoWu);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -38 合成抗菌药物及其他抗感染药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangJunYaoWu:export')")
    @Log(title = "ID-05 -21 -38 合成抗菌药物及其他抗感染药物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmKangJunYaoWu tdmKangJunYaoWu)
    {
        List<TdmKangJunYaoWu> list = tdmKangJunYaoWuService.selectTdmKangJunYaoWuList(tdmKangJunYaoWu);
        ExcelUtil<TdmKangJunYaoWu> util = new ExcelUtil<TdmKangJunYaoWu>(TdmKangJunYaoWu.class);
        util.exportExcel(response, list, "ID-05 -21 -38 合成抗菌药物及其他抗感染药物数据");
    }

    /**
     * 获取ID-05 -21 -38 合成抗菌药物及其他抗感染药物详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangJunYaoWu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmKangJunYaoWuService.selectTdmKangJunYaoWuById(id));
    }

    /**
     * 新增ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangJunYaoWu:add')")
    @Log(title = "ID-05 -21 -38 合成抗菌药物及其他抗感染药物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmKangJunYaoWu tdmKangJunYaoWu)
    {
        return toAjax(tdmKangJunYaoWuService.insertTdmKangJunYaoWu(tdmKangJunYaoWu));
    }

    /**
     * 修改ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangJunYaoWu:edit')")
    @Log(title = "ID-05 -21 -38 合成抗菌药物及其他抗感染药物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmKangJunYaoWu tdmKangJunYaoWu)
    {
        return toAjax(tdmKangJunYaoWuService.updateTdmKangJunYaoWu(tdmKangJunYaoWu));
    }

    /**
     * 删除ID-05 -21 -38 合成抗菌药物及其他抗感染药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangJunYaoWu:remove')")
    @Log(title = "ID-05 -21 -38 合成抗菌药物及其他抗感染药物", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmKangJunYaoWuService.deleteTdmKangJunYaoWuByIds(ids));
    }
}
