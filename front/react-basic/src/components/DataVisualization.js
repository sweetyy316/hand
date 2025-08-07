import React, { useState, useEffect } from 'react';
import {
  BarChart,
  Bar,
  PieChart,
  Pie,
  Cell,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  Legend,
  ResponsiveContainer
} from 'recharts';
import './DataVisualization.css';

class Image49791 {
  constructor(id, userId, imageName, view, downloadcount) {
    this.id = id;
    this.userId = userId;
    this.imageName = imageName;
    this.view = view;
    this.downloadcount = downloadcount;
  }
}

const DataVisualization = () => {
  const [users, setUsers] = useState([]);
  const [images, setImages] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  // 获取所有用户
  const fetchUsers = async () => {
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        setError('未找到登录信息，请重新登录');
        return [];
      }

      const response = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s', {
        method: 'GET',
        headers: {
          'Authorization': `Bearer ${token}`
        }
      });

      if (response.ok) {
        const data = await response.json();
        // 更安全的数据处理
        if (data && Array.isArray(data.content)) {
          return data.content;
        } else if (Array.isArray(data)) {
          return data;
        } else {
          console.warn('用户数据格式不正确:', data);
          return [];
        }
      } else {
        // 添加状态码信息以便调试
        setError(`获取用户列表失败，状态码: ${response.status}`);
        return [];
      }
    } catch (err) {
      setError(`网络错误，无法获取用户列表: ${err.message}`);
      console.error('获取用户列表错误:', err);
      return [];
    }
  };

  // 获取所有图片数据
  const fetchAllImages = async () => {
    try {
      const token = localStorage.getItem('token');
      if (!token) {
        setError('未找到登录信息，请重新登录');
        return [];
      }

      // 这里需要一个能获取所有图片的API接口
      // 由于后端没有直接提供这样的接口，我们可以通过获取所有用户的图片来实现
      const usersData = await fetchUsers();
      setUsers(usersData);
      
      // 检查usersData是否有效
      if (!Array.isArray(usersData) || usersData.length === 0) {
        console.warn('用户数据为空或格式不正确');
        return [];
      }
      
      // 创建一个包含所有图片的数组
      let allImages = [];
      
      // 为每个用户获取图片
      for (const user of usersData) {
        // 确保user.id存在
        if (!user.id) {
          console.warn('用户缺少ID:', user);
          continue;
        }
        
        try {
          const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s?userId=${user.id}`, {
            method: 'GET',
            headers: {
              'Authorization': `Bearer ${token}`
            }
          });

          if (response.ok) {
            const imageData = await response.json();
            // 更安全的数据处理
            let images = [];
            if (imageData && Array.isArray(imageData.content)) {
              images = imageData.content;
            } else if (Array.isArray(imageData)) {
              images = imageData;
            } else {
              console.warn('图片数据格式不正确:', imageData);
              continue;
            }
            
            // 为每张图片添加用户ID信息
            const imagesWithUserId = images
              .filter(img => img && typeof img === 'object') // 过滤无效数据
              .map(img => ({
                ...img,
                userId: user.id
              }));
            
            allImages = [...allImages, ...imagesWithUserId];
          } else {
            console.warn(`获取用户${user.id}的图片失败，状态码: ${response.status}`);
          }
        } catch (err) {
          console.error(`获取用户${user.id}的图片时发生错误:`, err);
        }
      }
      
      return allImages;
    } catch (err) {
      setError(`网络错误，无法获取图片数据: ${err.message}`);
      console.error('获取图片数据错误:', err);
      return [];
    }
  };

  // 获取数据
  const fetchData = async () => {
    try {
      setLoading(true);
      setError('');
      
      // 获取所有图片数据
      const imagesData = await fetchAllImages();
      setImages(imagesData);
    } catch (err) {
      setError(`获取数据失败: ${err.message}`);
      console.error('获取数据错误:', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  // 计算统计数据
  const calculateStats = () => {
    // 总用户数
    const totalUsers = Array.isArray(users) ? users.length : 0;
    
    // 总图片数
    const totalImages = Array.isArray(images) ? images.length : 0;
    
    // 为柱状图准备数据（每个用户的查看次数）
    const viewCountData = Array.isArray(users) ? users.map(user => {
      // 确保user对象有效
      if (!user || !user.id) {
        return { name: '未知用户', views: 0 };
      }
      
      // 筛选出该用户的图片
      const userImages = Array.isArray(images) ? 
        images.filter(img => img && img.userId === user.id) : [];
      
      // 计算该用户所有图片的查看次数总和
      const totalViews = userImages.reduce((sum, image) => {
        // 确保image.view是有效数字
        const viewCount = parseInt(image.view, 10);
        return sum + (isNaN(viewCount) ? 0 : viewCount);
      }, 0);
      
      return {
        name: user.userName || `用户-${user.id}`,
        views: totalViews
      };
    }) : [];
    
    // 为饼状图准备数据（每张图片的下载次数）
    const downloadData = [];
    if (Array.isArray(images)) {
      images.forEach(image => {
        // 确保image对象有效
        if (!image) return;
        
        // 确保image.downloadcount是有效数字
        const downloadCount = parseInt(image.downloadcount, 10);
        if (downloadCount && downloadCount > 0) {
          downloadData.push({
            name: image.imageName || `图片-${image.id || '未知'}`,
            value: downloadCount
          });
        }
      });
    }
    
    return {
      totalUsers,
      totalImages,
      viewCountData,
      downloadData
    };
  };

  const stats = calculateStats();
  
  // 颜色配置
  const COLORS = ['#0088FE', '#00C49F', '#FFBB28', '#FF8042', '#8884D8'];

  if (loading) {
    return <div className="data-viz-loading">加载数据中...</div>;
  }

  if (error) {
    return <div className="data-viz-error">错误: {error}</div>;
  }

  return (
    <div className="data-visualization-container">
      <h2>数据监控面板</h2>
      
      {/* 统计摘要 */}
      <div className="stats-summary">
        <div className="stat-card">
          <h3>总用户数</h3>
          <p className="stat-value">{stats.totalUsers}</p>
        </div>
        <div className="stat-card">
          <h3>总上传图片数</h3>
          <p className="stat-value">{stats.totalImages}</p>
        </div>
      </div>
      
      {/* 图表区域 */}
      <div className="charts-container">
        {/* 用户查看次数柱状图 */}
        <div className="chart-card">
          <h3>用户图片查看次数</h3>
          {stats.viewCountData.length > 0 ? (
            <ResponsiveContainer width="100%" height={300}>
              <BarChart
                data={stats.viewCountData}
                margin={{ top: 20, right: 30, left: 20, bottom: 60 }}
              >
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis 
                  dataKey="name" 
                  angle={-45} 
                  textAnchor="end" 
                  height={60}
                />
                <YAxis />
                <Tooltip />
                <Legend />
                <Bar dataKey="views" fill="#8884d8" name="查看次数" />
              </BarChart>
            </ResponsiveContainer>
          ) : (
            <div className="no-data">暂无查看数据</div>
          )}
        </div>
        
        {/* 图片下载次数饼状图 */}
        <div className="chart-card">
          <h3>图片下载次数分布</h3>
          {stats.downloadData.length > 0 ? (
            <ResponsiveContainer width="100%" height={300}>
              <PieChart>
                <Pie
                  data={stats.downloadData}
                  cx="50%"
                  cy="50%"
                  labelLine={true}
                  label={({ name, percent }) => `${name}: ${(percent * 100).toFixed(0)}%`}
                  outerRadius={80}
                  fill="#8884d8"
                  dataKey="value"
                >
                  {stats.downloadData.map((entry, index) => (
                    <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                  ))}
                </Pie>
                <Tooltip />
                <Legend />
              </PieChart>
            </ResponsiveContainer>
          ) : (
            <div className="no-data">暂无下载数据</div>
          )}
        </div>
      </div>
    </div>
  );
};

export default DataVisualization;