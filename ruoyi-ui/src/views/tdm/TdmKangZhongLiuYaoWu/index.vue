<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="通用名" prop="tongYongMing">
        <el-input
          v-model="queryParams.tongYongMing"
          placeholder="请输入通用名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品名" prop="shangPinMing">
        <el-input
          v-model="queryParams.shangPinMing"
          placeholder="请输入商品名"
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
          v-hasPermi="['tdm:TdmKangZhongLiuYaoWu:add']"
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
          v-hasPermi="['tdm:TdmKangZhongLiuYaoWu:edit']"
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
          v-hasPermi="['tdm:TdmKangZhongLiuYaoWu:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdm:TdmKangZhongLiuYaoWu:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmKangZhongLiuYaoWuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="通用名" align="center" prop="tongYongMing" />
      <el-table-column label="CAS登记号" align="center" prop="dengJiHao" />
      <el-table-column label="适应症" align="center" prop="shiYingZheng" />
      <el-table-column label="商品名" align="center" prop="shangPinMing" />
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
            v-hasPermi="['tdm:TdmKangZhongLiuYaoWu:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdm:TdmKangZhongLiuYaoWu:remove']"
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

    <!-- 添加或修改ID-05 -21 -36 抗肿瘤药物对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="通用名" prop="tongYongMing">
          <el-input v-model="form.tongYongMing" placeholder="请输入通用名" />
        </el-form-item>
        <el-form-item label="CAS登记号" prop="dengJiHao">
          <el-input v-model="form.dengJiHao" placeholder="请输入CAS登记号" />
        </el-form-item>
        <el-form-item label="分子式" prop="fenZiShi">
          <el-input v-model="form.fenZiShi" placeholder="请输入分子式" />
        </el-form-item>
        <el-form-item label="分子量" prop="fenZiLiang">
          <el-input v-model="form.fenZiLiang" placeholder="请输入分子量" />
        </el-form-item>
        <el-form-item label="主要功效" prop="zhuYaoGongXiao">
          <el-input v-model="form.zhuYaoGongXiao" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="适应症" prop="shiYingZheng">
          <el-input v-model="form.shiYingZheng" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="商品名" prop="shangPinMing">
          <el-input v-model="form.shangPinMing" placeholder="请输入商品名" />
        </el-form-item>
        <el-form-item label="生产企业" prop="shengChanQiYe">
          <el-input v-model="form.shengChanQiYe" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="剂型" prop="jiXing">
          <el-input v-model="form.jiXing" placeholder="请输入剂型" />
        </el-form-item>
        <el-form-item label="给药途径" prop="geiYaoTuJing">
          <el-input v-model="form.geiYaoTuJing" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="有效期" prop="youXianQi">
          <el-input v-model="form.youXianQi" placeholder="请输入有效期" />
        </el-form-item>
        <el-form-item label="用法用量" prop="yongFaYongLiang">
          <el-input v-model="form.yongFaYongLiang" type="textarea" placeholder="请输入内容" />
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
import { listTdmKangZhongLiuYaoWu, getTdmKangZhongLiuYaoWu, delTdmKangZhongLiuYaoWu, addTdmKangZhongLiuYaoWu, updateTdmKangZhongLiuYaoWu ,to_examine} from "@/api/tdm/TdmKangZhongLiuYaoWu";

export default {
  name: "TdmKangZhongLiuYaoWu",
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
      // ID-05 -21 -36 抗肿瘤药物表格数据
      TdmKangZhongLiuYaoWuList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeId: [],
        tongYongMing: null,
        dengJiHao: null,
        fenZiShi: null,
        fenZiLiang: null,
        zhuYaoGongXiao: null,
        shiYingZheng: null,
        shangPinMing: null,
        shengChanQiYe: null,
        jiXing: null,
        geiYaoTuJing: null,
        youXianQi: null,
        yongFaYongLiang: null,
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
    /** 查询ID-05 -21 -36 抗肿瘤药物列表 */
    getList() {
      this.loading = true;
      listTdmKangZhongLiuYaoWu(this.queryParams).then(response => {
        this.TdmKangZhongLiuYaoWuList = response.rows;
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
        tongYongMing: null,
        dengJiHao: null,
        fenZiShi: null,
        fenZiLiang: null,
        zhuYaoGongXiao: null,
        shiYingZheng: null,
        shangPinMing: null,
        shengChanQiYe: null,
        jiXing: null,
        geiYaoTuJing: null,
        youXianQi: null,
        yongFaYongLiang: null,
        createTime: null,
        updateTime: null,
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
      this.title = "添加ID-05 -21 -36 抗肿瘤药物";
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_kang_zhong_liu_yao_wu');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_kang_zhong_liu_yao_wu');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmKangZhongLiuYaoWu(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改ID-05 -21 -36 抗肿瘤药物";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmKangZhongLiuYaoWu(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmKangZhongLiuYaoWu(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除ID-05 -21 -36 抗肿瘤药物编号为"' + ids + '"的数据项？').then(function() {
        return delTdmKangZhongLiuYaoWu(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdm/TdmKangZhongLiuYaoWu/export', {
        ...this.queryParams
      }, `TdmKangZhongLiuYaoWu_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
