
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
                          Name VARCHAR(20) UNIQUE,
                          PRIMARY KEY (Latitude, Longitude)
);

INSERT INTO Location VALUES
                         (49.2827, -123.1207, 'Vancouver'),
                         (49.25, -123.1, 'Stanley Park'),
                         (49.295, -123.135, 'Grouse Mtn Base'),
                         (49.31, -123.1, 'Capilano River'),
                         (49.24, -123.15, 'UBC Forest');

CREATE TABLE TempHumidity_Location (
                                       Temp FLOAT,
                                       Humidity INT,
                                       Latitude FLOAT,
                                       PRIMARY KEY (Temp, Humidity)
);

INSERT INTO TempHumidity_Location VALUES
                                      (22.5, 60, 49.2827),
                                      (20.0, 70, 49.25),
                                      (18.7, 65, 49.295),
                                      (15.3, 80, 49.31),
                                      (25.1, 55, 49.24);

CREATE TABLE IsAt (
                      TrailID INT,
                      Latitude FLOAT,
                      Longitude FLOAT,
                      PRIMARY KEY (TrailID),
                      FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)
);

INSERT INTO IsAt VALUES
                     (1, 49.2827, -123.1207),
                     (2, 49.25, -123.1),
                     (3, 49.295, -123.135),
                     (4, 49.31, -123.1),
                     (5, 49.24, -123.15);

CREATE TABLE Weather_Info (
                              WeatherID INT,
                              Longitude FLOAT,
                              Temp FLOAT,
                              Humidity INT,
                              Time TIME,
                              PRIMARY KEY (WeatherID),
                              FOREIGN KEY (Temp, Humidity) REFERENCES TempHumidity_Location(Temp, Humidity)
);

INSERT INTO Weather_Info VALUES
                             (1, -123.1207, 22.5, 60, '10:00:00'),
                             (2, -123.1, 20.0, 70, '11:30:00'),
                             (3, -123.135, 18.7, 65, '12:15:00'),
                             (4, -123.1, 15.3, 80, '13:45:00'),
                             (5, -123.15, 25.1, 55, '09:00:00');

CREATE TABLE Photo_Of (
                          Latitude FLOAT,
                          Longitude FLOAT,
                          PhotoID INT,
                          ResX INT,
                          ResY INT,
                          ISO INT,
                          f_value FLOAT,
                          UploadDate DATE,
                          PRIMARY KEY (PhotoID),
                          FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)
);

INSERT INTO Photo_Of VALUES
                         (49.2827, -123.1207, 1, 1920, 1080, 200, 2.8, '2025-07-20'),
                         (49.25, -123.1, 2, 2560, 1440, 400, 3.5, '2025-07-21'),
                         (49.295, -123.135, 3, 3840, 2160, 100, 4.0, '2025-07-19'),
                         (49.31, -123.1, 4, 1920, 1080, 800, 1.8, '2025-07-22'),
                         (49.24, -123.15, 5, 1280, 720, 1600, 2.2, '2025-07-23');

CREATE TABLE Takes (
                       UserID INT,
                       PhotoID INT NOT NULL,
                       PRIMARY KEY (UserID, PhotoID),
                       FOREIGN KEY (UserID) REFERENCES User(UserID),
                       FOREIGN KEY (PhotoID) REFERENCES Photo_Of(PhotoID)
);

INSERT INTO Takes VALUES
                      (101, 1),
                      (102, 2),
                      (103, 3),
                      (101, 4),
                      (104, 5);

CREATE TABLE LengthElevationTime (
                                     Length INT NOT NULL,
                                     Elevation INT NOT NULL,
                                     EstimatedTime TIME NOT NULL,
                                     PRIMARY KEY (Length, Elevation)
);

INSERT INTO LengthElevationTime VALUES
                                    (5, 200, '01:30:00'),
                                    (10, 500, '03:00:00'),
                                    (8, 300, '02:00:00'),
                                    (12, 800, '04:30:00'),
                                    (4, 100, '01:00:00');

CREATE TABLE Trail (
                       TrailID INT NOT NULL,
                       Name VARCHAR(20) NOT NULL,
                       Length INT NOT NULL,
                       Elevation INT NOT NULL,
                       Difficulty INT,
                       PRIMARY KEY (TrailID),
                       UNIQUE (Name),
                       FOREIGN KEY (Length, Elevation) REFERENCES LengthElevationTime(Length, Elevation)
);

INSERT INTO Trail VALUES
                      (1, 'Eagle Bluff', 5, 200, 2),
                      (2, 'Mystic Falls', 10, 500, 4),
                      (3, 'Pine Loop', 8, 300, 3),
                      (4, 'Summit Peak', 12, 800, 5),
                      (5, 'Creekside', 4, 100, 1);

CREATE TABLE Trail_USP (
                           TrailID INT NOT NULL,
                           TagName VARCHAR(20) NOT NULL,
                           Description VARCHAR(50) NOT NULL,
                           PRIMARY KEY (TrailID, TagName),
                           FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

INSERT INTO Trail_USP VALUES
                          (1, 'Scenic', 'Beautiful viewpoints'),
                          (2, 'Waterfall', 'Has a waterfall nearby'),
                          (3, 'FamilyFriendly', 'Suitable for all ages'),
                          (4, 'Challenging', 'Steep and rocky terrain'),
                          (5, 'Wildlife', 'Good for animal sightings');

CREATE TABLE Review (
                        ReviewID INT PRIMARY KEY,
                        Title VARCHAR(20),
                        Body VARCHAR(500),
                        UserID INT NOT NULL,
                        Timestamp TIMESTAMP NOT NULL,
                        TrailID INT NOT NULL,
                        Score INT,
                        UNIQUE (UserID, TrailID, Timestamp),
                        FOREIGN KEY (UserID) REFERENCES User(UserID),
                        FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

INSERT INTO Review VALUES
                       (1, 'Great hike', 'I loved the scenery!', 101, '2025-07-24 09:00:00', 1, 5),
                       (2, 'Too hard', 'Very steep trail.', 102, '2025-07-23 10:15:00', 4, 3),
                       (3, 'Peaceful', 'Quiet and relaxing.', 103, '2025-07-22 08:45:00', 3, 4),
                       (4, 'Fun!', 'Good for kids and family.', 104, '2025-07-21 11:30:00', 5, 5),
                       (5, 'Wet trail', 'Lots of mud from waterfall.', 105, '2025-07-20 14:00:00', 2, 3);

CREATE TABLE Hiked_Trail (
                             UserID INT NOT NULL,
                             TrailID INT NOT NULL,
                             TimeTaken TIME NOT NULL,
                             PRIMARY KEY (UserID, TrailID, TimeTaken),
                             FOREIGN KEY (UserID) REFERENCES User(UserID),
                             FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)
);

INSERT INTO Hiked_Trail VALUES
                            (101, 1, '01:20:00'),
                            (102, 4, '04:45:00'),
                            (103, 3, '02:10:00'),
                            (104, 5, '01:00:00'),
                            (105, 2, '03:10:00');

CREATE TABLE Camera (
                        CameraID INTEGER PRIMARY KEY,
                        Brand VARCHAR(30) NOT NULL,
                        Model VARCHAR(50) NOT NULL,
                        Resolution VARCHAR(20),
                        UNIQUE(Brand, Model)
);

INSERT INTO Camera VALUES
                       (1, 'Canon', 'EOS R5', '45MP'),
                       (2, 'Nikon', 'D850', '45.7MP'),
                       (3, 'Sony', 'A7R IV', '61MP'),
                       (4, 'Fujifilm', 'X-T4', '26.1MP'),
                       (5, 'Canon', 'EOS 5D Mark IV', '30.4MP');

CREATE TABLE Photographer (
                              PhotographerID INTEGER PRIMARY KEY,
                              Name VARCHAR(50) NOT NULL UNIQUE,
                              Experience VARCHAR(20)
);

INSERT INTO Photographer VALUES
                             (1, 'Alex Thompson', 'Professional'),
                             (2, 'Maria Rodriguez', 'Advanced'),
                             (3, 'David Kim', 'Intermediate'),
                             (4, 'Jennifer Liu', 'Professional'),
                             (5, 'Tom Mitchell', 'Beginner');

CREATE TABLE Camper (
                        CamperID INTEGER PRIMARY KEY,
                        Name VARCHAR(50) NOT NULL UNIQUE,
                        TentType VARCHAR(30),
                        FOREIGN KEY (TentType) REFERENCES TentPreferences(TentType)
);

INSERT INTO Camper VALUES
                       (1, 'Steve Adams', 'Backpacking'),
                       (2, 'Karen White', 'Family'),
                       (3, 'Paul Brown', 'Ultralight'),
                       (4, 'Diana Taylor', 'Car Camping'),
                       (5, 'Mark Johnson', 'Mountaineering');

CREATE TABLE Has (
                     PhotographerID INTEGER,
                     CameraID INTEGER,
                     PurchaseDate DATE NOT NULL,
                     PRIMARY KEY (PhotographerID, CameraID),
                     FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID),
                     FOREIGN KEY (CameraID) REFERENCES Camera(CameraID)
);

INSERT INTO Has VALUES
                    (1, 1, '2023-03-15'),
                    (2, 2, '2023-05-20'),
                    (3, 3, '2023-01-10'),
                    (4, 4, '2023-07-05'),
                    (5, 5, '2023-09-12');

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

INSERT INTO SleepsAt VALUES
                         (1, 49.31, -123.1, '2024-07-10', '2024-07-13'),
                         (2, 49.24, -123.15, '2024-07-12', '2024-07-19'),
                         (3, 49.2827, -123.1207, '2024-07-08', '2024-07-10'),
                         (4, 49.25, -123.1, '2024-07-15', '2024-07-20'),
                         (5, 49.295, -123.135, '2024-07-18', '2024-07-22');
