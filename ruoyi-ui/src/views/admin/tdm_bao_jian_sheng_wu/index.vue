<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="药品名称" prop="yaoPinMingCheng">
        <el-input
          v-model="queryParams.yaoPinMingCheng"
          placeholder="请输入药品名称"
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
          v-hasPermi="['admin:tdm_bao_jian_sheng_wu:add']"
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
          v-hasPermi="['admin:tdm_bao_jian_sheng_wu:edit']"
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
          v-hasPermi="['admin:tdm_bao_jian_sheng_wu:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['admin:tdm_bao_jian_sheng_wu:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="tdm_bao_jian_sheng_wuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="类型" prop="baoJianLeiXing" >
        <template slot-scope="scope">
          <span v-if="scope.row.baoLeiXing == 1">乳酸菌</span>
          <span v-if="scope.row.baoLeiXing == 2">葡萄糖酸钙</span>
          <span v-if="scope.row.baoLeiXing == 3">乳酸锌</span>
          <span v-if="scope.row.baoLeiXing == 4">乳酸菌素</span>
          <span v-if="scope.row.baoLeiXing == 5">维生素D</span>
        </template>
      </el-table-column>
      <el-table-column label="药品名称" align="center" prop="yaoPinMingCheng" />
      <el-table-column label="规格" align="center" prop="guiGe" />
      <el-table-column label="生产企业" align="center" prop="shengChanQiYe" />
      <el-table-column label="药品批准文号" align="center" prop="yaoPinPiZhun" />
      <el-table-column label="产品批号" align="center" prop="chanPinPiHao" />
      <el-table-column label="有效期" align="center" prop="youXiaoQi" />
      <el-table-column label="用法" align="center" prop="yongFa" />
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
            v-hasPermi="['admin:tdm_bao_jian_sheng_wu:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['admin:tdm_bao_jian_sheng_wu:remove']"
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

    <!-- 添加或修改保健生物制剂对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="类型" >
          <el-select v-model="form.baoLeiXing" placeholder="请选择" style="width: 100%;">
            <el-option v-for="item in stateArr" :key="item.value" :label="item.label" :value="parseInt(item.value)">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="药品名称" prop="yaoPinMingCheng">
          <el-input v-model="form.yaoPinMingCheng" placeholder="请输入药品名称" />
        </el-form-item>
        <el-form-item label="规格" prop="guiGe">
          <el-input v-model="form.guiGe" placeholder="请输入规格" />
        </el-form-item>
        <el-form-item label="生产企业" prop="shengChanQiYe">
          <el-input v-model="form.shengChanQiYe" placeholder="请输入生产企业" />
        </el-form-item>
        <el-form-item label="药品批准文号" prop="yaoPinPiZhun">
          <el-input v-model="form.yaoPinPiZhun" placeholder="请输入药品批准文号" />
        </el-form-item>
        <el-form-item label="产品批号" prop="chanPinPiHao">
          <el-input v-model="form.chanPinPiHao" placeholder="请输入产品批号" />
        </el-form-item>
        <el-form-item label="有效期" prop="youXiaoQi">
          <el-input v-model="form.youXiaoQi" placeholder="请输入有效期" />
        </el-form-item>
        <el-form-item label="主要成分" prop="zhuYaoChengFen">
          <el-input v-model="form.zhuYaoChengFen" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="适应症或功能主治" prop="shiYingZheng">
          <el-input v-model="form.shiYingZheng" placeholder="请输入适应症或功能主治" />
        </el-form-item>
        <el-form-item label="用法" prop="yongFa">
          <el-input v-model="form.yongFa" placeholder="请输入用法" />
        </el-form-item>
        <el-form-item label="用量" prop="yongLiang">
          <el-input v-model="form.yongLiang" placeholder="请输入用量" />
        </el-form-item>
        <el-form-item label="禁忌" prop="jinJi">
          <el-input v-model="form.jinJi" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="不良反应和注意事项" prop="buLiangFanYing">
          <el-input v-model="form.buLiangFanYing" type="textarea" placeholder="请输入内容" />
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
  import { listTdm_bao_jian_sheng_wu, getTdm_bao_jian_sheng_wu, delTdm_bao_jian_sheng_wu, addTdm_bao_jian_sheng_wu, updateTdm_bao_jian_sheng_wu,to_examine } from "@/api/admin/tdm_bao_jian_sheng_wu";

  export default {
    name: "Tdm_bao_jian_sheng_wu",
    data() {
      return {
        stateArr: [
          {value: '1',label: '乳酸菌'},
          {value: '2',label: '葡萄糖酸钙'},
          {value: '3',label: '乳酸锌'},
          {value: '4',label: '乳酸菌素'},
          {value: '5',label: '维生素D'}],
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
        // 保健生物制剂表格数据
        tdm_bao_jian_sheng_wuList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          baoLeiXing: null,
          yaoPinMingCheng: null,
          guiGe: null,
          shengChanQiYe: null,
          yaoPinPiZhun: null,
          chanPinPiHao: null,
          youXiaoQi: null,
          zhuYaoChengFen: null,
          shiYingZheng: null,
          yongFa: null,
          yongLiang: null,
          jinJi: null,
          buLiangFanYing: null,
          typeId: [],
          shenHe: null
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
          // baoLeiXing: [
          //   { required: true, message: "1: 乳酸菌 2: 葡萄糖酸钙 3: 乳酸锌 4: 乳酸菌素不能为空", trigger: "change" }
          // ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询保健生物制剂列表 */
      getList() {
        this.loading = true;
        listTdm_bao_jian_sheng_wu(this.queryParams).then(response => {
          this.tdm_bao_jian_sheng_wuList = response.rows;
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
          baoLeiXing: 1,
          yaoPinMingCheng: null,
          guiGe: null,
          shengChanQiYe: null,
          yaoPinPiZhun: null,
          chanPinPiHao: null,
          youXiaoQi: null,
          zhuYaoChengFen: null,
          shiYingZheng: null,
          yongFa: null,
          yongLiang: null,
          jinJi: null,
          buLiangFanYing: null,
          createTime: null,
          updateTime: null,
          typeId: ['10'],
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
        this.title = "添加保健生物制剂";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getTdm_bao_jian_sheng_wu(id).then(response => {
          this.form = response.data;
          this.form.typeId = this.form.typeId.split(",");
          this.open = true;
          this.title = "修改保健生物制剂";
        });
      },
      getValue: function(row) {
        // 修改值为已初审
        if (row.shenHe == 0){
          to_examine(row.id,1,'tdm_bao_jian_sheng_wu');
          // 修改值为已终审
        } else if (row.shenHe == 1){
          to_examine(row.id,2,'tdm_bao_jian_sheng_wu');
        } else if (row.shenHe == 2){
          this.$modal.msgSuccess("已终审！");
        }
        this.getList();
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.typeId = this.form.typeId.join(",");
            if (this.form.id != null) {
              updateTdm_bao_jian_sheng_wu(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addTdm_bao_jian_sheng_wu(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除保健生物制剂编号为"' + ids + '"的数据项？').then(function() {
          return delTdm_bao_jian_sheng_wu(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('admin/tdm_bao_jian_sheng_wu/export', {
          ...this.queryParams
        }, `tdm_bao_jian_sheng_wu_${new Date().getTime()}.xlsx`)
      }
    }
  };
</script>
