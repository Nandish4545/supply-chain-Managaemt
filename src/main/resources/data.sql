INSERT INTO category (name) VALUES ('Electronics') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO category (name) VALUES ('Raw Materials') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO warehouse (code, name, location) VALUES ('WH-01', 'Central Warehouse', 'New York') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO warehouse (code, name, location) VALUES ('WH-02', 'West Hub', 'San Francisco') ON DUPLICATE KEY UPDATE name=name;
