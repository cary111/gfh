CREATE TABLE IF NOT EXISTS products (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    description TEXT,
    category VARCHAR(100),
    stock INTEGER DEFAULT 0,
    image VARCHAR(255),
    sale_price DECIMAL(10,2),
    sale_tag VARCHAR(50),
    sale_end_time BIGINT,
    status INTEGER DEFAULT 1,
    created_at BIGINT,
    updated_at BIGINT
);

CREATE TABLE IF NOT EXISTS orders (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    order_no VARCHAR(50) NOT NULL,
    user_id INTEGER NOT NULL,
    product_id INTEGER NOT NULL,
    quantity INTEGER NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'pending',
    address TEXT,
    phone VARCHAR(20),
    receiver VARCHAR(50),
    created_at BIGINT,
    updated_at BIGINT
);

CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    token VARCHAR(64),
    token_expire_time BIGINT,
    status INTEGER DEFAULT 1,
    created_at BIGINT,
    updated_at BIGINT
);

INSERT OR IGNORE INTO products (name, price, description, category, stock, image, sale_price, sale_tag, sale_end_time, status, created_at, updated_at) VALUES
('iPhone 15 Pro', 8999.00, '苹果最新款手机，搭载A17芯片', '电子产品', 100, 'https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=400&h=300&fit=crop', 8499.00, '限时特惠', 1787414400000, 1, 1781421260000, 1781421260000),
('MacBook Pro 14', 14999.00, '苹果笔记本电脑，M3芯片', '电子产品', 50, 'https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=400&h=300&fit=crop', 14499.00, '满减优惠', 1787414400000, 1, 1781421260000, 1781421260000),
('AirPods Pro 2', 1899.00, '苹果无线降噪耳机', '电子产品', 200, 'https://images.unsplash.com/photo-1600294037681-c80b4cb5b434?w=400&h=300&fit=crop', NULL, NULL, NULL, 1, 1781421260000, 1781421260000),
('Nike Air Max', 899.00, '耐克经典运动鞋，轻盈舒适', '服装鞋帽', 150, 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400&h=300&fit=crop', 799.00, '热销爆款', 1787414400000, 1, 1781421260000, 1781421260000),
('Adidas T恤', 299.00, '阿迪达斯运动T恤，透气舒适', '服装鞋帽', 300, 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400&h=300&fit=crop', NULL, NULL, NULL, 1, 1781421260000, 1781421260000),
('可口可乐整箱', 59.00, '500ml*24瓶', '食品饮料', 500, 'https://images.unsplash.com/photo-1554866585-cd94860890b7?w=400&h=300&fit=crop', 49.00, '特价', 1787414400000, 1, 1781421260000, 1781421260000),
('三只松鼠坚果礼盒', 168.00, '年货坚果大礼包，送礼首选', '食品饮料', 200, 'https://images.unsplash.com/photo-156籍8053982-6c788b420948?w=400&h=300&fit=crop', 128.00, '满减优惠', 1787414400000, 1, 1781421260000, 1781421260000),
('Java编程思想', 109.00, '经典Java编程书籍', '图书文具', 100, 'https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=400&h=300&fit=crop', NULL, '新品上市', NULL, 1, 1781421260000, 1781421260000);

INSERT OR IGNORE INTO products (name, price, description, category, stock, image, sale_price, sale_tag, sale_end_time, status, created_at, updated_at) VALUES
('Samsung Galaxy S24', 6999.00, '三星旗舰手机，AI智能助手', '电子产品', 80, 'https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=400&h=300&fit=crop', 6499.00, '新品优惠', 1787414400000, 1, 1781421260000, 1781421260000),
('小米手环9', 299.00, '智能运动手环，健康监测', '电子产品', 300, 'https://images.unsplash.com/photo-1575311373937-040b8e1fd5b6?w=400&h=300&fit=crop', NULL, NULL, NULL, 1, 1781421260000, 1781421260000),
('小米路由器AX9000', 899.00, 'WiFi6增强版，电竞游戏路由', '电子产品', 60, 'https://images.unsplash.com/photo-1544191696-102dbdaeeaa0?w=400&h=300&fit=crop', 799.00, '直降100', 1787414400000, 1, 1781421260000, 1781421260000),
('iPad Air', 4799.00, '10.9英寸M1芯片平板', '电子产品', 120, 'https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400&h=300&fit=crop', NULL, NULL, NULL, 1, 1781421260000, 1781421260000),
('索尼PS5游戏机', 3899.00, '次世代游戏主机，光驱版', '电子产品', 30, 'https://images.unsplash.com/photo-1606144042614-b2417e99c4e3?w=400&h=300&fit=crop', 3599.00, '现货热卖', 1787414400000, 1, 1781421260000),
('小米移动电源3', 129.00, '20000mAh大容量充电宝', '电子产品', 500, 'https://images.unsplash.com/photo-1609091839311-d5365f9ff1c5?w=400&h=300&fit=crop', 99.00, '限时特惠', 1787414400000, 1, 1781421260000, 1781421260000),
('华为FreeBuds Pro 3', 1499.00, '华为旗舰降噪耳机', '电子产品', 150, 'https://images.unsplash.com/photo-1590658268037-6bf12165a8df?w=400&h=300&fit=crop', NULL, NULL, NULL, 1, 1781421260000, 1781421260000),
('Nintendo Switch', 2099.00, '任天堂游戏机，国行版', '电子产品', 40, 'https://images.unsplash.com/photo-1578303512597-81e6cc155b3e?w=400&h=300&fit=crop', 1899.00, '秒杀价', 1787414400000, 1, 1781421260000, 1781421260000),
('MacBook Air M2', 9999.00, '轻薄笔记本，M2芯片', '电子产品', 70, 'https://images.unsplash.com/photo-1611186871348-b1ce696e52c9?w=400&h=300&fit=crop', 9499.00, '教育优惠', 1787414400000, 1, 1781421260000, 1781421260000),
('iPhone 14', 5999.00, '苹果上一代旗舰手机', '电子产品', 200, 'https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=400&h=300&fit=crop', 5499.00, '清仓特卖', 1787414400000, 1, 1781421260000, 1781421260000),
('Apple Watch S9', 3299.00, '苹果智能手表，血氧监测', '电子产品', 100, 'https://images.unsplash.com/photo-1434493789847-2f02dc6ca35d?w=400&h=300&fit=crop', NULL, NULL, NULL, 1, 1781421260000, 1781421260000),
('匡威经典帆布鞋', 499.00, '匡威Chuck Taylor经典款', '服装鞋帽', 200, 'https://images.unsplash.com/photo-1463100099107-aa0980c362e6?w=400&h=300&fit=crop', 399.00, '爆款热卖', 1787414400000, 1, 1781421260000, 1781421260000),
('Nike运动外套', 699.00, 'Nike男子运动外套，防风防水', '服装鞋帽', 150, 'https://images.unsplash.com/photo-1551028719-00167b16eac5?w=400&h=300&fit=crop', 549.00, '季末清仓', 1787414400000, 1, 1781421260000, 1781421260000),
('百岁山矿泉水', 36.00, '570ml*24瓶，天然矿泉水', '食品饮料', 600, 'https://images.unsplash.com/photo-1560023907-5f339617ea30?w=400&h=300&fit=crop', 28.00, '特价', 1787414400000, 1, 1781421260000, 1781421260000),
('蒙牛纯牛奶', 59.00, '250ml*24盒，营养早餐', '食品饮料', 400, 'https://images.unsplash.com/photo-1550583724-b2692b85b150?w=400&h=300&fit=crop', 45.00, '限时特惠', 1787414400000, 1, 1781421260000, 1781421260000),
('Python编程入门', 79.00, 'Python零基础入门书籍', '图书文具', 150, 'https://images.unsplash.com/photo-1515879218367-8466d910aaa4?w=400&h=300&fit=crop', NULL, '新品', NULL, 1, 1781421260000, 1781421260000),
('数据结构与算法', 89.00, '计算机经典教材', '图书文具', 120, 'https://images.unsplash.com/photo-1507721999472-8ed4421c4af2?w=400&h=300&fit=crop', 69.00, '热销', 1787414400000, 1, 1781421260000, 1781421260000),
('小米智能手表', 999.00, '小米Watch S3， AMOLED屏幕', '电子产品', 90, 'https://images.unsplash.com/photo-1579586337278-3befd40fd17a?w=400&h=300&fit=crop', 899.00, '新品特惠', 1787414400000, 1, 1781421260000, 1781421260000),
('索尼无线耳机', 1299.00, '索尼WH-1000XM5降噪耳机', '电子产品', 80, 'https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?w=400&h=300&fit=crop', 1199.00, '直降100', 1787414400000, 1, 1781421260000, 1781421260000),
('戴森吹风机', 2999.00, '戴森Supersonic吹风机', '电子产品', 50, 'https://images.unsplash.com/photo-1522338242042-2d1c6c14e91c?w=400&h=300&fit=crop', 2799.00, '限时优惠', 1787414400000, 1, 1781421260000, 1781421260000),
('飞利浦电动牙刷', 399.00, '飞利浦Sonicare声波牙刷', '电子产品', 200, 'https://images.unsplash.com/photo-1570172619644-dfd03ed5d881?w=400&h=300&fit=crop', 329.00, '爆款', 1787414400000, 1, 1781421260000, 1781421260000),
('小米空气净化器', 1299.00, '小米空气净化器4 Pro', '电子产品', 60, 'https://images.unsplash.com/photo-1585771724684-38269d6639fd?w=400&h=300&fit=crop', 1099.00, '秒杀', 1787414400000, 1, 1781421260000, 1781421260000),
('SK-II神仙水', 899.00, '护肤精华露230ml', '电子产品', 100, 'https://images.unsplash.com/photo-1570194065650-d99fb4b38b15?w=400&h=300&fit=crop', 799.00, '限时', 1787414400000, 1, 1781421260000, 1781421260000),
('苹果无线充电器', 299.00, 'MagSafe磁吸无线充电器', '电子产品', 300, 'https://images.unsplash.com/photo-1622957040954-0a0d3ca87553?w=400&h=300&fit=crop', 249.00, '热卖', 1787414400000, 1, 1781421260000, 1781421260000);
