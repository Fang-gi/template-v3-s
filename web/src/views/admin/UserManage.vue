<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <el-form-item label="用户名" prop="username">
            <el-input v-model="searchForm.username" clearable></el-input>
          </el-form-item>
          <el-form-item label="电话" prop="tel">
            <el-input v-model="searchForm.tel" clearable></el-input>
          </el-form-item>


          <el-form-item label="状态" prop="status">
            <el-select v-model="searchForm.status" placeholder="请选择" clearable filterable style="width:150px">
              <el-option :label="item" :key ="item" :value="item" v-for="item in statusList"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :icon="Search" @click="search">搜索</el-button>
            <el-button type="" :icon="Refresh" @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
        <el-space>
          <el-button type="primary" :icon="Plus" @click="add">新增</el-button>
          <el-button type="danger" :icon="Delete" @click="batchDelete(null)">批量删除</el-button>
        </el-space>
      </el-card>
      <el-card>
        <el-table :data="listData" style="width: 100%">
          <el-table-column type="selection" width="55" />
          <el-table-column property="id" label="ID" />
          <el-table-column property="username" label="用户名" width="120" />
          <el-table-column property="nickname" label="昵称" />
          <el-table-column property="avatarUrl" label="头像" >
            <template #default="scope">
              <el-image v-if="scope.row.avatarUrl"
                        style="width: 100px;height: 100px"
                        :src="scope.row.avatarUrl"
                        :preview-src-list="[scope.row.avatarUrl]"
                        :preview-teleported="true"
                        >
              </el-image>
            </template>
          </el-table-column>
          <el-table-column property="tel" label="电话" />
          <el-table-column property="email" label="邮箱" />
          <el-table-column property="createTime" label="创建时间" />
          <el-table-column property="status" label="状态" />
          <el-table-column label="操作" width="200" fixed="right">
            <template #default="scope">
              <el-button type="primary" :icon="Edit" @click="edit(scope.row)">编辑</el-button>
              <el-button type="danger" :icon="Delete" @click="deleteOne(scope.row)">删除</el-button>
            </template>
            </el-table-column>
        </el-table>
        <div style="margin-top: 20px">
          <el-pagination
              @current-change="currentChange"
              @size-change="sizeChange"
              :page-size="pageInfo.pageSize"
              :current-page="pageInfo.pageNum"
              background
              layout="totel,sizes,prev, pager, next"
              :total="pageInfo.total"
          />
        </div>
      </el-card>
    </el-space>
    <el-dialog
        v-model="dialogOpen"
        v-if="dialogOpen"
        :title="formData.id?'编辑':'新增'"
        width="500"
    >
       <el-form ref="formRef" :model="formData" label-width="100">
         <el-form-item label="用户名" prop="username"
                       :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
         >
          <el-input v-model="formData.username"></el-input>
         </el-form-item>
         <el-form-item label="昵称" prop="nickname"
                       :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
         >
           <el-input v-model="formData.nickname"></el-input>
         </el-form-item>
         <el-form-item label="头像" prop=""
                       :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
         >
           <MyUpload type="imageCard" :limit="1" :files="formData.avatarUrl"
                     @setFiles="formData.avatarUrl=$event" v-if="dialogOpen">
           </MyUpload>
         </el-form-item>
         <el-form-item label="电话" prop="tel"
                       :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
         >
           <el-input v-model="formData.tel"></el-input>
         </el-form-item>

         <el-form-item label="邮箱" prop="email"
                       :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
         >
           <el-input v-model="formData.email"></el-input>
         </el-form-item>

         <el-form-item label="状态" prop="status"
                       :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
         >
            <el-radio-group v-model="formData.status">
              <el-radio v-for="item in statusList" :key="item" :label="item">{{item}}</el-radio>
            </el-radio-group>
         </el-form-item>


       </el-form>
      <template #footer>
        <el-button type="primary" :icon="Check" @click="submit">提交</el-button>
        <el-button type="" :icon="Close" @click="closeDialog">取消</el-button>

      </template>
    </el-dialog>
  </div>
</template>
<script setup>
import {Refresh, Search,Plus,Delete,Edit,Check,Close} from '@element-plus/icons-vue'
import {ref, toRaw} from "vue";
import request from "@/utils/http.js"
import {toFormData} from "axios";
import MyUpload from "@/components/MyUpload.vue";
import {ElMessage, ElMessageBox} from "element-plus";
const searchFormComponents=ref()
// 搜索参数
const searchForm = ref({
  username: undefined,
  tel: undefined,
  status: undefined
})
//分页
const pageInfo = ref({
  //当前页
  pageNum:1,
  //每页条数
  pageSize:10,
  //总条数
  total:0
})
//状态
const statusList=ref(['启用','禁用'])
const listData=ref([
  {
    username:"张三",
    nickname:"zs"

  }
])

//新增编辑
const formData=ref({})
//控制弹窗的开关
const dialogOpen=ref(false)
const formRef=ref()

getPageList()
function getPageList(){
  //向后端发起请求 分页参数+搜索参数
  request.get("/user/page",{
    params:Object.assign(toRaw(searchForm.value),toRaw(pageInfo.value))
  }).then(res =>{
      listData.value=res.data.list
      pageInfo.value.total=res.data.total
  })
}

//搜索
function search(){
  //档用户搜索的时候，分页需要重置为第一页
    pageInfo.value.pageNum=1
  getPageList()

}
//重置搜索
function resetSearch(){
  searchFormComponents.value.resetFields()
  getPageList()

}
//选择分页
function currentChange(num){
  pageInfo.value.pageNum=num
  getPageList()


}
//改变分页数量
function sizeChange(num){
  pageInfo.value.pageSize=num
  getPageList()

}
function add(){
  //请空值
  formData.value={}
  //formRef.value.resetFields()
  //点击按钮，打开弹窗
  dialogOpen.value=true

}
function edit(row){
  formData.value=Object.assign({},row)
  dialogOpen.value=true
}
//批量删除
function batchDelete(rows){

  const ids=rows.map(item =>item.id)
  ElMessageBox.confirm(
      `此操作将永久删除ID为[${ids}]的数据，是否继续?`,
      'Warning',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
        center: true,
      }
  )
      .then(() => {
        ElMessage({
          type: 'success',
          message: '删除成功',
        })
      })
      .catch(() => {
        ElMessage({
          type: 'info',
          message: '取消删除',
        })
      })

}
//单个删除
function deleteOne(row){
  batchDelete([row])

}
//数据新增编辑
function submit(){
  formRef.value.validate((valid)=>{
      if(!valid){
        ElMessage({
          message:"验证失败，请检查",
          type:"warning"
        })
        return
      }
      //三元表达式
      const requestMethod=formData.value.id ? request.put : request.post
      const url=formData.value.id ? "/user/update" : "/user/add"
      requestMethod(url,formData.value).then(res=>{
        dialogOpen.value=false
        ElMessage({
          message:res.msg,
          type:"success"
        })
        //重新获取列表
        getPageList()
      })
  })
}
//关闭弹窗
function closeDialog(){
  dialogOpen.value=false
}
</script>
