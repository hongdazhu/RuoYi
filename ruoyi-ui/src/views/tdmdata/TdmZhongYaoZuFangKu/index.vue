<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="中文名称" prop="zhongWenMingCheng">
        <el-input
          v-model="queryParams.zhongWenMingCheng"
          placeholder="请输入中文名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="英文名称" prop="yingWenMingCheng">
        <el-input
          v-model="queryParams.yingWenMingCheng"
          placeholder="请输入英文名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['tdmdata:TdmZhongYaoZuFangKu:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['tdmdata:TdmZhongYaoZuFangKu:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['tdmdata:TdmZhongYaoZuFangKu:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdmdata:TdmZhongYaoZuFangKu:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmZhongYaoZuFangKuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="中文名称" align="center" prop="zhongWenMingCheng" />
      <el-table-column label="英文名称" align="center" prop="yingWenMingCheng" />
      <el-table-column label="CAS登录号" align="center" prop="dengLuHao" />
<!--      <el-table-column label="审核" align="center" prop="shenHe" />-->
      <el-table-column label="处理状态" align="center" key="shenHe" id="colourType">
        <template slot-scope="scope">
          <el-button type="success">
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 0 ">未审核</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 1 ">已初审</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 2 ">已终审</span>
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['tdmdata:TdmZhongYaoZuFangKu:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdmdata:TdmZhongYaoZuFangKu:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改中药组方剂对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="中文名称" prop="zhongWenMingCheng">
          <el-input v-model="form.zhongWenMingCheng" placeholder="请输入中文名称" />
        </el-form-item>
        <el-form-item label="英文名称" prop="yingWenMingCheng">
          <el-input v-model="form.yingWenMingCheng" placeholder="请输入英文名称" />
        </el-form-item>
        <el-form-item label="CAS登录号" prop="dengLuHao">
          <el-input v-model="form.dengLuHao" placeholder="请输入CAS登录号" />
        </el-form-item>
        <el-form-item label="分子式" prop="fenZiShi">
          <el-input v-model="form.fenZiShi" placeholder="请输入分子式" />
        </el-form-item>
        <el-form-item label="分子量" prop="fenZiLiang">
          <el-input v-model="form.fenZiLiang" placeholder="请输入分子量" />
        </el-form-item>
        <el-form-item label="物理化学性质" prop="wuLiHuaXueXingZhi">
          <el-input v-model="form.wuLiHuaXueXingZhi" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="生物活性数据" prop="shengWuHuoXingShuJu">
          <el-input v-model="form.shengWuHuoXingShuJu" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTdmZhongYaoZuFangKu, getTdmZhongYaoZuFangKu, delTdmZhongYaoZuFangKu, addTdmZhongYaoZuFangKu, updateTdmZhongYaoZuFangKu,to_examine } from "@/api/tdmdata/TdmZhongYaoZuFangKu";

export default {
  name: "TdmZhongYaoZuFangKu",
  data() {
    return {
      typeIdArr: [
        {key: "10", label: "通用",},
        {key: "1001", label: "复杂体系",},
        {key: "1002", label: "肿瘤药物",},
        {key: "100101", label: "过敏物",}],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 中药组方剂表格数据
      TdmZhongYaoZuFangKuList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeId: [],
        zhongWenMingCheng: null,
        yingWenMingCheng: null,
        dengLuHao: null,
        fenZiShi: null,
        fenZiLiang: null,
        wuLiHuaXueXingZhi: null,
        shengWuHuoXingShuJu: null,
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询中药组方剂列表 */
    getList() {
      this.loading = true;
      listTdmZhongYaoZuFangKu(this.queryParams).then(response => {
        this.TdmZhongYaoZuFangKuList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        typeId: ['10'],
        createTime: null,
        updateTime: null,
        zhongWenMingCheng: null,
        yingWenMingCheng: null,
        dengLuHao: null,
        fenZiShi: null,
        fenZiLiang: null,
        wuLiHuaXueXingZhi: null,
        shengWuHuoXingShuJu: null,
        shenHe: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_zhong_yao_zu_fang_ku');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_zhong_yao_zu_fang_ku');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加中药组方剂";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmZhongYaoZuFangKu(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改中药组方剂";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmZhongYaoZuFangKu(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmZhongYaoZuFangKu(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除中药组方剂编号为"' + ids + '"的数据项？').then(function() {
        return delTdmZhongYaoZuFangKu(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdmdata/TdmZhongYaoZuFangKu/export', {
        ...this.queryParams
      }, `TdmZhongYaoZuFangKu_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
