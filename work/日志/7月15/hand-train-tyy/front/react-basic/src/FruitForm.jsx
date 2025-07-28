// ... existing code ...
} else {
  // 尝试解析后端返回的具体错误信息
  try {
    const errorData = await response.json();
    if (errorData.message) {
      showMessage(errorData.message, 'error');
    } else if (errorData.error) {
      showMessage(errorData.error, 'error');
    } else {
      showMessage('用户添加失败', 'error');
    }
  } catch (parseError) {
    // 如果解析错误信息失败，则显示通用错误消息
    showMessage('用户添加失败', 'error');
  }
}
// ... existing code ...