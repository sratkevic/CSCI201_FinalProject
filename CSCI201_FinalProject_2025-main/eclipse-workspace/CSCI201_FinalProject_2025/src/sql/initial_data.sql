USE 201ProjectDB;

INSERT INTO DiningHalls (DiningHallName) VALUES
('Everybody\'s Kitchen'),			-- Index 1
('Parkside Restaurant & Grill'),	-- Index 2
('USC Village Dining Hall');		-- Index 3

INSERT INTO Categories (CategoryName) VALUES
('Eggs'),            	-- Index 1
('Fish'),            	-- Index 2
('Dairy'),          	-- Index 3
('Halal Ingredients'),	-- Index 4
('Pork'),            	-- Index 5
('Soy'),             	-- Index 6
('Vegetarian'),      	-- Index 7
('Vegan'),          	-- Index 8
('Wheat / Gluten');  	-- Index 9

INSERT INTO Roles (RoleName) VALUES
('Admin'),	-- Index 1
('User'),	-- Index 2
('Guest');	-- Index 3