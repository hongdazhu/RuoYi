<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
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
          v-hasPermi="['admin:cfda:add']"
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
          v-hasPermi="['admin:cfda:edit']"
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
          v-hasPermi="['admin:cfda:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['admin:cfda:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="cfdaList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="化合物名称" align="center" prop="huaHeWuMingChen" />
      <el-table-column label="检查" align="center" prop="jianCha" />
      <el-table-column label="类别" align="center" prop="leiBie" />
      <el-table-column label="创建人" align="center" prop="createByName" />
      <el-table-column label="修改人" align="center" prop="updateByName" />
<!--      <el-table-column label="审核状态" align="center" prop="shenHe" />-->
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
            v-hasPermi="['admin:cfda:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['admin:cfda:remove']"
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

    <!-- 添加或修改CFDA数据库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="化合物名称" prop="huaHeWuMingChen">
          <el-input v-model="form.huaHeWuMingChen" placeholder="请输入化合物名称" />
        </el-form-item>
        <el-form-item label="形状" prop="xingZhuang">
          <el-input v-model="form.xingZhuang" placeholder="请输入形状" />
        </el-form-item>
        <el-form-item label="物理特征" prop="wuLiTeZheng">
          <el-input v-model="form.wuLiTeZheng" placeholder="请输入物理特征" />
        </el-form-item>
        <el-form-item label="鉴别方法" prop="jianBieFangFa">
          <el-input v-model="form.jianBieFangFa" placeholder="请输入鉴别方法" />
        </el-form-item>
        <el-form-item label="检查" prop="jianCha">
          <el-input v-model="form.jianCha" placeholder="请输入检查" />
        </el-form-item>
        <el-form-item label="含量测定" prop="hanLiangCeDing">
          <el-input v-model="form.hanLiangCeDing" placeholder="请输入含量测定" />
        </el-form-item>
        <el-form-item label="类别" prop="leiBie">
          <el-input v-model="form.leiBie" placeholder="请输入类别" />
        </el-form-item>
        <el-form-item label="贮藏" prop="zhuCang">
          <el-input v-model="form.zhuCang" placeholder="请输入贮藏" />
        </el-form-item>
        <el-form-item label="正文链接" prop="zhengWenLianJie">
          <el-input v-model="form.zhengWenLianJie" placeholder="请输入正文链接" />
        </el-form-item>
        <el-form-item label="药物类型" >
          <el-select v-model="form.typeId" placeholder="请选择" style="width: 100%;">
            <el-option v-for="item in typeIdArr" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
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
import { listCfda, getCfda, delCfda, addCfda, updateCfda,to_examine } from "@/api/admin/cfda";

export default {
  name: "Cfda",
  data() {
    return {
      typeIdArr: [
        {value: '10',label: '通用'},
        {value: '1001',label: '复杂体系'},
        {value: '1002',label: '肿瘤药物'},
        {value: '100101',label: '过敏物'}
      ],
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
      // CFDA数据库表格数据
      cfdaList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        huaHeWuMingChen: null,
        xingZhuang: null,
        wuLiTeZheng: null,
        jianBieFangFa: null,
        jianCha: null,
        hanLiangCeDing: null,
        leiBie: null,
        zhuCang: null,
        zhengWenLianJie: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        typeId: null,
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
    /** 查询CFDA数据库列表 */
    getList() {
      this.loading = true;
      listCfda(this.queryParams).then(response => {
        this.cfdaList = response.rows;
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
        huaHeWuMingChen: null,
        xingZhuang: null,
        wuLiTeZheng: null,
        jianBieFangFa: null,
        jianCha: null,
        hanLiangCeDing: null,
        leiBie: null,
        zhuCang: null,
        zhengWenLianJie: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        typeId: null,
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加CFDA数据库";
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_cfda');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_cfda');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCfda(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改CFDA数据库";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCfda(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCfda(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除CFDA数据库编号为"' + ids + '"的数据项？').then(function() {
        return delCfda(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('admin/cfda/export', {
        ...this.queryParams
      }, `cfda_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
