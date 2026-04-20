-- Создание таблиц (если нужно)
CREATE TABLE IF NOT EXISTS locations (
                                         id BIGSERIAL PRIMARY KEY,
                                         name VARCHAR(255) NOT NULL,
                                         description TEXT,
                                         altitude DOUBLE PRECISION,
                                         latitude DOUBLE PRECISION,
                                         longitude DOUBLE PRECISION,
                                         amenities TEXT,
                                         partner VARCHAR(255),
                                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                         updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS experiences (
                                           id BIGSERIAL PRIMARY KEY,
                                           name VARCHAR(255) NOT NULL,
                                           description TEXT,
                                           full_description TEXT,
                                           price DECIMAL(10,2),
                                           currency VARCHAR(3),
                                           original_price DECIMAL(10,2),
                                           rating DECIMAL(3,2),
                                           review_count INTEGER,
                                           duration_hours INTEGER,
                                           distance_km DECIMAL(10,2),
                                           max_guests INTEGER,
                                           image_url VARCHAR(500),
                                           badges TEXT,
                                           category VARCHAR(100),
                                           duration_type VARCHAR(50),
                                           location_area VARCHAR(255),
                                           availability VARCHAR(50),
                                           tags TEXT,
                                           highlights TEXT,
                                           what_to_bring TEXT,
                                           whats_included TEXT,
                                           meeting_point_description TEXT,
                                           meeting_point_latitude DOUBLE PRECISION,
                                           meeting_point_longitude DOUBLE PRECISION,
                                           cancellation_policy TEXT,
                                           available_today BOOLEAN,
                                           instant_confirmation BOOLEAN,
                                           certified_guides BOOLEAN,
                                           official_partner VARCHAR(255),
                                           discount_percent INTEGER,
                                           photos TEXT,
                                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                           updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Вставка тестовых данных (минимум)
INSERT INTO locations (name, description, altitude, latitude, longitude, amenities, partner)
VALUES ('Song Kul Lake', 'Beautiful alpine lake', 3016, 41.85, 75.15, '["wifi","coffee"]', 'Nomad Core')
ON CONFLICT DO NOTHING;