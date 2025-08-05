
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

CREATE TABLE Location (
    Latitude FLOAT,
    Longitude FLOAT,
    Name VARCHAR2(20) UNIQUE,
    PRIMARY KEY (Latitude, Longitude)
);

INSERT INTO Location VALUES (49.2827, -123.1207, 'Vancouver');
INSERT INTO Location VALUES (49.25, -123.1, 'Stanley Park');
INSERT INTO Location VALUES (49.295, -123.135, 'Grouse Mtn Base');
INSERT INTO Location VALUES (49.31, -123.1, 'Capilano River');
INSERT INTO Location VALUES (49.24, -123.15, 'UBC Forest');

CREATE TABLE TempHumidity_Location (
    Temp FLOAT,
    Humidity INT,
    Latitude FLOAT,
    PRIMARY KEY (Temp, Humidity)
);

INSERT INTO TempHumidity_Location VALUES (22.5, 60, 49.2827);
INSERT INTO TempHumidity_Location VALUES (20.0, 70, 49.25);
INSERT INTO TempHumidity_Location VALUES (18.7, 65, 49.295);
INSERT INTO TempHumidity_Location VALUES (15.3, 80, 49.31);
INSERT INTO TempHumidity_Location VALUES (25.1, 55, 49.24);

CREATE TABLE IsAt (
    TrailID INT,
    Latitude FLOAT,
    Longitude FLOAT,
    PRIMARY KEY (TrailID),
    FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)
);

INSERT INTO IsAt VALUES (1, 49.2827, -123.1207);
INSERT INTO IsAt VALUES (2, 49.25, -123.1);
INSERT INTO IsAt VALUES (3, 49.295, -123.135);
INSERT INTO IsAt VALUES (4, 49.31, -123.1);
INSERT INTO IsAt VALUES (5, 49.24, -123.15);

CREATE TABLE Weather_Info (
    WeatherID INT PRIMARY KEY,
    Longitude FLOAT,
    Temp FLOAT,
    Humidity INT,
    Time_Stamp DATE,
    FOREIGN KEY (Temp, Humidity) REFERENCES TempHumidity_Location(Temp, Humidity)
);

INSERT INTO Weather_Info VALUES (1, -123.1207, 22.5, 60, TO_DATE('10:00:00', 'HH24:MI:SS'));
INSERT INTO Weather_Info VALUES (2, -123.1, 20.0, 70, TO_DATE('11:30:00', 'HH24:MI:SS'));
INSERT INTO Weather_Info VALUES (3, -123.135, 18.7, 65, TO_DATE('12:15:00', 'HH24:MI:SS'));
INSERT INTO Weather_Info VALUES (4, -123.1, 15.3, 80, TO_DATE('13:45:00', 'HH24:MI:SS'));
INSERT INTO Weather_Info VALUES (5, -123.15, 25.1, 55, TO_DATE('09:00:00', 'HH24:MI:SS'));

CREATE TABLE Photo_Of (
    Latitude FLOAT,
    Longitude FLOAT,
    PhotoID INT PRIMARY KEY,
    ResX INT,
    ResY INT,
    ISO INT,
    f_value FLOAT,
    UploadDate DATE,
    FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)
);

INSERT INTO Photo_Of VALUES (49.2827, -123.1207, 1, 1920, 1080, 200, 2.8, TO_DATE('2025-07-20', 'YYYY-MM-DD'));
INSERT INTO Photo_Of VALUES (49.25, -123.1, 2, 2560, 1440, 400, 3.5, TO_DATE('2025-07-21', 'YYYY-MM-DD'));
INSERT INTO Photo_Of VALUES (49.295, -123.135, 3, 3840, 2160, 100, 4.0, TO_DATE('2025-07-19', 'YYYY-MM-DD'));
INSERT INTO Photo_Of VALUES (49.31, -123.1, 4, 1920, 1080, 800, 1.8, TO_DATE('2025-07-22', 'YYYY-MM-DD'));
INSERT INTO Photo_Of VALUES (49.24, -123.15, 5, 1280, 720, 1600, 2.2, TO_DATE('2025-07-23', 'YYYY-MM-DD'));


CREATE TABLE Takes (
    PhotographerID INT,
    PhotoID INT NOT NULL,
    PRIMARY KEY (PhotographerID, PhotoID),
    FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID),
    FOREIGN KEY (PhotoID) REFERENCES Photo_Of(PhotoID)
);

INSERT INTO Takes VALUES (101, 1);
INSERT INTO Takes VALUES (102, 2);
INSERT INTO Takes VALUES (103, 3);
INSERT INTO Takes VALUES (101, 4);
INSERT INTO Takes VALUES (104, 5);

CREATE TABLE LengthElevationTime (
    Length INT NOT NULL,
    Elevation INT NOT NULL,
    EstimatedTime DATE NOT NULL,
    PRIMARY KEY (Length, Elevation)
);

INSERT INTO LengthElevationTime VALUES (5, 200, TO_DATE('01:30:00', 'HH24:MI:SS'));
INSERT INTO LengthElevationTime VALUES (10, 500, TO_DATE('03:00:00', 'HH24:MI:SS'));
INSERT INTO LengthElevationTime VALUES (8, 300, TO_DATE('02:00:00', 'HH24:MI:SS'));
INSERT INTO LengthElevationTime VALUES (12, 800, TO_DATE('04:30:00', 'HH24:MI:SS'));
INSERT INTO LengthElevationTime VALUES (4, 100, TO_DATE('01:00:00', 'HH24:MI:SS'));
INSERT INTO LengthElevationTime VALUES (7, 700, TO_DATE('01:30:00', 'HH24:MI:SS'));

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

INSERT INTO Trail VALUES (1, 'Eagle Bluff', 5, 200, 2);
INSERT INTO Trail VALUES (2, 'Mystic Falls', 10, 500, 4);
INSERT INTO Trail VALUES (3, 'Pine Loop', 8, 300, 3);
INSERT INTO Trail VALUES (4, 'Summit Peak', 12, 800, 5);
INSERT INTO Trail VALUES (5, 'Creekside', 4, 100, 1);

CREATE TABLE Trail_USP (
    TrailID INT NOT NULL,
    TagName VARCHAR2(20) NOT NULL,
    Description VARCHAR2(50) NOT NULL,
    PRIMARY KEY (TrailID, TagName),
    FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

INSERT INTO Trail_USP VALUES (1, 'Scenic', 'Beautiful viewpoints');
INSERT INTO Trail_USP VALUES (2, 'Waterfall', 'Has a waterfall nearby');
INSERT INTO Trail_USP VALUES (3, 'FamilyFriendly', 'Suitable for all ages');
INSERT INTO Trail_USP VALUES (4, 'Challenging', 'Steep and rocky terrain');
INSERT INTO Trail_USP VALUES (5, 'Wildlife', 'Good for animal sightings');

CREATE TABLE Review (
    ReviewID INT PRIMARY KEY,
    Title VARCHAR2(20),
    Body VARCHAR2(500),
    CamperID INT NOT NULL,
    Timestamp TIMESTAMP NOT NULL,
    TrailID INT NOT NULL,
    Score INT,
    UNIQUE (CamperID, TrailID, Timestamp),
    FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

INSERT INTO Review VALUES (
    1, 'Great hike', 'I loved the scenery!', 101,
    TO_TIMESTAMP('2025-07-24 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 1, 5
);
INSERT INTO Review VALUES (
    2, 'Too hard', 'Very steep trail.', 102,
    TO_TIMESTAMP('2025-07-23 10:15:00', 'YYYY-MM-DD HH24:MI:SS'), 4, 3
);
INSERT INTO Review VALUES (
    3, 'Peaceful', 'Quiet and relaxing.', 103,
    TO_TIMESTAMP('2025-07-22 08:45:00', 'YYYY-MM-DD HH24:MI:SS'), 3, 4
);
INSERT INTO Review VALUES (
    4, 'Fun!', 'Good for kids and family.', 104,
    TO_TIMESTAMP('2025-07-21 11:30:00', 'YYYY-MM-DD HH24:MI:SS'), 5, 5
);
INSERT INTO Review VALUES (
    5, 'Wet trail', 'Lots of mud from waterfall.', 105,
    TO_TIMESTAMP('2025-07-20 14:00:00', 'YYYY-MM-DD HH24:MI:SS'), 2, 3
);

CREATE TABLE Hiked_Trail (
    CamperID INT NOT NULL,
    TrailID INT NOT NULL,
    TimeTaken DATE NOT NULL,
    PRIMARY KEY (CamperID, TrailID, TimeTaken),
    FOREIGN KEY (CamperID) REFERENCES Camper(CamperID),
    FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

INSERT INTO Hiked_Trail VALUES (101, 1, TO_DATE('01:20:00', 'HH24:MI:SS'));
INSERT INTO Hiked_Trail VALUES (102, 4, TO_DATE('04:45:00', 'HH24:MI:SS'));
INSERT INTO Hiked_Trail VALUES (103, 3, TO_DATE('02:10:00', 'HH24:MI:SS'));
INSERT INTO Hiked_Trail VALUES (104, 5, TO_DATE('01:00:00', 'HH24:MI:SS'));
INSERT INTO Hiked_Trail VALUES (105, 2, TO_DATE('03:10:00', 'HH24:MI:SS'));

CREATE TABLE Camera (
    CameraID INTEGER PRIMARY KEY,
    Brand VARCHAR2(30) NOT NULL,
    Model VARCHAR2(50) NOT NULL,
    Resolution VARCHAR2(20),
    UNIQUE (Brand, Model)
);

INSERT INTO Camera VALUES (1, 'Canon', 'EOS R5', '45MP');
INSERT INTO Camera VALUES (2, 'Nikon', 'D850', '45.7MP');
INSERT INTO Camera VALUES (3, 'Sony', 'A7R IV', '61MP');
INSERT INTO Camera VALUES (4, 'Fujifilm', 'X-T4', '26.1MP');
INSERT INTO Camera VALUES (5, 'Canon', 'EOS 5D Mark IV', '30.4MP');

CREATE TABLE Photographer (
    PhotographerID INTEGER PRIMARY KEY,
    Name VARCHAR2(50) NOT NULL UNIQUE,
    Experience VARCHAR2(20),
    TrailHiked INTEGER,
    DistanceHiked FLOAT,
    PhoneNumber VARCHAR2(15),
);

INSERT INTO Photographer VALUES (1, 'Alex Thompson', 'Professional', 8, 42.5, '555-1234');
INSERT INTO Photographer VALUES (2, 'Maria Rodriguez', 'Advanced', 6, 31.2, '555-5678');
INSERT INTO Photographer VALUES (3, 'David Kim', 'Intermediate', 4, 19.0, '555-9012');
INSERT INTO Photographer VALUES (4, 'Jennifer Liu', 'Professional', 10, 55.7, '555-3456');
INSERT INTO Photographer VALUES (5, 'Tom Mitchell', 'Beginner', 2, 7.3, '555-7890');

CREATE TABLE Camper (
    CamperID INTEGER PRIMARY KEY,
    Name VARCHAR2(50) NOT NULL UNIQUE,
    TentType VARCHAR2(30),
    TrailHiked INTEGER,
    DistanceHiked FLOAT,
    PhoneNumber VARCHAR2(15),
);

INSERT INTO Camper VALUES (1, 'Steve Adams', 'Backpacking', 5, 24.0, '555-1111');
INSERT INTO Camper VALUES (2, 'Karen White', 'Family', 3, 12.6, '555-2222');
INSERT INTO Camper VALUES (3, 'Paul Brown', 'Ultralight', 6, 29.4, '555-3333');
INSERT INTO Camper VALUES (4, 'Diana Taylor', 'Car Camping', 4, 15.2, '555-4444');
INSERT INTO Camper VALUES (5, 'Mark Johnson', 'Mountaineering', 7, 38.1, '555-5555');

CREATE TABLE Has (
    PhotographerID INTEGER,
    CameraID INTEGER,
    PurchaseDate DATE NOT NULL,
    PRIMARY KEY (PhotographerID, CameraID),
    FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID),
    FOREIGN KEY (CameraID) REFERENCES Camera(CameraID)
);

INSERT INTO Has VALUES (1, 1, TO_DATE('2023-03-15', 'YYYY-MM-DD'));
INSERT INTO Has VALUES (2, 2, TO_DATE('2023-05-20', 'YYYY-MM-DD'));
INSERT INTO Has VALUES (3, 3, TO_DATE('2023-01-10', 'YYYY-MM-DD'));
INSERT INTO Has VALUES (4, 4, TO_DATE('2023-07-05', 'YYYY-MM-DD'));
INSERT INTO Has VALUES (5, 5, TO_DATE('2023-09-12', 'YYYY-MM-DD'));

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

INSERT INTO SleepsAt VALUES (1, 49.31, -123.1, TO_DATE('2024-07-10', 'YYYY-MM-DD'), TO_DATE('2024-07-13', 'YYYY-MM-DD'));
INSERT INTO SleepsAt VALUES (2, 49.24, -123.15, TO_DATE('2024-07-12', 'YYYY-MM-DD'), TO_DATE('2024-07-19', 'YYYY-MM-DD'));
INSERT INTO SleepsAt VALUES (3, 49.2827, -123.1207, TO_DATE('2024-07-08', 'YYYY-MM-DD'), TO_DATE('2024-07-10', 'YYYY-MM-DD'));
INSERT INTO SleepsAt VALUES (4, 49.25, -123.1, TO_DATE('2024-07-15', 'YYYY-MM-DD'), TO_DATE('2024-07-20', 'YYYY-MM-DD'));
INSERT INTO SleepsAt VALUES (5, 49.295, -123.135, TO_DATE('2024-07-18', 'YYYY-MM-DD'), TO_DATE('2024-07-22', 'YYYY-MM-DD'));
