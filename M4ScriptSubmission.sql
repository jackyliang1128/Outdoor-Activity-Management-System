
-- EXAMPLE
-- CREATE TABLE branch (
-- 	branch_id integer not null PRIMARY KEY,
-- 	branch_name varchar2(20) not null,
-- 	branch_addr varchar2(50),
-- 	branch_city varchar2(20) not null,
-- 	branch_phone integer
-- );
--
-- INSERT INTO branch VALUES (1, "ABC", "123 Charming Ave", "Vancouver", "6041234567");
-- INSERT INTO branch VALUES (2, "DEF", "123 Coco Ave", "Vancouver", "6044567890");

-- Main Tables

-- Drop all tables if they exist (in reverse dependency order)
DROP TABLE SleepsAt CASCADE CONSTRAINTS;
DROP TABLE Has CASCADE CONSTRAINTS;
DROP TABLE Camera CASCADE CONSTRAINTS;
DROP TABLE Hiked_Trail CASCADE CONSTRAINTS;
DROP TABLE Review CASCADE CONSTRAINTS;
DROP TABLE Trail_USP CASCADE CONSTRAINTS;
DROP TABLE Trail CASCADE CONSTRAINTS;
DROP TABLE LengthElevationTime CASCADE CONSTRAINTS;
DROP TABLE Takes CASCADE CONSTRAINTS;
DROP TABLE Photographer CASCADE CONSTRAINTS;
DROP TABLE Camper CASCADE CONSTRAINTS;
DROP TABLE Photo_Of CASCADE CONSTRAINTS;
DROP TABLE Weather_Info CASCADE CONSTRAINTS;
DROP TABLE IsAt CASCADE CONSTRAINTS;
DROP TABLE TempHumidity_Location CASCADE CONSTRAINTS;
DROP TABLE Location CASCADE CONSTRAINTS;

-- Create Location table
CREATE TABLE Location (
    Latitude FLOAT,
    Longitude FLOAT,
    Name VARCHAR2(20) UNIQUE,
    PRIMARY KEY (Latitude, Longitude)
);

-- Insert Location data
INSERT INTO Location VALUES (49.2827, -123.1207, 'Vancouver');
INSERT INTO Location VALUES (49.25, -123.1, 'Stanley Park');
INSERT INTO Location VALUES (49.295, -123.135, 'Grouse Mtn Base');
INSERT INTO Location VALUES (49.31, -123.1, 'Capilano River');
INSERT INTO Location VALUES (49.24, -123.15, 'UBC Forest');
INSERT INTO Location VALUES (49.35, -123.2, 'Deep Cove');
INSERT INTO Location VALUES (49.28, -123.12, 'English Bay');
INSERT INTO Location VALUES (49.33, -123.16, 'Lynn Canyon');

-- Create TempHumidity_Location table
CREATE TABLE TempHumidity_Location (
    Temp FLOAT,
    Humidity INT,
    Latitude FLOAT,
    PRIMARY KEY (Temp, Humidity)
);

-- Insert TempHumidity_Location data
INSERT INTO TempHumidity_Location VALUES (22.5, 60, 49.2827);
INSERT INTO TempHumidity_Location VALUES (20.0, 70, 49.25);
INSERT INTO TempHumidity_Location VALUES (18.7, 65, 49.295);
INSERT INTO TempHumidity_Location VALUES (15.3, 80, 49.31);
INSERT INTO TempHumidity_Location VALUES (25.1, 55, 49.24);
INSERT INTO TempHumidity_Location VALUES (16.8, 85, 49.35);
INSERT INTO TempHumidity_Location VALUES (23.2, 58, 49.28);
INSERT INTO TempHumidity_Location VALUES (17.5, 75, 49.33);

-- Create IsAt table
CREATE TABLE IsAt (
    TrailID INT,
    Latitude FLOAT,
    Longitude FLOAT,
    PRIMARY KEY (TrailID),
    FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)
);

-- Insert IsAt data
INSERT INTO IsAt VALUES (1, 49.2827, -123.1207);
INSERT INTO IsAt VALUES (2, 49.25, -123.1);
INSERT INTO IsAt VALUES (3, 49.295, -123.135);
INSERT INTO IsAt VALUES (4, 49.31, -123.1);
INSERT INTO IsAt VALUES (5, 49.24, -123.15);
INSERT INTO IsAt VALUES (6, 49.35, -123.2);
INSERT INTO IsAt VALUES (7, 49.28, -123.12);
INSERT INTO IsAt VALUES (8, 49.33, -123.16);

-- Create Weather_Info table
CREATE TABLE Weather_Info (
    WeatherID INT PRIMARY KEY,
    Longitude FLOAT,
    Temp FLOAT,
    Humidity INT,
    TimeAt DATE,
    FOREIGN KEY (Temp, Humidity) REFERENCES TempHumidity_Location(Temp, Humidity)
);

-- Insert Weather_Info data
INSERT INTO Weather_Info VALUES (1, -123.1207, 22.5, 60, DATE '2025-08-05');
INSERT INTO Weather_Info VALUES (2, -123.1, 20.0, 70, DATE '2025-07-05');
INSERT INTO Weather_Info VALUES (3, -123.135, 18.7, 65, DATE '2025-06-05');
INSERT INTO Weather_Info VALUES (4, -123.1, 15.3, 80, DATE '2025-05-05');
INSERT INTO Weather_Info VALUES (5, -123.15, 25.1, 55, DATE '2025-04-05');
INSERT INTO Weather_Info VALUES (6, -123.2, 16.8, 85, DATE '2025-03-05');
INSERT INTO Weather_Info VALUES (7, -123.12, 23.2, 58, DATE '2025-02-05');
INSERT INTO Weather_Info VALUES (8, -123.16, 17.5, 75, DATE '2025-01-05');

-- Create Photo_Of table
CREATE TABLE Photo_Of (
    PhotoID INT PRIMARY KEY,
    Latitude FLOAT,
    Longitude FLOAT,
    ResX INT,
    ResY INT,
    ISO INT,
    f_value FLOAT,
    UploadDate DATE,
    FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)
);

-- Insert Photo_Of data (multiple photos per location for aggregation)
INSERT INTO Photo_Of VALUES (1, 49.2827, -123.1207, 1920, 1080, 200, 2.8, DATE '2025-08-05');
INSERT INTO Photo_Of VALUES (2, 49.25, -123.1, 2560, 1440, 400, 3.5, DATE '2025-07-05');
INSERT INTO Photo_Of VALUES (3, 49.295, -123.135, 3840, 2160, 100, 4.0, DATE '2025-06-05');
INSERT INTO Photo_Of VALUES (4, 49.31, -123.1, 1920, 1080, 800, 1.8, DATE '2025-05-05');
INSERT INTO Photo_Of VALUES (5, 49.24, -123.15, 1280, 720, 1600, 2.2, DATE '2025-04-05');
INSERT INTO Photo_Of VALUES (6, 49.2827, -123.1207, 4000, 3000, 400, 2.0, DATE '2025-08-06');
INSERT INTO Photo_Of VALUES (7, 49.25, -123.1, 1920, 1080, 800, 2.8, DATE '2025-07-06');
INSERT INTO Photo_Of VALUES (8, 49.295, -123.135, 2560, 1440, 200, 3.5, DATE '2025-06-06');
INSERT INTO Photo_Of VALUES (9, 49.31, -123.1, 3840, 2160, 100, 5.6, DATE '2025-05-06');
INSERT INTO Photo_Of VALUES (10, 49.35, -123.2, 1920, 1080, 800, 2.8, DATE '2025-03-05');
INSERT INTO Photo_Of VALUES (11, 49.28, -123.12, 2560, 1440, 400, 4.0, DATE '2025-02-05');
INSERT INTO Photo_Of VALUES (12, 49.33, -123.16, 1280, 720, 1600, 1.8, DATE '2025-01-05');

-- Create Camper table
CREATE TABLE Camper (
    CamperID INTEGER PRIMARY KEY,
    Name VARCHAR2(50) NOT NULL UNIQUE,
    TentType VARCHAR2(30),
    TrailHiked INTEGER,
    DistanceHiked FLOAT,
    PhoneNumber VARCHAR2(15)
);

-- Insert Camper data
INSERT INTO Camper VALUES (1, 'Steve Adams', 'Backpacking', 5, 24.0, '555-1111');
INSERT INTO Camper VALUES (2, 'Karen White', 'Family', 3, 12.6, '555-2222');
INSERT INTO Camper VALUES (3, 'Paul Brown', 'Ultralight', 6, 29.4, '555-3333');
INSERT INTO Camper VALUES (4, 'Diana Taylor', 'Car Camping', 4, 15.2, '555-4444');
INSERT INTO Camper VALUES (5, 'Mark Johnson', 'Mountaineering', 7, 38.1, '555-5555');
INSERT INTO Camper VALUES (6, 'Lisa Chen', 'Backpacking', 8, 45.3, '555-6666');
INSERT INTO Camper VALUES (7, 'Mike Davis', 'Family', 2, 8.7, '555-7777');
INSERT INTO Camper VALUES (8, 'Sarah Wilson', 'Ultralight', 9, 52.1, '555-8888');

-- Create Photographer table
CREATE TABLE Photographer (
    PhotographerID INTEGER PRIMARY KEY,
    Name VARCHAR2(50) NOT NULL UNIQUE,
    Experience VARCHAR2(20),
    TrailHiked INTEGER,
    DistanceHiked FLOAT,
    PhoneNumber VARCHAR2(15)
);

-- Insert Photographer data
INSERT INTO Photographer VALUES (1, 'Alex Thompson', 'Professional', 8, 42.5, '555-1234');
INSERT INTO Photographer VALUES (2, 'Maria Rodriguez', 'Advanced', 6, 31.2, '555-5678');
INSERT INTO Photographer VALUES (3, 'David Kim', 'Intermediate', 4, 19.0, '555-9012');
INSERT INTO Photographer VALUES (4, 'Jennifer Liu', 'Professional', 10, 55.7, '555-3456');
INSERT INTO Photographer VALUES (5, 'Tom Mitchell', 'Beginner', 2, 7.3, '555-7890');
INSERT INTO Photographer VALUES (6, 'Emma Garcia', 'Advanced', 7, 38.9, '555-1122');

-- Create Takes table
CREATE TABLE Takes (
    PhotographerID INT,
    PhotoID INT NOT NULL,
    PRIMARY KEY (PhotographerID, PhotoID),
    FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID),
    FOREIGN KEY (PhotoID) REFERENCES Photo_Of(PhotoID)
);

-- Insert Takes data (multiple photos per photographer for aggregation)
INSERT INTO Takes VALUES (1, 1);
INSERT INTO Takes VALUES (1, 6);
INSERT INTO Takes VALUES (2, 2);
INSERT INTO Takes VALUES (2, 7);
INSERT INTO Takes VALUES (3, 3);
INSERT INTO Takes VALUES (3, 8);
INSERT INTO Takes VALUES (4, 4);
INSERT INTO Takes VALUES (4, 9);
INSERT INTO Takes VALUES (5, 5);
INSERT INTO Takes VALUES (6, 10);
INSERT INTO Takes VALUES (6, 11);
INSERT INTO Takes VALUES (6, 12);

-- Create LengthElevationTime table
CREATE TABLE LengthElevationTime (
    Length INT NOT NULL,
    Elevation INT NOT NULL,
    EstimatedTime INT NOT NULL,
    PRIMARY KEY (Length, Elevation)
);

-- Insert LengthElevationTime data
INSERT INTO LengthElevationTime VALUES (5, 200, 90);
INSERT INTO LengthElevationTime VALUES (10, 500, 180);
INSERT INTO LengthElevationTime VALUES (8, 300, 120);
INSERT INTO LengthElevationTime VALUES (12, 800, 270);
INSERT INTO LengthElevationTime VALUES (4, 100, 60);
INSERT INTO LengthElevationTime VALUES (15, 1200, 360);
INSERT INTO LengthElevationTime VALUES (6, 250, 105);
INSERT INTO LengthElevationTime VALUES (7, 400, 135);

-- Create Trail table
CREATE TABLE Trail (
    TrailID INT NOT NULL,
    Name VARCHAR2(20) NOT NULL,
    Length INT NOT NULL,
    Elevation INT NOT NULL,
    Difficulty INT,
    PRIMARY KEY (TrailID),
    UNIQUE (Name),
    FOREIGN KEY (Length, Elevation) REFERENCES LengthElevationTime(Length, Elevation)
);

-- Insert Trail data (multiple trails per difficulty for aggregation)
INSERT INTO Trail VALUES (1, 'Eagle Bluff', 5, 200, 2);
INSERT INTO Trail VALUES (2, 'Mystic Falls', 10, 500, 4);
INSERT INTO Trail VALUES (3, 'Pine Loop', 8, 300, 3);
INSERT INTO Trail VALUES (4, 'Summit Peak', 12, 800, 5);
INSERT INTO Trail VALUES (5, 'Creekside', 4, 100, 1);
INSERT INTO Trail VALUES (6, 'Mountain High', 15, 1200, 5);
INSERT INTO Trail VALUES (7, 'Seaside Walk', 6, 250, 2);
INSERT INTO Trail VALUES (8, 'Forest Path', 7, 400, 3);

-- Create Trail_USP table
CREATE TABLE Trail_USP (
    TrailID INT NOT NULL,
    TagName VARCHAR2(20) NOT NULL,
    Description VARCHAR2(50) NOT NULL,
    PRIMARY KEY (TrailID, TagName),
    FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

-- Insert Trail_USP data
INSERT INTO Trail_USP VALUES (1, 'Scenic', 'Beautiful viewpoints');
INSERT INTO Trail_USP VALUES (2, 'Waterfall', 'Has a waterfall nearby');
INSERT INTO Trail_USP VALUES (3, 'FamilyFriendly', 'Suitable for all ages');
INSERT INTO Trail_USP VALUES (4, 'Challenging', 'Steep and rocky terrain');
INSERT INTO Trail_USP VALUES (5, 'Wildlife', 'Good for animal sightings');
INSERT INTO Trail_USP VALUES (6, 'Challenging', 'Expert level difficulty');
INSERT INTO Trail_USP VALUES (7, 'Scenic', 'Ocean views');
INSERT INTO Trail_USP VALUES (8, 'FamilyFriendly', 'Easy forest walk');

-- Create Review table
CREATE TABLE Review (
    ReviewID INT PRIMARY KEY,
    Title VARCHAR2(20),
    Body VARCHAR2(500),
    CamperID INT NOT NULL,
    Timestamp TIMESTAMP NOT NULL,
    TrailID INT NOT NULL,
    Score INT,
    UNIQUE (CamperID, TrailID, Timestamp),
    FOREIGN KEY (CamperID) REFERENCES Camper(CamperID),
    FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

-- Insert Review data (multiple reviews per trail for aggregation with HAVING)
INSERT INTO Review VALUES (1, 'Great hike', 'I loved the scenery!', 1, TIMESTAMP '2025-08-05 14:30:00', 1, 5);
INSERT INTO Review VALUES (2, 'Too hard', 'Very steep trail.', 2, TIMESTAMP '2025-07-23 10:15:00', 4, 3);
INSERT INTO Review VALUES (3, 'Peaceful', 'Quiet and relaxing.', 3, TIMESTAMP '2025-07-22 08:45:00', 3, 4);
INSERT INTO Review VALUES (4, 'Fun!', 'Good for kids and family.', 4, TIMESTAMP '2025-07-21 11:30:00', 5, 5);
INSERT INTO Review VALUES (5, 'Wet trail', 'Lots of mud from waterfall.', 5, TIMESTAMP '2025-07-20 14:00:00', 2, 3);
INSERT INTO Review VALUES (6, 'Amazing views', 'Best trail ever!', 6, TIMESTAMP '2025-07-19 09:00:00', 1, 5);
INSERT INTO Review VALUES (7, 'Nice walk', 'Perfect for beginners.', 7, TIMESTAMP '2025-07-18 15:30:00', 5, 4);
INSERT INTO Review VALUES (8, 'Challenging but worth it', 'Great workout!', 8, TIMESTAMP '2025-07-17 12:00:00', 4, 4);
INSERT INTO Review VALUES (9, 'Beautiful waterfall', 'Must see!', 1, TIMESTAMP '2025-07-16 10:45:00', 2, 5);
INSERT INTO Review VALUES (10, 'Good for families', 'Kids loved it.', 2, TIMESTAMP '2025-07-15 13:20:00', 3, 4);
INSERT INTO Review VALUES (11, 'Excellent hike', 'Highly recommend.', 3, TIMESTAMP '2025-07-14 11:00:00', 6, 5);
INSERT INTO Review VALUES (12, 'Easy and scenic', 'Great ocean views.', 4, TIMESTAMP '2025-07-13 16:15:00', 7, 4);
INSERT INTO Review VALUES (13, 'Perfect for beginners', 'Not too difficult.', 5, TIMESTAMP '2025-07-12 08:30:00', 8, 4);

-- Create Hiked_Trail table
CREATE TABLE Hiked_Trail (
    CamperID INT NOT NULL,
    TrailID INT NOT NULL,
    TimeTaken FLOAT NOT NULL,
    PRIMARY KEY (CamperID, TrailID, TimeTaken),
    FOREIGN KEY (CamperID) REFERENCES Camper(CamperID),
    FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

-- Insert Hiked_Trail data (multiple entries for division queries)
INSERT INTO Hiked_Trail VALUES (1, 1, 80);
INSERT INTO Hiked_Trail VALUES (1, 2, 175);
INSERT INTO Hiked_Trail VALUES (1, 3, 115);
INSERT INTO Hiked_Trail VALUES (1, 5, 55);
INSERT INTO Hiked_Trail VALUES (2, 4, 285);
INSERT INTO Hiked_Trail VALUES (2, 3, 125);
INSERT INTO Hiked_Trail VALUES (3, 3, 130);
INSERT INTO Hiked_Trail VALUES (3, 1, 85);
INSERT INTO Hiked_Trail VALUES (3, 5, 58);
INSERT INTO Hiked_Trail VALUES (3, 7, 95);
INSERT INTO Hiked_Trail VALUES (4, 5, 60);
INSERT INTO Hiked_Trail VALUES (4, 7, 100);
INSERT INTO Hiked_Trail VALUES (5, 2, 190);
INSERT INTO Hiked_Trail VALUES (6, 1, 75);
INSERT INTO Hiked_Trail VALUES (6, 2, 165);
INSERT INTO Hiked_Trail VALUES (6, 3, 110);
INSERT INTO Hiked_Trail VALUES (6, 4, 275);
INSERT INTO Hiked_Trail VALUES (6, 5, 52);
INSERT INTO Hiked_Trail VALUES (6, 6, 350);
INSERT INTO Hiked_Trail VALUES (6, 7, 98);
INSERT INTO Hiked_Trail VALUES (6, 8, 128);
INSERT INTO Hiked_Trail VALUES (7, 5, 65);
INSERT INTO Hiked_Trail VALUES (8, 4, 260);
INSERT INTO Hiked_Trail VALUES (8, 6, 340);

-- Create Camera table
CREATE TABLE Camera (
    CameraID INTEGER PRIMARY KEY,
    Brand VARCHAR2(30) NOT NULL,
    Model VARCHAR2(50) NOT NULL,
    Resolution VARCHAR2(20),
    UNIQUE (Brand, Model)
);

-- Insert Camera data
INSERT INTO Camera VALUES (1, 'Canon', 'EOS R5', '45MP');
INSERT INTO Camera VALUES (2, 'Nikon', 'D850', '45.7MP');
INSERT INTO Camera VALUES (3, 'Sony', 'A7R IV', '61MP');
INSERT INTO Camera VALUES (4, 'Fujifilm', 'X-T4', '26.1MP');
INSERT INTO Camera VALUES (5, 'Canon', 'EOS 5D Mark IV', '30.4MP');
INSERT INTO Camera VALUES (6, 'Sony', 'A7 III', '24.2MP');

-- Create Has table
CREATE TABLE Has (
    PhotographerID INTEGER,
    CameraID INTEGER,
    PurchaseDate DATE NOT NULL,
    PRIMARY KEY (PhotographerID, CameraID),
    FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID),
    FOREIGN KEY (CameraID) REFERENCES Camera(CameraID)
);

-- Insert Has data
INSERT INTO Has VALUES (1, 1, DATE '2023-03-15');
INSERT INTO Has VALUES (2, 2, DATE '2023-05-20');
INSERT INTO Has VALUES (3, 3, DATE '2023-01-10');
INSERT INTO Has VALUES (4, 4, DATE '2023-07-05');
INSERT INTO Has VALUES (5, 5, DATE '2023-09-12');
INSERT INTO Has VALUES (6, 6, DATE '2023-11-08');

-- Create SleepsAt table
CREATE TABLE SleepsAt (
    CamperID INTEGER,
    Latitude FLOAT,
    Longitude FLOAT,
    CheckInDate DATE,
    CheckOutDate DATE,
    PRIMARY KEY (CamperID, Latitude, Longitude, CheckInDate),
    FOREIGN KEY (CamperID) REFERENCES Camper(CamperID),
    FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude),
    CHECK (CheckOutDate >= CheckInDate)
);

-- Insert SleepsAt data (multiple locations per camper for division queries)
INSERT INTO SleepsAt VALUES (1, 49.31, -123.1, DATE '2024-07-10', DATE '2024-07-13');
INSERT INTO SleepsAt VALUES (1, 49.24, -123.15, DATE '2024-07-15', DATE '2024-07-17');
INSERT INTO SleepsAt VALUES (1, 49.2827, -123.1207, DATE '2024-07-20', DATE '2024-07-22');
INSERT INTO SleepsAt VALUES (2, 49.24, -123.15, DATE '2024-07-12', DATE '2024-07-19');
INSERT INTO SleepsAt VALUES (2, 49.25, -123.1, DATE '2024-07-25', DATE '2024-07-27');
INSERT INTO SleepsAt VALUES (3, 49.2827, -123.1207, DATE '2024-07-08', DATE '2024-07-10');
INSERT INTO SleepsAt VALUES (3, 49.31, -123.1, DATE '2024-07-28', DATE '2024-07-30');
INSERT INTO SleepsAt VALUES (3, 49.35, -123.2, DATE '2024-08-01', DATE '2024-08-03');
INSERT INTO SleepsAt VALUES (4, 49.25, -123.1, DATE '2024-07-15', DATE '2024-07-20');
INSERT INTO SleepsAt VALUES (4, 49.28, -123.12, DATE '2024-08-05', DATE '2024-08-07');
INSERT INTO SleepsAt VALUES (5, 49.295, -123.135, DATE '2024-07-18', DATE '2024-07-22');
INSERT INTO SleepsAt VALUES (6, 49.2827, -123.1207, DATE '2024-07-01', DATE '2024-07-05');
INSERT INTO SleepsAt VALUES (6, 49.25, -123.1, DATE '2024-07-08', DATE '2024-07-12');
INSERT INTO SleepsAt VALUES (6, 49.295, -123.135, DATE '2024-07-15', DATE '2024-07-18');
INSERT INTO SleepsAt VALUES (6, 49.31, -123.1, DATE '2024-07-20', DATE '2024-07-23');
INSERT INTO SleepsAt VALUES (6, 49.24, -123.15, DATE '2024-07-25', DATE '2024-07-28');
INSERT INTO SleepsAt VALUES (6, 49.35, -123.2, DATE '2024-08-01', DATE '2024-08-05');
INSERT INTO SleepsAt VALUES (6, 49.28, -123.12, DATE '2024-08-08', DATE '2024-08-12');
INSERT INTO SleepsAt VALUES (6, 49.33, -123.16, DATE '2024-08-15', DATE '2024-08-18');
INSERT INTO SleepsAt VALUES (7, 49.24, -123.15, DATE '2024-08-10', DATE '2024-08-12');
INSERT INTO SleepsAt VALUES (8, 49.31, -123.1, DATE '2024-08-05', DATE '2024-08-08');
