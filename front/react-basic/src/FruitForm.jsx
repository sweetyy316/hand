import React, { useState, useEffect } from 'react';

export default function UserList() {
  const [users, setUsers] = useState({ content: [] });
  const [filteredUsers, setFilteredUsers] = useState([]);
  const [userFilter, setUserFilter] = useState('all'); // 'all', 'normal', 'admin'
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [currentUser, setCurrentUser] = useState(null);
  const [formData, setFormData] = useState({
    userName: '',
    tenantId: '',
    userPassword: '',
    phonenumber: '',
    info: '',
    objectVersionNumber: 1,
    creationDate: '',
    createdBy: '',
    lastUpdateDate: '',
    lastUpdatedBy: '',
    role: 0 // 添加role字段，默认为普通用户
  });
  const [isLoading, setIsLoading] = useState(false);
  const [message, setMessage] = useState({ text: '', type: '' });
  
  // 图片相关状态
  const [userImages, setUserImages] = useState({});
  const [showImagesForUser, setShowImagesForUser] = useState(null);
  
  // 图片预览状态
  const [isPreviewOpen, setIsPreviewOpen] = useState(false);
  const [previewImage, setPreviewImage] = useState(null);

  // 获取用户列表
  const fetchUsers = async () => {
    setIsLoading(true);
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        showMessage('未找到登录信息，请重新登录', 'error');
        setIsLoading(false);
        return;
      }

      const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s', {
        method: 'GET',
        headers: {
          'Authorization': `Bearer ${token}`
        }
      });

      if (response.ok) {
        const data = await response.json();
         
        setUsers(data);
       
        // 应用当前筛选
        filterUsers(userFilter, data.content);
      } else {
        showMessage('获取用户列表失败', 'error');
      }
    } catch (err) {
      showMessage('网络错误，无法获取用户列表', 'error');
      console.error('获取用户列表错误:', err);
    } finally {
      setIsLoading(false);
    }
  };

  // 筛选用户
  const filterUsers = (filter, usersList = users.content) => {
    // 确保 usersList 是数组
    let userListArray = [];
    if (Array.isArray(usersList)) {
      userListArray = usersList;
    } else if (usersList && typeof usersList === 'object' && Array.isArray(usersList.content)) {
      // 如果是封装对象且有content数组
      userListArray = usersList.content;
    } else if (usersList && typeof usersList === 'object') {
      // 如果是单个对象，放入数组
      userListArray = [usersList];
    }
    // 如果 usersList 是其他类型或 falsy 值，保持空数组
    
    console.log('用户数据:', userListArray);
    let filtered = [];
    
    switch (filter) {
      case 'normal':
        filtered = userListArray.filter(user => user && user.role === 0);
        break;
      case 'admin':
        filtered = userListArray.filter(user => user && user.role === 1);
        break;
      default: // 'all'
        // 过滤掉 undefined 或 null 的用户
        filtered = userListArray.filter(user => user !== undefined && user !== null);
    }
    
    setFilteredUsers(filtered);
    setUserFilter(filter);
  };

  useEffect(() => {
    fetchUsers();
  }, []);

  // 处理表单输入
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  // 打开模态框
  const openModal = (user = null) => {
    if (user) {
      setCurrentUser(user);
      setFormData({
        userName: user.userName || '',
        tenantId: user.tenantId || '',
        userPassword: '',
        phonenumber: user.phonenumber || '',
        info: user.info || '',
        objectVersionNumber: user.objectVersionNumber || 1,
        creationDate: user.creationDate || '',
        createdBy: user.createdBy || '',
        lastUpdateDate: user.lastUpdateDate || '',
        lastUpdatedBy: user.lastUpdatedBy || '',
        role: user.role || 0 // 初始化role字段
      });
    } else {
      setCurrentUser(null);
      // 使用您提供的JSON数据作为默认值
      setFormData({
        userName: '甜甜',
        tenantId: 30,
        userPassword: '',
        phonenumber: '111',
        info: '111',
        objectVersionNumber: 2,
        creationDate: '2025-07-25 18:35:08',
        createdBy: 2438,
        lastUpdateDate: '2025-07-25 18:36:58',
        lastUpdatedBy: 2438,
        role: 0 // 默认为普通用户
      });
    }
    setIsModalOpen(true);
  };

  // 关闭模态框
  const closeModal = () => {
    setIsModalOpen(false);
    setCurrentUser(null);
    setFormData({
      userName: '',
      tenantId: '',
      userPassword: '',
      phonenumber: '',
      info: '',
      objectVersionNumber: 1,
      creationDate: '',
      createdBy: '',
      lastUpdateDate: '',
      lastUpdatedBy: '',
      role: 0 // 重置role字段
    });
  };

  // 保存用户
  const saveUser = async () => {
    // 基本验证
    if (!formData.userName.trim()) {
      showMessage('用户名不能为空', 'error');
      return;
    }
    
    if (!currentUser && !formData.userPassword.trim()) {
      showMessage('密码不能为空', 'error');
      return;
    }

  
      const token = localStorage.getItem('token');
      if (!token) {
        showMessage('未找到登录信息，请重新登录', 'error');
        return;
      }

      if (currentUser) {
        // 更新用户
        const updateData = {
          ...currentUser,
          ...formData,
          lastUpdateDate: new Date().toISOString().slice(0, 19).replace('T', ' '),
          lastUpdatedBy: 1
        };

        const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
          },
          body: JSON.stringify([updateData])
        }); // 修复：添加了缺失的闭合括号

        if (response.ok) {
          const result = await response.json();
          // 更新前端状态
          const updatedUsers = users.content.map(user =>
              user.id === currentUser.id ? result[0] : user
          );
          setUsers({ ...users, content: updatedUsers });
          // 重新应用筛选
          filterUsers(userFilter);
          showMessage('用户更新成功', 'success');
          fetchUsers(); // 重新获取用户列表
        } else {
          showMessage('用户更新失败', 'error');
        }
      } else {
        // 新增用户
        // 明确排除 id 字段，确保在新增用户时不会传递 ID
        const { id, ...newUserData } = formData;
        const newUser = {
          ...newUserData,
          creationDate: new Date().toISOString().slice(0, 19).replace('T', ' '),
          createdBy: 1,
          lastUpdateDate: new Date().toISOString().slice(0, 19).replace('T', ' '),
          lastUpdatedBy: 1,
          objectVersionNumber: 1
        };

        const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
          },
          body: JSON.stringify([newUser])
        });

       // ... existing code ...
// ... existing code ...
if (response.ok) {
  try {
    const result = await response.json();
    const createdUser = result && result.length > 0 ? result[0] : newUser;
    // 确保 createdUser 有 id 字段
    if (!createdUser.id && result && result.id) {
      createdUser.id = result.id;
    }
    setUsers({ ...users, content: [...users.content, createdUser] });
    // 重新应用筛选
    filterUsers(userFilter);
    showMessage('用户添加成功', 'success');
    
    // 在单独的 try-catch 块中重新获取用户列表，以避免影响主要的成功流程
    try {
      await fetchUsers(); // 重新获取用户列表
    } catch (fetchError) {
      console.error('重新获取用户列表失败:', fetchError);
      // 这里可以选择是否显示额外的消息
    }
  } catch (jsonError) {
    // 如果解析 JSON 失败，使用 newUser 作为 createdUser
    setUsers({ ...users, content: [...users.content, newUser] });
    // 重新应用筛选
    filterUsers(userFilter);
    showMessage('用户添加成功', 'success');
    
    // 在单独的 try-catch 块中重新获取用户列表，以避免影响主要的成功流程
    try {
      await fetchUsers(); // 重新获取用户列表
    } catch (fetchError) {
      console.error('重新获取用户列表失败:', fetchError);
      // 这里可以选择是否显示额外的消息
    }
    
    console.error('解析新增用户响应JSON失败:', jsonError);
  }
} else {
  showMessage('用户添加失败', 'error');
}
}

    closeModal();
  };

  // 删除用户
  const deleteUser = async (userId) => {
    if (!window.confirm('确定要删除这个用户吗？')) return;

    try {
      const token = localStorage.getItem('token');
      if (!token) {
        showMessage('未找到登录信息，请重新登录', 'error');
        return;
      }

      // 构造要发送的数据
      const userToDelete = users.content.find(user => user.id === userId);
      if (!userToDelete) {
        showMessage('未找到要删除的用户', 'error');
        return;
      }

      const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s', {
        method: 'DELETE',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify([userToDelete])
      });

      if (response.ok) {
        // 更新前端状态
        const updatedUsers = users.content.filter(user => user.id !== userId);
        setUsers({ ...users, content: updatedUsers });
        // 重新应用筛选
        filterUsers(userFilter);
        // 清除该用户的图片数据
        setUserImages(prev => {
          const newImages = { ...prev };
          delete newImages[userId];
          return newImages;
        });
        // 如果删除的是当前显示图片的用户，则关闭图片显示
        if (showImagesForUser === userId) {
          setShowImagesForUser(null);
        }
        showMessage('用户删除成功', 'success');
        fetchUsers(); // 重新获取用户列表
      } else {
        showMessage('用户删除失败', 'error');
      }
    } catch (err) {
      showMessage('网络错误，无法删除用户', 'error');
      console.error('删除用户错误:', err);
    }
  };

  // 获取用户图片
  const fetchUserImages = async (userId) => {
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        showMessage('未找到登录信息，请重新登录', 'error');
        return;
      }

      const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s/${userId}/images`, {
        method: 'GET',
        headers: {
          'Authorization': `Bearer ${token}`
        }
      });

      if (response.ok) {
        const images = await response.json();
        setUserImages(prev => ({ ...prev, [userId]: images }));
        setShowImagesForUser(userId);
      } else {
        showMessage('获取用户图片失败', 'error');
      }
    } catch (err) {
      showMessage('网络错误，无法获取用户图片', 'error');
      console.error('获取用户图片错误:', err);
    }
  };

  // 显示消息提示
  const showMessage = (text, type) => {
    setMessage({ text, type });
    setTimeout(() => setMessage({ text: '', type: '' }), 3000);
  };

  // 切换图片显示
  const toggleUserImages = (userId) => {
    if (showImagesForUser === userId) {
      setShowImagesForUser(null);
    } else {
      // 如果还没有该用户的图片数据，则获取
      if (!userImages[userId]) {
        fetchUserImages(userId);
      } else {
        setShowImagesForUser(userId);
      }
    }
  };

  // 增加图片查看次数
  const incrementViewCount = async (imageId, userId) => {
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        console.error('未找到登录信息，请重新登录');
        return;
      }

      const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/${imageId}/view`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        }
      });

      if (response.ok) {
        // 更新本地状态中的查看次数
        setUserImages(prev => {
          const userImages = prev[userId] || [];
          return {
            ...prev,
            [userId]: userImages.map(image =>
              image.id === imageId
                ? { ...image, view: (image.view || 0) + 1 }
                : image
            )
          };
        });
      } else {
        console.error('增加图片查看次数失败');
      }
    } catch (err) {
      console.error('增加图片查看次数错误:', err);
    }
  };

  // 增加图片下载次数
  const incrementDownloadCount = async (imageId, userId) => {
    try {
      // 注意：这个接口是公开的，不需要传递Authorization头
      const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/${imageId}/download`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        }
      });

      if (response.ok) {
        // 更新本地状态中的下载次数
        setUserImages(prev => {
          const userImages = prev[userId] || [];
          return {
            ...prev,
            [userId]: userImages.map(image =>
              image.id === imageId
                ? { ...image, downloadcount: (image.downloadcount || 0) + 1 }
                : image
            )
          };
        });
      } else {
        console.error('增加图片下载次数失败');
      }
    } catch (err) {
      console.error('增加图片下载次数错误:', err);
    }
  };

  // 下载图片
  const downloadImage = async (imageUrl, imageName, imageId, userId) => {
    // 确保图片URL存在
    if (!imageUrl) {
      console.error('图片URL不存在');
      return;
    }

    try {
      // 通过后端代理接口下载图片（不再传递Authorization头）
      const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/proxy-download?imageUrl=${encodeURIComponent(imageUrl)}`, {
        method: 'GET'
        // 移除headers部分
      });
      
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }
      
      // 将图片数据转换为 Blob
      const blob = await response.blob();
      
      // 创建对象 URL
      const url = URL.createObjectURL(blob);
      
      // 创建一个隐藏的<a>元素
      const link = document.createElement('a');
      
      // 设置下载链接
      link.href = url;
      
      // 处理文件名，确保包含适当的扩展名
      let fileName = imageName || 'image';
      
      // 如果文件名不包含扩展名，尝试从URL中提取或根据 blob 类型添加
      if (!fileName.includes('.')) {
        // 尝试从URL中提取文件名
        const urlFileName = imageUrl.split('/').pop().split('?')[0];
        if (urlFileName.includes('.')) {
          fileName = urlFileName;
        } else {
          // 根据 blob 类型添加扩展名
          const mimeType = blob.type;
          if (mimeType === 'image/jpeg') {
            fileName += '.jpg';
          } else if (mimeType === 'image/png') {
            fileName += '.png';
          } else if (mimeType === 'image/gif') {
            fileName += '.gif';
          } else if (mimeType === 'image/bmp') {
            fileName += '.bmp';
          } else {
            // 默认使用jpg格式
            fileName += '.jpg';
          }
        }
      }
      
      // 设置下载文件名
      link.download = fileName;
      
      // 添加到DOM中
      document.body.appendChild(link);
      
      // 触发点击事件
      link.click();
      
      // 从DOM中移除
      document.body.removeChild(link);
      
      // 释放对象 URL
      URL.revokeObjectURL(url);
      
      // 增加下载次数
      await incrementDownloadCount(imageId, userId);
    } catch (error) {
      console.error('图片下载失败:', error);
      // 可以在这里添加错误提示
    }
  };

  // 删除图片
  const deleteImage = async (imageId, userId) => {
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        console.error('未找到登录信息，请重新登录');
        return;
      }

      // 构造要删除的图片对象
      const userImageList = userImages[userId] || [];
      const imageToDelete = userImageList.find(image => image.id === imageId);
      if (!imageToDelete) {
        console.error('未找到要删除的图片');
        return;
      }

      // 发送删除请求
      const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s', {
        method: 'DELETE',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify([imageToDelete])
      });

      if (response.ok) {
        // 从本地状态中移除已删除的图片
        setUserImages(prevImages => {
          const updatedUserImages = prevImages[userId]?.filter(image => image.id !== imageId) || [];
          return {
            ...prevImages,
            [userId]: updatedUserImages
          };
        });
        
        // 如果正在预览被删除的图片，则关闭预览
        if (previewImage && previewImage.id === imageId) {
          closeImagePreview();
        }
        
        console.log('图片删除成功');
      } else {
        console.error('删除图片失败');
      }
    } catch (err) {
      console.error('删除图片错误:', err);
    }
  };

  // 打开图片预览
  const openImagePreview = async (image, userId) => {
    // 先增加查看次数
    await incrementViewCount(image.id, userId);
    // 设置预览图片并打开预览模态框
    setPreviewImage(image);
    setIsPreviewOpen(true);
  };

  // 关闭图片预览
  const closeImagePreview = () => {
    setIsPreviewOpen(false);
    setPreviewImage(null);
  };

  return (
    <div className="user-list-container">
      <style>
        {`
          .user-list-container { max-width: 1200px; margin: 0 auto; padding: 20px; }
          .header-actions { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; flex-wrap: wrap; gap: 10px; }
          .header-left h2 { margin: 0; color: #333; }
          .header-right { display: flex; gap: 10px; }
          .add-btn, .filter-btn { padding: 8px 16px; border: none; border-radius: 4px; cursor: pointer; }
          .add-btn { background-color: #007bff; color: white; }
          .add-btn:hover { background-color: #0056b3; }
          .filter-btn { background-color: #f8f9fa; color: #333; border: 1px solid #ddd; }
          .filter-btn:hover { background-color: #e9ecef; }
          .filter-btn.active { background-color: #007bff; color: white; border-color: #007bff; }
          .message { padding: 10px; margin-bottom: 20px; border-radius: 4px; }
          .message.success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
          .message.error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
          .user-table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }
          .user-table th, .user-table td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
          .user-table th { background-color: #f8f9fa; font-weight: bold; }
          .user-table tr:hover { background-color: #f5f5f5; }
          .action-btn { padding: 4px 8px; margin: 0 2px; border: none; border-radius: 3px; cursor: pointer; font-size: 12px; }
          .edit-btn { background-color: #28a745; color: white; }
          .edit-btn:hover { background-color: #218838; }
          .delete-btn { background-color: #dc3545; color: white; }
          .delete-btn:hover { background-color: #c82333; }
          .images-btn { background-color: #17a2b8; color: white; }
          .images-btn:hover { background-color: #138496; }
          
          /* 模态框样式 */
          .modal-overlay { position: fixed; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0, 0, 0, 0.5); display: flex; justify-content: center; align-items: center; z-index: 1000; }
          .modal { background: white; padding: 20px; border-radius: 8px; width: 90%; max-width: 500px; max-height: 90vh; overflow-y: auto; }
          .modal h3 { margin-top: 0; color: #333; }
          .form-group { margin-bottom: 15px; }
          .form-group label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
          .form-group input, .form-group select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
          .modal-actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 20px; }
          .cancel-btn, .save-btn { padding: 8px 16px; border: none; border-radius: 4px; cursor: pointer; }
          .cancel-btn { background-color: #6c757d; color: white; }
          .cancel-btn:hover { background-color: #5a6268; }
          .save-btn { background-color: #007bff; color: white; }
          .save-btn:hover { background-color: #0056b3; }
          
          /* 图片预览模态框样式 */
          .preview-modal-overlay { position: fixed; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0, 0, 0, 0.8); display: flex; justify-content: center; align-items: center; z-index: 1000; }
          .preview-modal { background: white; border-radius: 8px; width: 90%; max-width: 800px; max-height: 90vh; display: flex; flex-direction: column; }
          .preview-header { display: flex; justify-content: space-between; align-items: center; padding: 15px 20px; border-bottom: 1px solid #eee; }
          .preview-header h3 { margin: 0; color: #333; }
          .close-preview-btn { background: none; border: none; font-size: 24px; cursor: pointer; color: #999; }
          .preview-content { display: flex; flex-direction: column; align-items: center; padding: 20px; overflow-y: auto; }
          .preview-content img { max-width: 100%; max-height: 70vh; object-fit: contain; margin-bottom: 20px; }
          .preview-info { width: 100%; text-align: left; }
          .preview-info p { margin: 5px 0; }
          .preview-actions { display: flex; justify-content: center; gap: 15px; padding: 15px; border-top: 1px solid #eee; }
          .back-btn { padding: 8px 16px; background: #6c757d; color: white; border: none; border-radius: 4px; cursor: pointer; }
          .back-btn:hover { background: #5a6268; }
          
          /* 系统信息区域样式 */
          .system-info-section { margin-top: 20px; padding-top: 20px; border-top: 1px solid #eee; }
          .system-info-section h4 { margin-top: 0; margin-bottom: 15px; color: #333; }
          .system-info-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(200px, 1fr)); gap: 15px; }
          .system-info-item { display: flex; flex-direction: column; }
          .system-info-item label { font-size: 12px; color: #666; margin-bottom: 3px; }
          .system-info-item input, .system-info-item select { padding: 6px; border: 1px solid #ddd; border-radius: 4px; background-color: #f9f9f9; }
          
          /* 图片库样式 */
          .user-images-section {
            margin-top: 30px;
          }
          
          .user-images-section h3 {
            margin-bottom: 15px;
            color: #333;
          }
          
          .loading-indicator, .no-images {
            text-align: center;
            padding: 20px;
            color: #666;
          }
          
          .images-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
            gap: 20px;
          }
          
          .image-card {
            border: 1px solid #ddd;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
          }
          
          .image-card img {
            width: 100%;
            height: 150px;
            object-fit: cover;
          }
          
          .no-image-placeholder {
            height: 150px;
            display: flex;
            align-items: center;
            justify-content: center;
            background-color: #f5f5f5;
            color: #999;
          }
          
          .image-info {
            padding: 10px;
          }
          
          .image-name {
            font-weight: bold;
            margin-bottom: 5px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
          }
          
          .image-type, .image-views, .image-downloads {
            font-size: 12px;
            color: #666;
            margin-bottom: 5px;
          }
          
          .image-actions {
            display: flex;
            gap: 10px;
            margin-top: 10px;
          }
          
          .view-btn, .download-btn, .delete-btn {
            flex: 1;
            padding: 5px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 12px;
          }
          
          .view-btn {
            background: #4f8cff;
            color: white;
          }
          
          .download-btn {
            background: #28a745;
            color: white;
          }
          
          .delete-btn {
            background: #dc3545;
            color: white;
          }
          
          .delete-btn:hover {
            background: #c82333;
          }
          
          @media (max-width: 768px) {
            .header-actions { flex-direction: column; align-items: stretch; }
            .header-left, .header-right { justify-content: center; }
            .user-table { font-size: 14px; }
            .user-table th, .user-table td { padding: 8px 10px; }
            .action-btn { padding: 4px 8px; font-size: 12px; }
            .modal { width: 95%; }
            .images-grid { grid-template-columns: repeat(auto-fill, minmax(150px, 1fr)); }
          }
        `}
      </style>
      <div className="header-actions">
        <div className="header-left">
          <h2>用户管理</h2>
        </div>
        <div className="header-right">
          <button className="add-btn" onClick={() => openModal()}>新增用户</button>
          <button 
              className={`filter-btn ${userFilter === 'all' ? 'active' : ''}`}
              onClick={() => filterUsers('all')}
          >
            全部用户
          </button>
          <button 
              className={`filter-btn ${userFilter === 'normal' ? 'active' : ''}`}
              onClick={() => filterUsers('normal')}
          >
            普通用户
          </button>
          <button 
              className={`filter-btn ${userFilter === 'admin' ? 'active' : ''}`}
              onClick={() => filterUsers('admin')}
          >
            管理员
          </button>
        </div>
      </div>

      {message.text && (
          <div className={`message ${message.type}`}>{message.text}</div>
      )}

      <table className="user-table">
        <thead>
        <tr>
          <th>ID</th>
          <th>用户名</th>
          <th>租户ID</th>
          <th>电话</th>
          <th>信息</th>
          <th>角色</th>
          <th>创建时间</th>
          <th>创建人</th>
          <th>最后更新时间</th>
          <th>最后更新人</th>
          <th>对象版本号</th>
          <th>操作</th>
        </tr>
        </thead>
        <tbody>
        {filteredUsers.length > 0 ? (
            filteredUsers.flatMap(user => [
                <tr key={user.id}>
                  <td>{user.id}</td>
                  <td>{user.userName}</td>
                  <td>{user.tenantId}</td>
                  <td>{user.phonenumber || '未设置'}</td>
                  <td>{user.info || '未设置'}</td>
                  <td>{user.role === 1 ? '管理员' : '普通用户'}</td>
                  <td>{user.creationDate || '未设置'}</td>
                  <td>{user.createdBy || '未设置'}</td>
                  <td>{user.lastUpdateDate || '未设置'}</td>
                  <td>{user.lastUpdatedBy || '未设置'}</td>
                  <td>{user.objectVersionNumber || '未设置'}</td>
                  <td>
                    <button className="action-btn edit-btn" onClick={() => openModal(user)}>
                      编辑
                    </button>
                    <button className="action-btn delete-btn" onClick={() => deleteUser(user.id)}>
                      删除
                    </button>
                    <button 
                        className="action-btn images-btn" 
                        onClick={() => toggleUserImages(user.id)}
                    >
                      {showImagesForUser === user.id ? '隐藏图片' : '查看图片'}
                    </button>
                  </td>
                </tr>,
                // 在用户行下方显示图片库
                showImagesForUser === user.id && userImages[user.id] && (
                  <tr key={`${user.id}-images`}>
                    <td colSpan="12">
                      <div className="user-images-section">
                        <h3>用户图片库</h3>
                        {userImages[user.id].length === 0 ? (
                          <p className="no-images">暂无图片</p>
                        ) : (
                          <div className="images-grid">
                            {userImages[user.id].map(image => (
                              <div className="image-card" key={image.id}>
                                {image.imageUrl ? (
                                  <img src={image.imageUrl} alt={image.imageName} />
                                ) : (
                                  <div className="no-image-placeholder">无图片</div>
                                )}
                                <div className="image-info">
                                  <div className="image-name" title={image.imageName}>{image.imageName || ''}</div>
                                  <div className="image-type">{image.imageType || ''}</div>
                                  <div className="image-views">查看次数: {image.view || 0}</div>
                                  <div className="image-downloads">下载次数: {image.downloadcount || 0}</div>
                                  <div className="image-actions">
                                    <button className="view-btn" onClick={() => openImagePreview(image, user.id)}>
                                      查看
                                    </button>
                                    {image.imageUrl && (
                                      <button className="download-btn" onClick={() => downloadImage(image.imageUrl, image.imageName, image.id, user.id)}>
                                        下载
                                      </button>
                                    )}
                                    <button className="delete-btn" onClick={() => deleteImage(image.id, user.id)}>
                                      删除
                                    </button>
                                  </div>
                                </div>
                              </div>
                            ))}
                          </div>
                        )}
                      </div>
                    </td>
                  </tr>
                )
            ])
        ) : (
            <tr>
              <td colSpan="12" style={{ textAlign: 'center' }}>暂无用户数据</td>
            </tr>
        )}
        </tbody>
      </table>

      {/* 新增/编辑用户模态框 */}
      {isModalOpen && (
          <div className="modal-overlay">
            <div className="modal">
              <h3>{currentUser ? '编辑用户' : '新增用户'}</h3>
              <div className="form-group">
                <label htmlFor="userName">用户名 *</label>
                <input
                    type="text"
                    id="userName"
                    name="userName"
                    value={formData.userName}
                    onChange={handleInputChange}
                    placeholder="请输入用户名"
                    required
                />
              </div>
              <div className="form-group">
                <label htmlFor="tenantId">租户ID *</label>
                <input
                    type="number"
                    id="tenantId"
                    name="tenantId"
                    value={formData.tenantId}
                    onChange={handleInputChange}
                    placeholder="请输入租户ID"
                    required
                />
              </div>
              {!currentUser && (
                  <div className="form-group">
                    <label htmlFor="userPassword">密码 *</label>
                    <input
                        type="password"
                        id="userPassword"
                        name="userPassword"
                        value={formData.userPassword}
                        onChange={handleInputChange}
                        placeholder="请输入密码"
                        required
                    />
                  </div>
              )}
              <div className="form-group">
                <label htmlFor="phonenumber">电话</label>
                <input
                    type="text"
                    id="phonenumber"
                    name="phonenumber"
                    value={formData.phonenumber}
                    onChange={handleInputChange}
                    placeholder="请输入电话号码"
                />
              </div>
              <div className="form-group">
                <label htmlFor="info">信息</label>
                <input
                    type="text"
                    id="info"
                    name="info"
                    value={formData.info}
                    onChange={handleInputChange}
                    placeholder="请输入用户信息"
                />
              </div>
              
              {/* 添加角色选择下拉框 */}
              <div className="form-group">
                <label htmlFor="role">角色</label>
                <select
                    id="role"
                    name="role"
                    value={formData.role}
                    onChange={handleInputChange}
                >
                  <option value={0}>普通用户</option>
                  <option value={1}>管理员</option>
                </select>
              </div>
              
              {/* 系统信息区域 */}
              <div className="system-info-section">
                <h4>系统信息</h4>
                <div className="system-info-grid">
                  <div className="system-info-item">
                    <label htmlFor="creationDate">创建时间</label>
                    <select
                        id="creationDate"
                        name="creationDate"
                        value={formData.creationDate}
                        onChange={handleInputChange}
                    >
                      <option value="2025-07-26 16:33:24">2025-07-26 16:33:24</option>
                      <option value="2025-07-25 18:35:08">2025-07-25 18:35:08</option>
                      <option value="2025-07-24 17:33:53">2025-07-24 17:33:53</option>
                    </select>
                  </div>
                  <div className="system-info-item">
                    <label htmlFor="createdBy">创建人</label>
                    <input
                        type="number"
                        id="createdBy"
                        name="createdBy"
                        value={formData.createdBy}
                        onChange={handleInputChange}
                        readOnly
                    />
                  </div>
                  <div className="system-info-item">
                    <label htmlFor="lastUpdateDate">最后更新时间</label>
                    <select
                        id="lastUpdateDate"
                        name="lastUpdateDate"
                        value={formData.lastUpdateDate}
                        onChange={handleInputChange}
                    >
                      <option value="2025-07-26 16:33:24">2025-07-26 16:33:24</option>
                      <option value="2025-07-25 18:36:58">2025-07-25 18:36:58</option>
                      <option value="2025-07-24 17:33:53">2025-07-24 17:33:53</option>
                    </select>
                  </div>
                  <div className="system-info-item">
                    <label htmlFor="lastUpdatedBy">最后更新人</label>
                    <input
                        type="number"
                        id="lastUpdatedBy"
                        name="lastUpdatedBy"
                        value={formData.lastUpdatedBy}
                        onChange={handleInputChange}
                        readOnly
                    />
                  </div>
                  <div className="system-info-item">
                    <label htmlFor="objectVersionNumber">对象版本号</label>
                    <input
                        type="number"
                        id="objectVersionNumber"
                        name="objectVersionNumber"
                        value={formData.objectVersionNumber}
                        onChange={handleInputChange}
                        readOnly
                    />
                  </div>
                </div>
              </div>

              <div className="modal-actions">
                <button className="cancel-btn" onClick={closeModal}>取消</button>
                <button className="save-btn" onClick={saveUser}>保存</button>
              </div>
            </div>
          </div>
      )}

      {/* 图片预览模态框 */}
      {isPreviewOpen && previewImage && (
          <div className="preview-modal-overlay">
            <div className="preview-modal">
              <div className="preview-header">
                <h3>{previewImage.imageName}</h3>
                <button className="close-preview-btn" onClick={closeImagePreview}>×</button>
              </div>
              <div className="preview-content">
                <img src={previewImage.imageUrl} alt={previewImage.imageName} />
                <div className="preview-info">
                  <p><strong>类型:</strong> {previewImage.imageType || '未设置'}</p>
                  <p><strong>描述:</strong> {previewImage.info || '无描述'}</p>
                  <p><strong>历史查看次数:</strong> {previewImage.view || 0}</p>
                  <p><strong>历史下载次数:</strong> {previewImage.downloadcount || 0}</p>
                </div>
              </div>
              <div className="preview-actions">
                <button className="back-btn" onClick={closeImagePreview}>返回</button>
                {previewImage.imageUrl && (
                    <button className="download-btn" onClick={() => downloadImage(previewImage.imageUrl, previewImage.imageName, previewImage.id, previewImage.userId)}>
                      下载
                    </button>
                )}
                <button className="delete-btn" onClick={() => deleteImage(previewImage.id, previewImage.userId)}>
                  删除
                </button>
              </div>
            </div>
          </div>
      )}
    </div>
  );
}