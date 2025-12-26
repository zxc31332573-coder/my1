// pages/custom-chat/custom-chat.js
// 更新的啊
var that = this
const {
 chatAdd,
 addtime,
        page,
 chatSave,
 chathelper
} = require('../../api/index.js')


Page({

 /**
  * 页面的初始数据
  */
 data: {
  token:"",
  content: "",
  nowAddDate: "",
  chatHistory: "",
  currentIndex: "",
  isShow: false,
  serviceText: '转智能聊天',
  isChathelper: false,
  timer: null,
  avatarurl:''
 },


onLoad(options) {
 const baseURL=wx.getStorageSync('baseURL')
 this.setData({
  avatarurl:baseURL+'/'+wx.getStorageSync('avatarurl')
 })
 },
onShow() {

 },
 /**
  * 生命周期函数--监听页面初次渲染完成
  */
 async onReady() {
  let token=wx.getStorageSync('token')
  if(token){
   let obj={
    order:'asc',
    limit:1000,
    userid:wx.getStorageSync('userid')
   }
   const {
    data
   } = await page("chat",obj);
   this.dataFormat(data)
  }
  this.setData({token})

 },



 /**
  * 生命周期函数--监听页面隐藏
  */
 onHide() {
  clearInterval(this.data.timer);
  this.setData({
   timer: null
  })
  // wx.reLaunch({
  //  url: "/pages/index/index"
  // })
 },
 async sendTap() {
  if(!this.data.token){
   wx.showToast({
    title: '请登录后再操作',
    icon:'error'
   })
   return
  }
  var currentList
  var chatHistory = this.data.chatHistory
  const id = getApp().globalData.userInfo.id
  this.update(this.data.content, id)
                                  

  this.setData({
   content: "",
   isShow: false
  })
 },

 addTap() {
  if(!this.data.token){
   wx.showToast({
    title: '请登录后再操作',
    icon:'error'
   })
   return
  }
  this.setData({
   isShow: !this.data.isShow
  })
 },
 selectFileTap() {
  this.setData({
   isShow: true
  })
// this.data.timer = setInterval(async () => {
//     const {
//         data
//     } = await addtime("addtime", "asc", 1000);
//     this.dataFormat(data)
// }, 1000)
  this.setData({
   timer: setInterval(async () => {
    let obj={
     order:'asc',
     limit:1000,
     userid:wx.getStorageSync('userid')
    }
    const {
     data
    } = await page("chat",obj);
    this.dataFormat(data)
   }, 1000)
  })
  wx.chooseImage({
   count: 1,
   sizeType: ['compressed'],
   sourceType: ['album', 'camera'],
   success: async (res) => {
    const tempFilePaths = res.tempFilePaths;
// 本地临时图片的路径
    this.setData({
     tempPath: tempFilePaths[0]
    })

    this.setData({
     isShow: false
    })

    const baseURL = wx.getStorageSync('baseURL')
    wx.uploadFile({
     url: `${baseURL}/file/upload`,
     filePath: res.tempFilePaths[0],
     name: 'file',
     header: {
      'Token': wx.getStorageSync('token')
     },
     success: async (uploadFileRes) => {
      let result = JSON.parse(uploadFileRes.data);
      if (result.code == 0) {
       const id = wx.getStorageSync('id')
       this.update('upload/' + result.file, id)
      } else {
       wx.showToast({
        title: result.msg,
        icon: 'none',
        duration: 2000
       });
      }


     }
    })
    this.setData({
     face: tempFilePaths[0]
    });

   }
  })

 },
 async update(ask, id) {
  console.log("ask", ask);
  var currentList
  const personask = {
   ask: ask
  }
  await chatAdd(personask)
  var chatHistory = this.data.chatHistory
  let obj={
   order:'asc',
   limit:1000,
   userid:wx.getStorageSync('userid')
  }
  const {
   data
  } = await page("chat",obj);
  this.dataFormat(data)

// 如果只转人工是时候不用执行chathelper（）查找返回内容
  if (this.data.isChathelper) {
   let {
    data
   } = await chathelper(1, ask)
   setTimeout(async () => {
    if (data.list.length == 0) {
     const reply = {
      reply: "主人，小搏还不够聪明，无法理解您的意思！",
      userid: getApp().globalData.userInfo.id
     }
     await chatSave(reply)
    } else {
     const reply = {
      reply: data?.list[0]?.reply,
      userid: id
     }
     await chatSave(reply)
    }

   }, 1000)

  } else {
// 人工聊天
  }
  this.setData({
   timer: setInterval(async () => {
    let obj={
     order:'asc',
     limit:1000,
     userid:wx.getStorageSync('userid')
    }
    const {
     data
    } = await page("chat",obj);
    var currentList = data.list;
    if (currentList?.length > chatHistory?.length) {
     let obj={
      order:'asc',
      limit:1000,
      userid:wx.getStorageSync('userid')
     }
     const {
      data
     } = await page("chat",obj);
     this.dataFormat(data)
    } else {
     return;
    }
   }, 2000)
  })
 },
// 辅助函数，根据URL和文件扩展名返回HTML标签
 getImageOrTextHtml(url,text) {
  const imageExtensions = ['.jpg', '.png', '.avif']; // 图像文件扩展名数组
  const fileExtension = text!==null?text.slice(-4).toLowerCase():''; // 获取文件扩展名（转换为小写以进行比较）
  if (imageExtensions.includes(fileExtension)) {
   let result=url+text.replace('upload','file')
   return `<img src='${result}' style="width: 30vw;height: 24vh;object-fit: contain;"/>`;
  } else {
   if(text==""){
    console.log('11',text);
    return ''
   }else{
    return `<p>${text}</p>`;
   }
  }
 }
 ,
 dataFormat(data) {
  const index = data.list.length - 1
  const url = wx.getStorageSync('baseURL') + '/'
  const result = data.list.map(item => {

   item.ask = item.ask!=null?this.getImageOrTextHtml(url,item.ask):'';
   item.reply =item.reply!=null? this.getImageOrTextHtml(url,item.reply):'';
   return item;
  })
  const num = result.length - 1
  // console.log('result',result);
  this.setData({
   chatHistory: result,
   currentIndex: `i` + num
  })
 },


 async intelligentService() {

  var chatHistory = this.data.chatHistory
  var isChathelper = !this.data.isChathelper
  this.setData({
   isShow: false,
   isChathelper
  })
  if (isChathelper) {
   await new Promise((resolve) => {
    this.setData({
     serviceText: "转人工服务",
     isChathelper: true
    }, resolve);
   });
// 开启智能聊天
   const userid = getApp().globalData.userInfo.id
   const reply = {
    reply: "主人，我是您的智能助手小搏，请问有什么可以帮您！",
    userid
   }
   await chatSave(reply)
   let obj={
    order:'asc',
    limit:1000,
    userid:wx.getStorageSync('userid')
   }
   const {
    data
   } = await page("chat",obj);
   this.dataFormat(data)
   clearInterval(this.data.timer);
   this.setData({
    timer: null
   })
// 其他代码...
   console.log("zhi");
  } else {
   await new Promise((resolve) => {
    this.setData({
     serviceText: "转智能聊天",
     isChathelper: false
    }, resolve);
   });
   const reply = {
    reply: "您好，在线客服很高兴为您服务！",
    userid: getApp().globalData.userInfo.id
   }
   await chatSave(reply)
   let obj={
    order:'asc',
    limit:1000,
    userid:wx.getStorageSync('userid')
   }
   const {
    data
   } = await page("chat",obj);
   this.dataFormat(data)
// 人工聊天
   this.data.timer
// 其他代码...
  }
 },
 /**
  * 生命周期函数--监听页面卸载
  */
 onUnload() {
  clearInterval(this.data.timer);
  this.setData({
   timer: null
  })
  // wx.reLaunch({
  //  url: "/pages/index/index"
  // })
 },

 /**
  * 页面相关事件处理函数--监听用户下拉动作
  */
 onPullDownRefresh() {

 },
// intelligentChat(){},

 /**
  * 页面上拉触底事件的处理函数
  */
 onReachBottom() {

 },

 /**
  * 用户点击右上角分享
  */
 onShareAppMessage() {

 },

})