import React from 'react';
import './Shop.css';

const products = [
  {
    id: 1,
    name: 'プレミアムシャンプー',
    price: 3800,
    description: '髪と頭皮を優しく洗い上げ、サロン帰りのような艶やかな仕上がりに。',
    image: 'https://images.unsplash.com/photo-1599305090598-fe179d501227?w=400&h=400&fit=crop'
  },
  {
    id: 2,
    name: '高保湿ヘアオイル',
    price: 4200,
    description: '乾燥ダメージを防ぎ、しっとりまとまる髪へ。天然由来成分100%配合。',
    image: 'https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?w=400&h=400&fit=crop'
  },
  {
    id: 3,
    name: 'リペアトリートメント',
    price: 4500,
    description: '傷んだ髪の内部まで浸透し、根本から補修。なめらかな指通りを実現します。',
    image: 'https://images.unsplash.com/photo-1629367494173-c78a56567877?w=400&h=400&fit=crop'
  }
];

const Shop = () => {
  return (
    <div className="shop-container">
      <header className="shop-header">
        <h1>SALON ONLINE SHOP</h1>
        <p>サロン品質のケアをご自宅でも</p>
      </header>
      
      <div className="product-grid">
        {products.map(product => (
          <div key={product.id} className="product-card">
            <div className="product-image-container">
              <img src={product.image} alt={product.name} className="product-image" />
            </div>
            <div className="product-info">
              <h2 className="product-name">{product.name}</h2>
              <p className="product-description">{product.description}</p>
              <div className="product-price">¥{product.price.toLocaleString()}</div>
              <button 
                className="purchase-button"
                onClick={() => alert(`${product.name}をカートに追加しました`)}
              >
                購入する
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Shop;
