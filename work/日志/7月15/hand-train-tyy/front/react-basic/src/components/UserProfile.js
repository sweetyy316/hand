import React, { useState, useEffect } from 'react';
import './Login.css';
// 导入FruitForm组件
import FruitForm from '../FruitForm';

const UserProfile = ({ userData, onLogout }) => {
  // 图片上传相关状态 - 已更新为完整JSON结构
  const [formData, setFormData] = useState({
    imageName: '',
    imageType: 'JPEG',
    info: '',
    imageUrl: '',
    userId: userData?.id || '',
    tenantId: userData?.tenantId || '',
    objectVersionNumber: 1, // 默认版本号
    // 使用ISO标准日期格式，与用户管理功能保持一致
    creationDate: new Date().toISOString().slice(0, 19).replace('T', ' '),
    createdBy: userData?.id || '',
    lastUpdateDate: new Date().toISOString().slice(0, 19).replace('T', ' '),
    lastUpdatedBy: userData?.id || '',
    _token: '', // 使用固定token
    view: 0 // 添加view字段，默认值为0
  });
  const [isUploadModalOpen, setIsUploadModalOpen] = useState(false);
  const [isUploading, setIsUploading] = useState(false);
  const [uploadMessage, setUploadMessage] = useState({ text: '', type: '' });
  // 添加用户图片相关状态
  const [userImages, setUserImages] = useState([]);
  const [loadingImages, setLoadingImages] = useState(true);

  // 获取用户图片
  useEffect(() => {
    const fetchUserImages = async () => {
      try {
        const token = '04af12c2-a744-43bc-822f-e31e0c34a3fe'; // 使用固定token
        if (!token) return;

        const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s/${userData.id}/images`, {
          method: 'GET',
          headers: {
            'Authorization': `Bearer ${token}`,
            'Content-Type': 'application/json',
            'Accept': 'application/json'
          }
        });

        if (response.ok) {
          const images = await response.json();
          setUserImages(images);
        }
      } catch (err) {
        console.error('获取用户图片失败:', err);
      } finally {
        setLoadingImages(false);
      }
    };

    if (userData && userData.id) {
      fetchUserImages();
    }
  }, [userData]);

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

  // 处理表单输入变化
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  // 移除文件选择处理函数
  // const handleFileChange = (e) => {...}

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

      const token = '04af12c2-a744-43bc-822f-e31e0c34a3fe'; // 使用固定token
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
        tenantId: formData.tenantId,
        objectVersionNumber: formData.objectVersionNumber,
        creationDate: formData.creationDate,
        createdBy: formData.createdBy,
        lastUpdateDate: formData.lastUpdateDate,
        lastUpdatedBy: formData.lastUpdatedBy,
        view: formData.view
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
        
        // 重新获取用户图片列表
        const imagesResponse = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s/${userData.id}/images`, {
          method: 'GET',
          headers: {
            'Authorization': `Bearer ${token}`,
            'Content-Type': 'application/json',
            'Accept': 'application/json'
          }
        });
        
        if (imagesResponse.ok) {
          const images = await imagesResponse.json();
          setUserImages(images);
        }
        
        setTimeout(() => {
          setIsUploadModalOpen(false);
          setFormData(prev => ({
            ...prev,
            imageName: '',
            imageUrl: '',
            info: ''
          }));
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

  // 安全地格式化日期用于输入框显示
  const formatDateTimeForInput = (dateString) => {
    if (!dateString) return '';
    try {
      // 先尝试解析日期字符串
      const date = new Date(dateString);
      if (isNaN(date.getTime())) return ''; // 如果日期无效，返回空字符串

      // 转换为本地日期时间字符串并截取到分钟部分
      return date.toLocaleString('sv-SE').slice(0, 16); // 'sv-SE' locale gives YYYY-MM-DD HH:MM format
    } catch (e) {
      return '';
    }
  };

  // 增加图片查看次数
  const incrementViewCount = async (imageId) => {
    try {
      const token = '04af12c2-a744-43bc-822f-e31e0c34a3fe'; // 使用固定token
      if (!token) return;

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
          prevImages.map(img => 
            img.id === imageId ? { ...img, view: (img.view || 0) + 1 } : img
          )
        );
      }
    } catch (err) {
      console.error('增加图片查看次数失败:', err);
    }
  };

  // 下载图片
  const downloadImage = (imageUrl, imageName) => {
    const link = document.createElement('a');
    link.href = imageUrl;
    link.download = imageName;
    link.click();
  };

  return (
      <div className="profile-container">
        <div className="profile-header">
          <h2>用户信息</h2>
          <button className="logout-btn" onClick={onLogout}>退出登录</button>
          {/* 添加图片上传按钮 */}
          <button className="upload-btn" onClick={() => setIsUploadModalOpen(true)}>上传图片</button>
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

        {/* 用户图片库 */}
        <div className="photos-module">
          <div className="module-header">
            <h2>
              <span className="icon">🖼️</span>
              我的图片库
            </h2>
            <p>查看和管理您上传的图片</p>
          </div>
          <div className="module-content">
            {loadingImages ? (
              <div className="profile-loading">
                <div className="spinner"></div>
                <p>加载图片中...</p>
              </div>
            ) : userImages.length === 0 ? (
              <div className="no-images">
                <p>您还没有上传任何图片</p>
                <button className="upload-btn" onClick={() => setIsUploadModalOpen(true)}>
                  上传第一张图片
                </button>
              </div>
            ) : (
              <div className="photos-grid">
                {userImages.map(image => (
                  <div className="photo-item" key={image.id}>
                    {image.imageUrl ? (
                      <img 
                        src={image.imageUrl} 
                        alt={image.imageName} 
                        onClick={() => incrementViewCount(image.id)}
                      />
                    ) : (
                      <div className="no-image-placeholder">无图片</div>
                    )}
                    <div className="photo-overlay">
                      <div className="photo-actions">
                        <button 
                          className="view-btn" 
                          onClick={() => incrementViewCount(image.id)}
                        >
                          查看 ({image.view || 0})
                        </button>
                        {image.imageUrl && (
                          <button 
                            className="download-btn" 
                            onClick={() => downloadImage(image.imageUrl, image.imageName)}
                          >
                            下载
                          </button>
                        )}
                      </div>
                    </div>
                    <div className="photo-info">
                      <div className="photo-name" title={image.imageName}>
                        {image.imageName}
                      </div>
                      <div className="photo-type">
                        {image.imageType}
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </div>
        </div>

        {/* 根据用户角色条件显示水果选择表单 */}
        {/* 已移至侧边栏导航控制，故注释掉此段代码 */}
        {/* {userData.role === 1 && (
            <div className="fruit-form-container">
              <FruitForm />
            </div>
        )} */}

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
                  <label htmlFor="imageUrl">图片URL *</label>
                  <input
                      type="text"
                      id="imageUrl"
                      name="imageUrl"
                      value={formData.imageUrl}
                      onChange={handleInputChange}
                      placeholder="请输入图片URL"
                      required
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
                    <label htmlFor="objectVersionNumber">版本号</label>
                    <input
                        type="number"
                        id="objectVersionNumber"
                        name="objectVersionNumber"
                        value={formData.objectVersionNumber}
                        onChange={handleInputChange}
                        min="1"
                    />
                  </div>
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

                {/* 时间戳信息区域 - 只读 */}
                <div className="form-section">
                  <h4>时间信息</h4>
                  <div className="form-row">
                    <div className="form-group half-width">
                      <label htmlFor="creationDate">创建时间</label>
                      <input
                          type="datetime-local"
                          id="creationDate"
                          name="creationDate"
                          value={formatDateTimeForInput(formData.creationDate)}
                          onChange={handleInputChange}
                      />
                    </div>
                    <div className="form-group half-width">
                      <label htmlFor="lastUpdateDate">更新时间</label>
                      <input
                          type="datetime-local"
                          id="lastUpdateDate"
                          name="lastUpdateDate"
                          value={formatDateTimeForInput(formData.lastUpdateDate)}
                          onChange={handleInputChange}
                      />
                    </div>
                  </div>
                  <div className="form-row">
                    <div className="form-group half-width">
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
                    <div className="form-group half-width">
                      <label htmlFor="lastUpdatedBy">更新人</label>
                      <input
                          type="number"
                          id="lastUpdatedBy"
                          name="lastUpdatedBy"
                          value={formData.lastUpdatedBy}
                          onChange={handleInputChange}
                          readOnly
                      />
                    </div>
                  </div>
                </div>

                {/* 隐藏字段 - token信息 */}
                <input
                    type="hidden"
                    name="_token"
                    value={formData._token}
                />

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
                      onClick={handleUpload}
                      disabled={isUploading}
                  >
                    {isUploading ? '上传中...' : '上传'}
                  </button>
                </div>
              </div>
            </div>
        )}

        <style jsx>{`
        .upload-btn {
          margin-left: 10px;
          padding: 8px 16px;
          background: #4f8cff;
          color: white;
          border: none;
          border-radius: 4px;
          cursor: pointer;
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
        .no-images {
          text-align: center;
          padding: 40px 20px;
        }
        .no-images p {
          margin-bottom: 20px;
          color: #666;
        }
        .photo-actions {
          display: flex;
          gap: 8px;
          justify-content: center;
        }
        .photo-actions button {
          padding: 6px 12px;
          border: none;
          border-radius: 4px;
          cursor: pointer;
          font-size: 12px;
        }
        .view-btn {
          background: rgba(255, 255, 255, 0.9);
          color: #333;
        }
        .download-btn {
          background: rgba(79, 140, 255, 0.9);
          color: white;
        }
        .photo-info {
          padding: 8px;
          background: #f8f9fa;
        }
        .photo-name {
          font-weight: 500;
          font-size: 14px;
          white-space: nowrap;
          overflow: hidden;
          text-overflow: ellipsis;
        }
        .photo-type {
          font-size: 12px;
          color: #666;
          margin-top: 4px;
        }
        .no-image-placeholder {
          display: flex;
          align-items: center;
          justify-content: center;
          height: 100%;
          color: #999;
          font-size: 14px;
        }
      `}</style>
      </div>
  );
};

export default UserProfile;