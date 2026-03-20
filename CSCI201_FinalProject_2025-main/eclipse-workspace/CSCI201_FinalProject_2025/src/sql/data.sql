USE 201ProjectDB;

-- April 28 2025

-- Everybody's Kitchen
INSERT INTO Menus (MenuID, DiningHallID, MenuType, MenuDate) Values
(1, 1, "Breakfast", "2025-04-28"), -- Index 1
(2, 1, "Lunch", "2025-04-28"),		-- Index 2
(3, 1, "Dinner", "2025-04-28");	-- Index 3
-- Parkside Restaurant & Grill
INSERT INTO Menus (MenuID, DiningHallID, MenuType, MenuDate) Values
(4, 2, "Breakfast", "2025-04-28"), -- Index 4
(5, 2, "Lunch", "2025-04-28"),		-- Index 5
(6, 2, "Dinner", "2025-04-28");	-- Index 6
-- USC Village Dining Hall
INSERT INTO Menus (MenuID, DiningHallID, MenuType, MenuDate) Values
(7, 3, "Breakfast", "2025-04-28"),	-- Index 7
(8, 3, "Lunch", "2025-04-28"),		-- Index 8
(9, 3, "Dinner", "2025-04-28");	-- Index 9

-- Breakfast Items
INSERT INTO Foods (FoodName) VALUES
("Assorted Fruits"),		-- Index 1
("Assorted Bagels"),		-- Index 2
("Assorted Pastries"),		-- Index 3
("Breakfast Scrambles"),	-- Index 4
("Boiled Eggs"),			-- Index 5
("Falafel"),				-- Index 6
("French Toast"),			-- Index 7
("Hash Browns"),			-- Index 8
("Omeletes"),				-- Index 9
("Pancakes"),				-- Index 10
("Turkey Sausage"),			-- Index 11
("Yogurt");					-- Index 12

INSERT INTO Food_Category (FoodID, CategoryID) VALUES
(1, 4),
(1, 8),
(2, 4),
(2, 7),
(2, 9),
(3, 9),
(4, 1),
(4, 4),
(4, 7),
(5, 1),
(5, 4),
(5, 7),
(6, 6),
(6, 8),
(7, 1),
(7, 3),
(7, 6),
(7, 7),
(7, 9),
(8, 4),
(8, 6),
(8, 8),
(9, 1),
(9, 4),
(9, 7),
(10, 1),
(10, 3),
(10, 6),
(10, 7),
(10, 9),
(11, 6),
(12, 3);

-- Breakfast @ Everybody's Kitchen (Index 1)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(1, 9),
(1, 5),
(1, 11),
(1, 12),
(1, 1),
(1, 2);

-- Breakfast @ Parkside Restaurant & Grill (Index 4)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(4, 3),
(4, 1),
(4, 2),
(4, 12),
(4, 9),
(4, 10),
(4, 6),
(4, 8),
(4, 11),
(4, 5);

-- Breakfast @ USC Village Dining Hall (Index 7)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(7, 1),
(7, 2),
(7, 3),
(7, 12),
(7, 5),
(7, 6),
(7, 7),
(7, 4);

-- Lunch Items
INSERT INTO Foods (FoodName) VALUES
("Roasted Chicken with White Wine Eggplant Caponata"), -- Index 13
("Honey Miso Glazed Salmon"),
("Mushroom, Herb and White Wine Quinoa"),
("Roasted Garlic Sweet Potatoes with Maple Glaze"),
("Crepes"),
("Churro Bites"),
("Chicken Tenders"), -- Index 19
("Waffles"),
("Roasted Tajin Spiced Chicken"),
("Chicken Al Pastor Tacos with Cilantro Crema"),
("Pesto and Cheese Pita Pizza"),
("Cheesy Southwestern Mushroom Bake"),
("Baked White Fish with Citrus Pesto"), -- Index 25
("Garlic Butter Roasted Chicken"),
("Corn on the Cob"),
("Raw Sesame Soy Poke Tuna"),
("Sushi White Rice"),
("Steamed Edamame");

INSERT INTO Food_Category (FoodID, CategoryID) VALUES
(14, 2), --
(14, 6),
(15, 3),
(15, 7),
(16, 4),
(16, 8),
(17, 1),
(17, 9),
(18, 1),
(18, 6),
(18, 7),
(18, 9),
(19, 6), --
(19, 9),
(20, 1),
(20, 3),
(20, 6),
(20, 7),
(20, 9),
(21, 4),
(22, 1),
(22, 3),
(22, 4),
(22, 6),
(23, 2),
(23, 6),
(23, 7),
(23, 9),
(24, 3),
(24, 4),
(24, 7),
(25, 2), --
(25, 3),
(25, 4),
(25, 6),
(26, 3),
(26, 4),
(27, 4),
(27, 8),
(28, 2),
(28, 6),
(28, 9),
(29, 7),
(30, 4),
(30, 6),
(30, 8);
-- Lunch @ Everybody's Kitchen (Index 2)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(2, 25),
(2, 26),
(2, 27),
(2, 28),
(2, 29),
(2, 30);

-- Lunch @ Parkside Restaurant & Grill (Index 5)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(5, 19),
(5, 20),
(5, 21),
(5, 22),
(5, 23),
(5, 24);

-- Lunch @ USC Village Dining Hall (Index 8)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(8, 13),
(8, 14),
(8, 15),
(8, 16),
(8, 17),
(8, 18);

-- Dinner Items
INSERT INTO Foods (FoodName) VALUES
("Garlic Parmesan Shrimp Pasta"), -- Index 31
("Village Chicken Marsala"),
("Rice Pilaf"),
("Strawberry Shortcake"),
("Oaxacan Mole Negro Chicken"), -- Index 35
("Fried Breaded Shrimp"),
("Tofu Fajitas"),
("Garlic Shrimp and Edamame Succotash Stir Fry"), -- Index 38
("Roasted Turkey with Ancho Chili Gravy"),
("Moroccan Vegetable and Chickpea Tagine");

INSERT INTO Food_Category (FoodID, CategoryID) VALUES
(31, 3),
(31, 4),
(31, 9),
(32, 3),
(33, 4),
(33, 8),
(34, 3),
(34, 7),
(34, 9),
(35, 1),
(35, 3),
(35, 4),
(35, 6),
(35, 9),
(36, 6),
(36, 9),
(37, 4),
(37, 6),
(37, 8),
(38, 4),
(38, 6),
(39, 3),
(39, 9),
(40, 4),
(40, 8);

-- Dinner @ Everybody's Kitchen (Index 3)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(3, 38),
(3, 39),
(3, 40),
(3, 28),
(3, 29),
(3, 30);

-- Dinner @ Parkside Restaurant & Grill (Index 6)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(6, 35),
(6, 36),
(6, 37),
(6, 19),
(6, 20),
(6, 22);

-- Dinner @ USC Village Dining Hall (Index 9)
INSERT INTO Menu_Food (MenuID, FoodID) VALUES
(9, 31),
(9, 32),
(9, 33),
(9, 34),
(9, 17),
(9, 18);