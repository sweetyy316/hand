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
        return Array.isArray(data.content) ? data.content : data.content || [];
      } else {
        setError('获取用户列表失败');
        return [];
      }
    } catch (err) {
      setError('网络错误，无法获取用户列表');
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
      
      // 创建一个包含所有图片的数组
      let allImages = [];
      
      // 为每个用户获取图片
      for (const user of usersData) {
        const response = await fetch(`http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s?userId=${user.id}`, {
          method: 'GET',
          headers: {
            'Authorization': `Bearer ${token}`
          }
        });

        if (response.ok) {
          const imageData = await response.json();
          // 如果返回的是分页数据，需要处理content字段
          const images = Array.isArray(imageData.content) ? imageData.content : 
                         Array.isArray(imageData) ? imageData : [];
          
          // 为每张图片添加用户ID信息
          const imagesWithUserId = images.map(img => ({
            ...img,
            userId: user.id
          }));
          
          allImages = [...allImages, ...imagesWithUserId];
        }
      }
      
      return allImages;
    } catch (err) {
      setError('网络错误，无法获取图片数据');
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
      setError('获取数据失败');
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
    const totalUsers = users.length;
    
    // 总图片数
    const totalImages = images.length;
    
    // 为柱状图准备数据（每个用户的查看次数）
    const viewCountData = users.map(user => {
      // 筛选出该用户的图片
      const userImages = images.filter(img => img.userId === user.id);
      // 计算该用户所有图片的查看次数总和
      const totalViews = userImages.reduce((sum, image) => sum + (image.view || 0), 0);
      return {
        name: user.userName,
        views: totalViews
      };
    });
    
    // 为饼状图准备数据（每张图片的下载次数）
    const downloadData = [];
    images.forEach(image => {
      if (image.downloadcount && image.downloadcount > 0) {
        downloadData.push({
          name: image.imageName || `图片-${image.id}`,
          value: image.downloadcount
        });
      }
    });
    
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