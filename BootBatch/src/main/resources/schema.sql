CREATE TABLE IF NOT EXISTS products(
    product_id varchar(20) primary key,
    title varchar(20),
    description varchar(20),
    price varchar(10),
    discount varchar(10),
    discount_price varchar(20)
);