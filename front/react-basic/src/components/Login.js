import React, { useState, useEffect } from 'react';
import './Login.css';

const Login = ({ onLogin, onSwitchToRegister }) => { // 添加 onSwitchToRegister 属性
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [loginFailed, setLoginFailed] = useState(false);
  // 验证码相关状态
  const [captchaNum1, setCaptchaNum1] = useState(0);
  const [captchaNum2, setCaptchaNum2] = useState(0);
  const [captchaOperator, setCaptchaOperator] = useState('+');
  const [userCaptchaAnswer, setUserCaptchaAnswer] = useState('');

  // 初始化验证码
  useEffect(() => {
    generateCaptcha();
  }, []);

  // 生成随机数学验证码
  const generateCaptcha = () => {
    const num1 = Math.floor(Math.random() * 10) + 1; // 1-10之间的随机数
    const num2 = Math.floor(Math.random() * 10) + 1; // 1-10之间的随机数
    const operators = ['+', '-', '*'];
    const operator = operators[Math.floor(Math.random() * operators.length)];
    
    setCaptchaNum1(num1);
    setCaptchaNum2(num2);
    setCaptchaOperator(operator);
    setUserCaptchaAnswer(''); // 清空之前的答案
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoginFailed(false);

    // 验证验证码
    const correctAnswer = calculateAnswer(captchaNum1, captchaNum2, captchaOperator);
    if (parseInt(userCaptchaAnswer) !== correctAnswer) {
      setError('验证码错误');
      generateCaptcha(); // 生成新的验证码
      return;
    }

    try {
      // 首先获取OAuth token
      // 构造查询参数
      const params = {
        username: 'xian-trainAdmin',
        password: 'Train@123!',
        grant_type: 'password',
        client_id: 'tyytyy',
        client_secret: '179380',
        scope: 'default'
      };
      
      // 使用URLSearchParams确保参数正确编码
      const queryString = new URLSearchParams(params).toString();
      const tokenUrl = `http://172.22.4.112:8080/oauth/oauth/token?username=xian-trainAdmin&password=Train@123%21&grant_type=password&client_id=tyytyy&client_secret=179380&scope=default`;
      
      console.log('请求OAuth Token的URL:', tokenUrl);
      
      const oauthResponse = await fetch(tokenUrl, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        }
      });

      // 记录响应状态和头部信息用于调试
      console.log('OAuth响应状态:', oauthResponse.status);
      console.log('OAuth响应头部:', [...oauthResponse.headers.entries()]);

      // 检查响应的内容类型
      const contentType = oauthResponse.headers.get('content-type');
      console.log('OAuth响应内容类型:', contentType);
      
      if (!contentType || !contentType.includes('application/json')) {
        const errorText = await oauthResponse.text();
        console.error('服务器返回非JSON响应:', errorText);
        throw new Error(`服务器返回非JSON响应 (${oauthResponse.status}): ${errorText.substring(0, 200)}...`);
      }

      if (!oauthResponse.ok) {
        const errorText = await oauthResponse.text();
        let errorMessage = '获取token失败';
        try {
          const errorData = JSON.parse(errorText);
          errorMessage = errorData.error_description || errorData.message || errorData.error || errorMessage;
        } catch (e) {
          errorMessage = errorText || errorMessage;
        }
        throw new Error(errorMessage);
      }

      const oauthData = await oauthResponse.json();
      const token = oauthData.access_token;

      if (!token) {
        throw new Error('OAuth响应中未找到access_token');
      }

      // 使用获取到的token进行用户登录验证
      const loginResponse = await fetch('http://172.22.4.112:8080/hand-train-tyy/v1/30/user49791s/login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify({
          userName: username,
          userPassword: password,
          tenantId: 0
        })
      });

      if (loginResponse.ok) {
        const userData = await loginResponse.json();
        console.log('后端返回的完整用户数据:', JSON.stringify(userData));
        if (!userData || typeof userData !== 'object' || 
            (userData.userId == null && userData.id == null && userData.user_id == null)) {
          setError('登录失败：无效的用户数据');
          setLoginFailed(true);
          generateCaptcha(); // 生成新的验证码
          return;
        }
        console.log('登录成功，用户数据:', userData);
        localStorage.setItem('token', token);
        setLoginFailed(false);
        onLogin(userData);
      } else {
        const errorText = await loginResponse.text();
        let errorMessage = '登录失败';
        try {
          const errorData = JSON.parse(errorText);
          errorMessage = errorData.message || errorMessage;
        } catch (e) {
          errorMessage = errorText || errorMessage;
        }
        setError(errorMessage);
        setLoginFailed(true);
        generateCaptcha(); // 生成新的验证码
      }
    } catch (err) {
      console.error('登录过程中发生错误:', err);
      setError(`登录过程中发生错误: ${err.message}`);
      setLoginFailed(true);
      generateCaptcha(); // 生成新的验证码
    }
  };

  // 计算正确答案
  const calculateAnswer = (num1, num2, operator) => {
    switch(operator) {
      case '+': return num1 + num2;
      case '-': return num1 - num2;
      case '*': return num1 * num2;
      default: return 0;
    }
  };

  const handleRetry = () => {
    setLoginFailed(false);
    setError('');
    generateCaptcha(); // 生成新的验证码
  };

  if (loginFailed) {
    return (
      <div className="container">
        <div className="login-failed-container">
          <div className="failure-icon">❌</div>
          <h2>登录失败</h2>
          <div className="error-message">{error || '登录过程中发生错误'}</div>
          <button className="retry-button" onClick={handleRetry}>重新输入</button>
          <button className="return-home-button" onClick={() => window.location.reload()}>返回首页</button>
        </div>
      </div>
    );
  }

  return (
      <div className="container">
        <h2>用户登录</h2>
        {error && !loginFailed && <div className="error">{error}</div>}
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>用户名</label>
            <input
                type="text"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                required
            />
          </div>
          <div className="form-group">
            <label>密码</label>
            <input
                type="password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
            />
          </div>
          {/* 验证码部分 */}
          <div className="form-group">
            <label>验证码: {captchaNum1} {captchaOperator} {captchaNum2} = ?</label>
            <input
                type="text"
                value={userCaptchaAnswer}
                onChange={(e) => setUserCaptchaAnswer(e.target.value)}
                required
            />
            <button type="button" onClick={generateCaptcha} className="refresh-captcha">
              刷新验证码
            </button>
          </div>
          <button type="submit">登录</button>
          <button type="button" onClick={onSwitchToRegister} className="register-link">没有账号？立即注册</button>
        </form>
      </div>
  );
};

export default Login;