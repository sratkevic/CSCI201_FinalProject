USE 201ProjectDB;

-- Insert sample users 
INSERT INTO Users (Username, Email, UserPassword) VALUES
('Tommy Trojan', 'tommy@example.com', 'password1'),    	-- ID 1
('Bob', 'bob@example.com', 'password2'),        		-- ID 2
('Charlie', 'charlie@example.com', 'password3'),		-- ID 3
('Joe', 'joe@example.com', 'password4'),    			-- ID 4
('Peter', 'peter@example.com', 'password5');        	-- ID 5

-- Everybody's Kitchen (DiningHallID 1)
-- Breakfast (MenuID 1)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(1, 9, 1, 4, 'Omeletes were fluffy and tasty!'),
(2, 11, 1, 3, 'Sausage was okay, but a little bit dry.'),
(3, 2, 1, 5, 'Loved the bagels!');

-- Lunch (MenuID 2)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(4, 25, 1, 4, 'Fish was flavorful.'),
(5, 29, 1, 3, 'Corn was alright. Needed more seasoning.'),
(1, 27, 1, 5, 'Chicken was perfectly cooked!');

-- Dinner (MenuID 3)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(2, 38, 1, 5, 'Shrimp stir fry was excellent!'),
(3, 30, 1, 3, 'Edamame was fine, nothing special.'),
(4, 40, 1, 4, 'Tagine was a nice surprise.');

-- Parkside (DiningHallID 2)
-- Breakfast (MenuID 4)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(5, 10, 2, 4, 'Pancakes were fluffy and warm.'),
(1, 3, 2, 2, 'Pastries were a little stale.'),
(2, 8, 2, 5, 'Hash browns were crispy!');

-- Lunch (MenuID 5)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(3, 19, 2, 5, 'Tenders were juicy and crispy.'),
(4, 22, 2, 3, 'Nothing special.'),
(5, 24, 2, 4, 'Pestor flavor goes well with chicken.');

-- Dinner (MenuID 6)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(1, 35, 2, 4, 'Mole chicken had a great kick.'),
(2, 36, 2, 3, 'Shrimp was too breaded.'),
(3, 20, 2, 5, 'Breakfast for dinner!');

-- USC Village (DiningHallID 3)
-- Breakfast (MenuID 7)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(4, 7, 3, 5, 'French toast was amazing!'),
(5, 6, 3, 3, 'Falafel was a bit dry.'),
(1, 4, 3, 4, 'Scrambles had good mix-ins.');

-- Lunch (MenuID 8)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(2, 14, 3, 5, 'Salmon was tender and well seasoned.'),
(3, 15, 3, 3, 'Quinoa was a bit bland.'),
(4, 18, 3, 4, 'Potatoes were delicious!');

-- Dinner (MenuID 9)
INSERT INTO Reviews (UserID, FoodID, DiningHallID, Rating, ReviewComment) VALUES
(5, 31, 3, 4, 'Pasta was cheesy and rich.'),
(1, 34, 3, 3, 'Shortcake was too sweet.'),
(2, 17, 3, 4, 'Rice was a nice side.');