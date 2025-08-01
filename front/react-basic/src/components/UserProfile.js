import React, { useState, useEffect } from 'react';
import './Login.css';

const UserProfile = ({ userData, onLogout, onUserDataUpdate }) => {
  // 图片上传相关状态 - 已更新为完整JSON结构
  const [formData, setFormData] = useState({
    imageName: '',
    imageType: 'JPEG',
    info: '',
    imageUrl: '',
    userId: userData?.id || '',
    tenantId: userData?.tenantId || '',
  });
  const [selectedFile, setSelectedFile] = useState(null); // 新增状态管理选择的文件
  const [isUploadModalOpen, setIsUploadModalOpen] = useState(false);
  const [isUploading, setIsUploading] = useState(false);
  const [uploadMessage, setUploadMessage] = useState({ text: '', type: '' });
  
  // 添加图片相关状态
  const [userImages, setUserImages] = useState([]);
  const [isLoadingImages, setIsLoadingImages] = useState(true);
  
  // 添加图片预览相关状态
  const [previewImage, setPreviewImage] = useState(null);
  const [isPreviewOpen, setIsPreviewOpen] = useState(false);
  const token = localStorage.getItem('token'); 

  // 语言切换函数
  const switchLanguage = async (language) => {
    try {
      const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s/language/${language}/${userData.id}`, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        }
      });

      if (response.ok) {
        const result = await response.json();
        console.log('语言切换成功:', result);
        // 更新用户数据
        // 调用父组件传递的更新函数来更新用户数据
        if (onUserDataUpdate) {
          onUserDataUpdate(result);
        }
      } else {
        console.error('语言切换失败');
      }
    } catch (error) {
      console.error('语言切换错误:', error);
    }
  };

  // 格式化日期时间显示
  const formatDate = (dateString) => {
    if (!dateString) return '未设置';
    return new Date(dateString).toLocaleString('zh-CN', {
      year: 'numeric',
      month: '2-digit',
      day: '2-digit',
      hour: '2-digit',
      minute: '2-digit',
      second: '2-digit'
    });
  };

  // 发送站内消息通知
  const sendNotification = async (option, imagename) => {
    try {
      const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s/sendEmail', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: new URLSearchParams({
          option: option,
          role: userData?.role || 0,
          username: userData?.userName || '',
          imagename: imagename
        })
      });

      if (!response.ok) {
        console.error('发送通知失败:', await response.text());
      }
    } catch (err) {
      console.error('发送通知错误:', err);
    }
  };

  // 处理表单输入变化
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  // 处理文件选择
  const handleFileChange = (e) => {
    const file = e.target.files[0];
    if (file) {
      setSelectedFile(file);
      // 自动填充图片名称（去除扩展名）
      const fileNameWithoutExt = file.name.replace(/\.[^/.]+$/, "");
      setFormData(prev => ({ ...prev, imageName: fileNameWithoutExt }));
    }
  };

  // 处理图片上传 - 已移除文件上传相关逻辑
  const handleUpload = async () => {
    // 验证逻辑更新 - 仅检查URL和必填字段
    if (!formData.imageUrl.trim()) {
      setUploadMessage({ text: '请输入图片URL', type: 'error' });
      return;
    }

    if (!formData.imageName.trim()) {
      setUploadMessage({ text: '请输入图片名称', type: 'error' });
      return;
    }

    try {
      setIsUploading(true);
      setUploadMessage({ text: '', type: '' });

      const token = localStorage.getItem('token'); // 使用localStorage中的token
      if (!token) {
        setUploadMessage({ text: '未找到登录信息，请重新登录', type: 'error' });
        return;
      }

      // 修改为JSON格式提交数据
      const requestData = {
        imageUrl: formData.imageUrl,
        imageName: formData.imageName,
        imageType: formData.imageType,
        info: formData.info,
        userId: formData.userId,
        tenantId: formData.tenantId
      };

      const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s', {
        method: 'POST',
        headers: {
          'Authorization': `Bearer ${token}`, // 统一使用大写Bearer
          'Content-Type': 'application/json',
          'Accept': 'application/json'
        },
        body: JSON.stringify([requestData]) // 将单个对象包装为数组
      });

      if (response.ok) {
        const result = await response.json();
        setUploadMessage({ text: '图片上传成功', type: 'success' });
        
        // 发送上传成功通知
        await sendNotification('upload', formData.imageName);
        
        setTimeout(() => {
          setIsUploadModalOpen(false);
          setFormData(prev => ({
            ...prev,
            imageName: '',
            imageUrl: '',
            info: ''
          }));
          setSelectedFile(null); // 清除选择的文件
          // 上传成功后重新获取图片列表
          fetchUserImages();
        }, 1500);
      } else {
        const errorData = await response.json().catch(() => null);
        setUploadMessage({
          text: errorData?.message || '图片上传失败',
          type: 'error'
        });
      }
    } catch (err) {
      setUploadMessage({ text: '网络错误，无法连接服务器', type: 'error' });
      console.error('图片上传错误:', err);
    } finally {
      setIsUploading(false);
    }
  };

  // 处理文件上传
  const handleFileUpload = async () => {
    // 验证文件是否选择
    if (!selectedFile) {
      setUploadMessage({ text: '请选择要上传的文件', type: 'error' });
      return;
    }

    // 验证文件类型
    const allowedTypes = ['image/jpeg', 'image/png', 'image/gif'];
    if (!allowedTypes.includes(selectedFile.type)) {
      setUploadMessage({ text: '只允许上传JPEG、PNG、GIF格式的图片', type: 'error' });
      return;
    }

    // 验证文件大小（限制为5MB）
    if (selectedFile.size > 5 * 1024 * 1024) {
      setUploadMessage({ text: '文件大小不能超过5MB', type: 'error' });
      return;
    }

    // 验证图片名称
    if (!formData.imageName.trim()) {
      setUploadMessage({ text: '请输入图片名称', type: 'error' });
      return;
    }

    try {
      setIsUploading(true);
      setUploadMessage({ text: '', type: '' });

      const token = localStorage.getItem('token');
      if (!token) {
        setUploadMessage({ text: '未找到登录信息，请重新登录', type: 'error' });
        return;
      }

      // 创建FormData对象
      const formDataObj = new FormData();
      formDataObj.append('file', selectedFile);
      formDataObj.append('userId', formData.userId);
      formDataObj.append('fileName', formData.imageName);
      formDataObj.append('info', formData.info);

      // 发送文件上传请求
      const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/hanDeUpload', {
        method: 'POST',
        headers: {
          'Authorization': `Bearer ${token}`
        },
        body: formDataObj
      });

      if (response.ok) {
        const result = await response.json();
        setUploadMessage({ text: '图片上传成功', type: 'success' });
        
        // 发送上传成功通知
        await sendNotification('upload', formData.imageName);
        
        setTimeout(() => {
          setIsUploadModalOpen(false);
          setFormData(prev => ({
            ...prev,
            imageName: '',
            imageUrl: '',
            info: ''
          }));
          setSelectedFile(null); // 清除选择的文件
          // 上传成功后重新获取图片列表
          fetchUserImages();
        }, 1500);
      } else {
        const errorData = await response.json().catch(() => null);
        setUploadMessage({
          text: errorData?.message || '图片上传失败',
          type: 'error'
        });
      }
    } catch (err) {
      setUploadMessage({ text: '网络错误，无法连接服务器', type: 'error' });
      console.error('图片上传错误:', err);
    } finally {
      setIsUploading(false);
    }
  };

  // 获取用户图片列表
  const fetchUserImages = async () => {
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        console.error('未找到登录信息，请重新登录');
        return;
      }
  
      const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s/${userData.id}/images`, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        }
      });
  
      if (response.ok) {
        const images = await response.json();
        console.log('从API获取的图片数据:', images); // 添加这行
        setUserImages(images);
      } else {
        console.error('获取用户图片失败');
      }
    } catch (err) {
      console.error('获取图片错误:', err);
    } finally {
      setIsLoadingImages(false);
    }
  };

  // 删除图片
  const deleteImage = async (imageId) => {
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        console.error('未找到登录信息，请重新登录');
        return;
      }

      // 构造要删除的图片对象
      const imageToDelete = userImages.find(image => image.id === imageId);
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
        setUserImages(prevImages => prevImages.filter(image => image.id !== imageId));
        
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

  // 增加图片查看次数
  const incrementViewCount = async (imageId) => {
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
        setUserImages(prevImages => 
          prevImages.map(image => 
            image.id === imageId 
              ? { ...image, view: (image.view || 0) + 1 } 
              : image
          )
        );
      } else {
        console.error('增加图片查看次数失败');
      }
    } catch (err) {
      console.error('增加图片查看次数错误:', err);
    }
  };

  // 增加图片下载次数
  const incrementDownloadCount = async (imageId) => {
    try {
      // 注意：这个接口是公开的，不需要传递Authorization头
      const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/${imageId}/download`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        }
      });

      if (response.ok) {
        //查看获取的image数据
        console.log("图片数据",response.data);
        // 更新本地状态中的下载次数
        setUserImages(prevImages => 
          prevImages.map(image => 
            image.id === imageId 
              ? { ...image, downloadcount: (image.downloadcount || 0) + 1 } 
              : image
          )
        );
      } else {
        console.error('增加图片下载次数失败');
      }
    } catch (err) {
      console.error('增加图片下载次数错误:', err);
    }
  };

  // 下载图片
  const downloadImage = async (imageUrl, imageName, imageId) => {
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
      
      // 如果是管理员角色，发送下载通知
      if (userData && userData.role === 1) {
        await sendNotification('download', imageName);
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
      await incrementDownloadCount(imageId);
    } catch (error) {
      console.error('图片下载失败:', error);
      // 可以在这里添加错误提示
    }
  };

  // 打开图片预览
  const openImagePreview = async (image) => {
    // 先增加查看次数
    await incrementViewCount(image.id);
    
    // 如果是管理员角色，发送查看通知
    if (userData && userData.role === 1) {
      await sendNotification('view', image.imageName);
    }
    
    // 调用后端水印接口处理图片
    try {
      const imageUrl = getImageSrc(image);
      if (imageUrl) {
        const watermarkResponse = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/watermark', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
          },
          body: `imageurl=${encodeURIComponent(imageUrl)}`
        });
        
        if (watermarkResponse.ok) {
          // 将返回的图片数据转换为 Blob
          const blob = await watermarkResponse.blob();
          // 创建对象 URL
          const watermarkedImageUrl = URL.createObjectURL(blob);
          
          // 设置预览图片并打开预览模态框
          setPreviewImage({
            ...image,
            watermarkedImageUrl: watermarkedImageUrl
          });
          setIsPreviewOpen(true);
          return;
        }
      }
    } catch (error) {
      console.error('水印处理失败:', error);
    }
    
    // 如果水印处理失败，使用原始图片
    setPreviewImage(image);
    setIsPreviewOpen(true);
  };

  // 关闭图片预览
  const closeImagePreview = () => {
    setIsPreviewOpen(false);
    setPreviewImage(null);
  };

  // 根据filepath和imageUrl决定图片src
  const getImageSrc = (image) => {
    // 如果imageUrl存在且以http开头，则优先使用imageUrl
    if (image.imageUrl && image.imageUrl.startsWith('http')) {
      return image.imageUrl;
    }
    // 如果filepath存在且不为空，则使用filepath
    if (image.filepath) {
      // 使用后端接口获取图片
      return `http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/${image.userId}/${encodeURIComponent(image.filepath.split('\\').pop())}`;
    }
    // 否则使用imageUrl
    return image.imageUrl;
  };

  // 在组件挂载时获取用户图片
  useEffect(() => {
    if (userData && userData.id) {
      fetchUserImages();
    }
  }, [userData]);

  return (
      <div className="profile-container">
        <div className="profile-header">
          <h2>用户信息</h2>
          <div className="header-actions">
            <button className="upload-btn" onClick={() => setIsUploadModalOpen(true)}>
              <svg width="16" height="16" viewBox="0 0 16 16" fill="none" xmlns="http://www.w3.org/2000/svg" style={{marginRight: '5px'}}>
                <path d="M8 1C6.34315 1 5 2.34315 5 4C5 5.65685 6.34315 7 8 7C9.65685 7 11 5.65685 11 4C11 2.34315 9.65685 1 8 1ZM3 12C3 9.23858 5.23858 7 8 7C10.7614 7 13 9.23858 13 12C13 13.1046 12.1046 14 11 14H5C3.89543 14 3 13.1046 3 12Z" fill="currentColor"/>
              </svg>
              上传图片
            </button>
            <button className="upload-btn" onClick={() => switchLanguage('zh_CN')}>
              中文
            </button>
            <button className="upload-btn" onClick={() => switchLanguage('en_US')}>
              English
            </button>
            <button className="logout-btn" onClick={onLogout}>
              <svg width="16" height="16" viewBox="0 0 16 16" fill="none" xmlns="http://www.w3.org/2000/svg" style={{marginRight: '5px'}}>
                <path d="M5 3.5L2.5 6L5 8.5" stroke="currentColor" strokeWidth="1.5" strokeLinecap="round" strokeLinejoin="round"/>
                <path d="M13.5 6H2.5" stroke="currentColor" strokeWidth="1.5" strokeLinecap="round"/>
                <path d="M10.5 10.5V12.5C10.5 12.7761 10.2761 13 10 13H3.5C3.22386 13 3 12.7761 3 12.5V3.5C3 3.22386 3.22386 3 3.5 3H10C10.2761 3 10.5 3.22386 10.5 3.5V5.5" stroke="currentColor" strokeWidth="1.5" strokeLinecap="round"/>
              </svg>
              退出登录
            </button>
          </div>
        </div>

        <div className="profile-card">
          <table className="user-info-table">
            <tbody>
            <tr className="table-row">
              <td className="table-label">用户ID:</td>
              <td className="table-value">{userData.id}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">用户名:</td>
              <td className="table-value">{userData.userName}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">用户信息:</td>
              <td className="table-value">{userData.info || '未设置'}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">租户ID:</td>
              <td className="table-value">{userData.tenantId}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">用户电话:</td>
              <td className="table-value">{userData.phonenumber || '未设置'}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">用户角色:</td>
              <td className="table-value">{userData.role === 1 ? '超级管理员' : '普通用户'}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">创建时间:</td>
              <td className="table-value">{formatDate(userData.creationDate)}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">创建人:</td>
              <td className="table-value">{userData.createdBy}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">最后更新时间:</td>
              <td className="table-value">{formatDate(userData.lastUpdateDate)}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">最后更新人:</td>
              <td className="table-value">{userData.lastUpdatedBy}</td>
            </tr>
            <tr className="table-row">
              <td className="table-label">对象版本号:</td>
              <td className="table-value">{userData.objectVersionNumber}</td>
            </tr>
            </tbody>
          </table>
        </div>

        {/* 用户图片库展示区域 */}
        <div className="user-images-section">
          <h3>我的图片库</h3>
          {isLoadingImages ? (
            <div className="loading-indicator">加载图片中...</div>
          ) : userImages.length === 0 ? (
            <p className="no-images">暂无图片</p>
          ) : (
            <div className="images-grid">
              {userImages.length>0 && userImages.map(image => (
                <div className="image-card" key={image.id}>
                  {getImageSrc(image) ? (
                    <img src={getImageSrc(image)} alt={image.imageName} />
                  ) : (
                    <div className="no-image-placeholder">无图片</div>
                  )}
                  <div className="image-info">
                    <div className="image-name" title={image.imageName}>{image.imageName || ''}</div>
                    <div className="image-type">{image.imageType || ''}</div>
                    <div className="image-views">查看次数: {image.view || 0}</div>
                    <div className="image-downloads">下载次数: {image.downloadcount || 0}</div>
                    <div className="image-actions">
                      <button className="view-btn" onClick={() => openImagePreview(image)}>
                        查看
                      </button>
                      {(image.imageUrl || image.filepath) && (
                        <button className="download-btn" onClick={() => downloadImage(image.imageUrl, image.imageName, image.id)}>
                          下载
                        </button>
                      )}
                      <button className="delete-btn" onClick={() => deleteImage(image.id)}>
                        删除
                      </button>
                    </div>
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>

        {/* 图片预览模态框 */}
        {isPreviewOpen && previewImage && (
          <div className="preview-modal-overlay">
            <div className="preview-modal">
              <div className="preview-header">
                <h3>{previewImage.imageName}</h3>
                <button className="close-preview-btn" onClick={closeImagePreview}>×</button>
              </div>
              <div className="preview-content">
                <img src={previewImage.watermarkedImageUrl || getImageSrc(previewImage)} alt={previewImage.imageName} />
                <div className="preview-info">
                  <p><strong>类型:</strong> {previewImage.imageType || '未设置'}</p>
                  <p><strong>描述:</strong> {previewImage.info || '无描述'}</p>
                  <p><strong>历史查看次数:</strong> {previewImage.view || 0}</p>
                  <p><strong>历史下载次数:</strong> {previewImage.downloadcount || 0}</p>
                </div>
              </div>
              <div className="preview-actions">
                <button className="back-btn" onClick={closeImagePreview}>返回</button>
                {(previewImage.imageUrl || previewImage.filepath) && (
                  <button className="download-btn" onClick={() => downloadImage(previewImage.imageUrl, previewImage.imageName, previewImage.id)}>
                    下载
                  </button>
                )}
                <button className="delete-btn" onClick={() => deleteImage(previewImage.id)}>
                  删除
                </button>
              </div>
            </div>
          </div>
        )}

        {/* 图片上传模态框 - 已更新为完整JSON结构表单 */}
        {isUploadModalOpen && (
            <div className="modal-overlay">
              <div className="modal">
                <h3>上传用户图片</h3>
                {uploadMessage.text && (
                    <div className={`message ${uploadMessage.type}`}>{uploadMessage.text}</div>
                )}
                {/* 基础信息区域 */}
                <div className="form-group">
                  <label htmlFor="imageName">图片名称 *</label>
                  <input
                      type="text"
                      id="imageName"
                      name="imageName"
                      value={formData.imageName}
                      onChange={handleInputChange}
                      placeholder="请输入图片名称"
                      required
                  />
                </div>
                <div className="form-group">
                  <label htmlFor="file">选择图片文件</label>
                  <input
                      type="file"
                      id="file"
                      accept="image/jpeg,image/png,image/gif"
                      onChange={handleFileChange}
                  />
                  {selectedFile && (
                    <div className="file-name">已选择: {selectedFile.name}</div>
                  )}
                </div>
                <div className="form-group">
                  <label htmlFor="imageUrl">图片URL</label>
                  <input
                      type="text"
                      id="imageUrl"
                      name="imageUrl"
                      value={formData.imageUrl}
                      onChange={handleInputChange}
                      placeholder="请输入图片URL（可选，如果选择文件上传则无需填写）"
                  />
                </div>
                <div className="form-group">
                  <label htmlFor="imageType">图片类型 *</label>
                  <select
                      id="imageType"
                      name="imageType"
                      value={formData.imageType}
                      onChange={handleInputChange}
                      required
                  >
                    <option value="JPEG">JPEG</option>
                    <option value="PNG">PNG</option>
                    <option value="GIF">GIF</option>
                    <option value="BMP">BMP</option>
                  </select>
                </div>
                <div className="form-group">
                  <label htmlFor="info">图片描述</label>
                  <textarea
                      id="info"
                      name="info"
                      value={formData.info}
                      onChange={handleInputChange}
                      placeholder="请输入图片描述信息"
                      rows="3"
                  ></textarea>
                </div>

                {/* 系统信息区域 - 部分字段设为只读 */}
                <div className="form-section">
                  <h4>系统信息</h4>
                  <div className="form-group">
                    <label htmlFor="tenantId">租户ID</label>
                    <input
                        type="number"
                        id="tenantId"
                        name="tenantId"
                        value={formData.tenantId}
                        onChange={handleInputChange}
                        readOnly
                    />
                  </div>
                  <div className="form-group">
                    <label htmlFor="userId">用户ID</label>
                    <input
                        type="number"
                        id="userId"
                        name="userId"
                        value={formData.userId}
                        onChange={handleInputChange}
                        readOnly
                    />
                  </div>
                </div>

                <div className="modal-actions">
                  <button
                      className="modal-btn cancel-btn"
                      onClick={() => setIsUploadModalOpen(false)}
                      disabled={isUploading}
                  >
                    取消
                  </button>
                  <button
                      className="modal-btn save-btn"
                      onClick={selectedFile ? handleFileUpload : handleUpload}
                      disabled={isUploading}
                  >
                    {isUploading ? '上传中...' : '上传'}
                  </button>
                </div>
              </div>
            </div>
        )}

        <style jsx>{`
        .profile-header {
          display: flex;
          justify-content: space-between;
          align-items: center;
          margin-bottom: 20px;
          padding: 15px 0;
          border-bottom: 1px solid #eee;
        }
        
        .header-actions {
          display: flex;
          gap: 10px;
        }
        
        .upload-btn, .logout-btn {
          display: flex;
          align-items: center;
          padding: 8px 16px;
          border-radius: 4px;
          cursor: pointer;
          font-weight: 500;
          transition: all 0.3s ease;
          border: none;
        }
        
        .upload-btn {
          background: #4f8cff;
          color: white;
        }
        
        .upload-btn:hover {
          background: #3a75e0;
          box-shadow: 0 2px 8px rgba(79, 140, 255, 0.3);
        }
        
        .logout-btn {
          background: #f5f5f5;
          color: #666;
        }
        
        .logout-btn:hover {
          background: #e0e0e0;
          box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }
        
        .modal-overlay {
          position: fixed;
          top: 0;
          left: 0;
          right: 0;
          bottom: 0;
          background: rgba(0,0,0,0.5);
          display: flex;
          align-items: center;
          justify-content: center;
        }
        .modal {
          background: white;
          padding: 20px;
          border-radius: 8px;
          width: 500px;
          max-width: 90%;
          /* 添加滚动相关样式 */
          max-height: 80vh; /* 设置最大高度为视口高度的80% */
          overflow-y: auto; /* 垂直方向溢出时显示滚动条 */
          overflow-x: hidden; /* 隐藏水平滚动条 */
        }
        .form-group {
          margin-bottom: 15px;
        }
        .form-group label {
          display: block;
          margin-bottom: 5px;
          color: #666;
        }
        .form-group input,
        .form-group select,
        .form-group textarea {
          width: 100%;
          padding: 8px;
          border: 1px solid #ddd;
          border-radius: 4px;
        }
        .modal-actions {
          display: flex;
          justify-content: flex-end;
          gap: 10px;
          margin-top: 20px;
        }
        .modal-btn {
          padding: 8px 16px;
          border: none;
          border-radius: 4px;
          cursor: pointer;
        }
        .save-btn {
          background: #4f8cff;
          color: white;
        }
        .cancel-btn {
          background: #ccc;
          color: #333;
        }
        .message {
          padding: 10px;
          margin: 15px 0;
          border-radius: 4px;
          text-align: center;
        }
        .success {
          background-color: #dff0d8;
          color: #3c763d;
        }
        .error {
          background-color: #f2dede;
          color: #a94442;
        }
        .file-name {
          margin-top: 5px;
          font-size: 12px;
          color: #666;
        }
        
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
        
        /* 图片预览模态框样式 */
        .preview-modal-overlay {
          position: fixed;
          top: 0;
          left: 0;
          right: 0;
          bottom: 0;
          background: rgba(0,0,0,0.8);
          display: flex;
          align-items: center;
          justify-content: center;
          z-index: 1000;
        }
        
        .preview-modal {
          background: white;
          border-radius: 8px;
          max-width: 90%;
          max-height: 90%;
          display: flex;
          flex-direction: column;
        }
        
        .preview-header {
          display: flex;
          justify-content: space-between;
          align-items: center;
          padding: 15px;
          border-bottom: 1px solid #eee;
        }
        
        .preview-header h3 {
          margin: 0;
          color: #333;
        }
        
        .close-preview-btn {
          background: none;
          border: none;
          font-size: 24px;
          cursor: pointer;
          color: #999;
        }
        
        .preview-content {
          display: flex;
          flex-direction: column;
          align-items: center;
          padding: 20px;
          overflow-y: auto;
        }
        
        .preview-content img {
          max-width: 100%;
          max-height: 70vh;
          object-fit: contain;
          margin-bottom: 20px;
        }
        
        .preview-info {
          width: 100%;
          text-align: left;
        }
        
        .preview-actions {
          display: flex;
          justify-content: flex-end;
          gap: 10px;
          padding: 15px;
          border-top: 1px solid #eee;
        }
        
        .preview-actions button {
          padding: 8px 16px;
          border: none;
          border-radius: 4px;
          cursor: pointer;
        }
        
        .back-btn {
          background: #ccc;
          color: #333;
        }
        
        .preview-actions .download-btn {
          background: #28a745;
          color: white;
        }
        
        .preview-actions .delete-btn {
          background: #dc3545;
          color: white;
        }
        
        .form-section {
          margin-top: 20px;
          padding-top: 15px;
          border-top: 1px solid #eee;
        }
        
        .form-section h4 {
          margin-bottom: 10px;
          color: #333;
        }
        
        /* 表格样式 */
        .user-info-table {
          width: 100%;
          border-collapse: collapse;
        }
        
        .table-row {
          border-bottom: 1px solid #eee;
        }
        
        .table-label {
          padding: 12px 15px;
          font-weight: bold;
          color: #666;
          width: 30%;
        }
        
        .table-value {
          padding: 12px 15px;
          color: #333;
        }
        
        /* 响应式设计 */
        @media (max-width: 768px) {
          .profile-header {
            flex-direction: column;
            align-items: flex-start;
          }
          
          .header-actions {
            margin-top: 15px;
            width: 100%;
            justify-content: flex-end;
          }
          
          .images-grid {
            grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
          }
          
          .table-label, .table-value {
            display: block;
            width: 100%;
          }
          
          .table-row {
            display: block;
            margin-bottom: 10px;
            border-bottom: 1px solid #eee;
            padding-bottom: 10px;
          }
        }
        `}</style>
      </div>
  );
};

export default UserProfile;