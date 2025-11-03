<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="色谱仪名称" prop="sePuYiMingChen">
        <el-input
          v-model="queryParams.sePuYiMingChen"
          placeholder="请输入色谱仪名称"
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
          v-hasPermi="['tdm:TdmSePuYi:add']"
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
          v-hasPermi="['tdm:TdmSePuYi:edit']"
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
          v-hasPermi="['tdm:TdmSePuYi:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdm:TdmSePuYi:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmSePuYiList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="色谱仪类型 1:Shimadzu 2:Agilent 3: Waters 4:依利特" align="center" prop="mingCheng" />
      <el-table-column label="色谱仪名称" align="center" prop="sePuYiMingChen" />
      <el-table-column label="进样系统" align="center" prop="jinYangXiTong" />
      <el-table-column label="输液系统" align="center" prop="shuYeXiTong" />
      <el-table-column label="检查系统" align="center" prop="jianCeXiTong" />
      <el-table-column label="特色功能" align="center" prop="teSeGongNeng" />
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
            v-hasPermi="['tdm:TdmSePuYi:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdm:TdmSePuYi:remove']"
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

    <!-- 添加或修改色谱仪对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="色谱仪类型 1:Shimadzu 2:Agilent 3: Waters 4:依利特" prop="mingCheng">
          <el-input v-model="form.mingCheng" placeholder="请输入色谱仪类型 1:Shimadzu 2:Agilent 3: Waters 4:依利特" />
        </el-form-item>
        <el-form-item label="色谱仪名称" prop="sePuYiMingChen">
          <el-input v-model="form.sePuYiMingChen" placeholder="请输入色谱仪名称" />
        </el-form-item>
        <el-form-item label="进样系统" prop="jinYangXiTong">
          <el-input v-model="form.jinYangXiTong" placeholder="请输入进样系统" />
        </el-form-item>
        <el-form-item label="输液系统" prop="shuYeXiTong">
          <el-input v-model="form.shuYeXiTong" placeholder="请输入输液系统" />
        </el-form-item>
        <el-form-item label="检查系统" prop="jianCeXiTong">
          <el-input v-model="form.jianCeXiTong" placeholder="请输入检查系统" />
        </el-form-item>
        <el-form-item label="特色功能" prop="teSeGongNeng">
          <el-input v-model="form.teSeGongNeng" placeholder="请输入特色功能" />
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
import { listTdmSePuYi, getTdmSePuYi, delTdmSePuYi, addTdmSePuYi, updateTdmSePuYi,to_examine } from "@/api/tdm/TdmSePuYi";

export default {
  name: "TdmSePuYi",
  data() {
    return {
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
      // 色谱仪表格数据
      TdmSePuYiList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        mingCheng: null,
        sePuYiMingChen: null,
        jinYangXiTong: null,
        shuYeXiTong: null,
        jianCeXiTong: null,
        teSeGongNeng: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        shenHe: null,
        typeId: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        mingCheng: [
          { required: true, message: "色谱仪类型 1:Shimadzu 2:Agilent 3: Waters 4:依利特不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询色谱仪列表 */
    getList() {
      this.loading = true;
      listTdmSePuYi(this.queryParams).then(response => {
        this.TdmSePuYiList = response.rows;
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
        mingCheng: null,
        sePuYiMingChen: null,
        jinYangXiTong: null,
        shuYeXiTong: null,
        jianCeXiTong: null,
        teSeGongNeng: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        shenHe: null,
        typeId: "0"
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
        to_examine(row.id,1,'tdm_se_pu_yi');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_se_pu_yi');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加色谱仪";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmSePuYi(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改色谱仪";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateTdmSePuYi(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmSePuYi(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除色谱仪编号为"' + ids + '"的数据项？').then(function() {
        return delTdmSePuYi(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdm/TdmSePuYi/export', {
        ...this.queryParams
      }, `TdmSePuYi_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
