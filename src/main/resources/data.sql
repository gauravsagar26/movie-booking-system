-- 🎭 THEATRES
INSERT INTO theatre(id, name, city) VALUES
(1, 'PVR Forum', 'Bangalore'),
(2, 'INOX Garuda', 'Bangalore'),
(3, 'Cinepolis', 'Hyderabad');

-- 🎬 MOVIES
INSERT INTO movie(id, name, language, genre) VALUES
(1, 'Avengers', 'English', 'Action'),
(2, 'KGF 2', 'Kannada', 'Action'),
(3, 'Inception', 'English', 'Sci-Fi');

-- 🎥 SHOWS (multiple dates & timings)
INSERT INTO show(id, movie_id, theatre_id, show_time) VALUES
-- Bangalore - PVR
(1, 1, 1, '2026-04-15T10:00:00'),
(2, 1, 1, '2026-04-15T18:00:00'),
(3, 2, 1, '2026-04-16T14:00:00'),

-- Bangalore - INOX
(4, 1, 2, '2026-04-15T12:00:00'),
(5, 3, 2, '2026-04-15T20:00:00'),

-- Hyderabad - Cinepolis
(6, 2, 3, '2026-04-15T16:00:00'),
(7, 3, 3, '2026-04-16T19:00:00');

-- 💺 SEATS (for multiple shows)
INSERT INTO seat(id, show_id, seat_number, booked) VALUES
-- Show 1
(1,1,'A1',false),
(2,1,'A2',false),
(3,1,'A3',false),

-- Show 2
(4,2,'A1',false),
(5,2,'A2',false),
(6,2,'A3',false),

-- Show 3
(7,3,'A1',false),
(8,3,'A2',false),
(9,3,'A3',false),

-- Show 4
(10,4,'A1',false),
(11,4,'A2',false),
(12,4,'A3',false),

-- Show 5
(13,5,'A1',false),
(14,5,'A2',false),
(15,5,'A3',false),

-- Show 6
(16,6,'A1',false),
(17,6,'A2',false),
(18,6,'A3',false),

-- Show 7
(19,7,'A1',false),
(20,7,'A2',false),
(21,7,'A3',false);