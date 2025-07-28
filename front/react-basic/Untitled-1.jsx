import React, { useState } from 'react';

const fruitOptions = [
  { id: 'apple', label: '苹果', icon: '🍎' },
  { id: 'banana', label: '香蕉', icon: '🍌' },
  { id: 'orange', label: '橙子', icon: '🍊' },
  { id: 'grape', label: '葡萄', icon: '🍇' },
];

export default function FruitForm() {
  const [selected, setSelected] = useState([]);
  const [showSuccess, setShowSuccess] = useState(false);

  const handleChange = (e) => {
    const { value, checked } = e.target;
    setSelected(prev =>
      checked ? [...prev, value] : prev.filter(v => v !== value)
    );
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    setShowSuccess(true);
    setTimeout(() => {
      setShowSuccess(false);
      setSelected([]);
    }, 2000);
  };

  return (
    <div className="container">
      <style>
        {`
        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
            margin: 0;
            padding: 0;
        }
        .container {
            max-width: 400px;
            margin: 60px auto;
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.08);
            padding: 32px 24px 24px 24px;
        }
        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 24px;
        }
        .options {
            margin-bottom: 24px;
        }
        .option {
            display: flex;
            align-items: center;
            margin-bottom: 12px;
        }
        .option label {
            margin-left: 8px;
            font-size: 16px;
            color: #444;
            display: flex;
            align-items: center;
            gap: 6px;
        }
        .fruit-icon {
            font-size: 20px;
        }
        button {
            width: 100%;
            padding: 10px 0;
            background: #4f8cff;
            color: #fff;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
            transition: background 0.2s;
        }
        button:active {
            background: #357ae8;
        }
        .success {
            text-align: center;
            color: #2ecc40;
            font-size: 18px;
            margin-top: 18px;
            display: ${showSuccess ? 'block' : 'none'};
        }
        `}
      </style>
      <h2>请选择你喜欢的水果</h2>
      <form onSubmit={handleSubmit}>
        <div className="options">
          {fruitOptions.map(fruit => (
            <div className="option" key={fruit.id}>
              <input
                type="checkbox"
                id={fruit.id}
                name="fruits"
                value={fruit.label}
                checked={selected.includes(fruit.label)}
                onChange={handleChange}
              />
              <label htmlFor={fruit.id}>
                <span className="fruit-icon">{fruit.icon}</span>
                {fruit.label}
              </label>
            </div>
          ))}
        </div>
        <button type="submit">提交</button>
      </form>
      <div className="success">提交成功！</div>
    </div>
  );
}
