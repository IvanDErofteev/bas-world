CREATE TABLE browsers (
                          browser_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(255),
                          version VARCHAR(255),
                          viewport_width BIGINT,
                          viewport_height BIGINT,
                          language VARCHAR(255),
                          cookies_enabled BOOLEAN,
                          javascript_enabled BOOLEAN,
                          do_not_track_enabled BOOLEAN
);

CREATE TABLE devices (
                         device_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         type VARCHAR(255),
                         vendor VARCHAR(255),
                         model VARCHAR(255),
                         screen_width BIGINT,
                         screen_height BIGINT
);

CREATE TABLE engines (
                         engine_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(255),
                         version VARCHAR(255)
);

CREATE TABLE geolocations (
                              geolocation_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              latitude VARCHAR(255),
                              longitude VARCHAR(255),
                              country VARCHAR(255),
                              region VARCHAR(255),
                              city VARCHAR(255)
);

CREATE TABLE operating_systems (
                                   os_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                   name VARCHAR(255),
                                   version VARCHAR(255)
);

CREATE TABLE users (
                       user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       user_email VARCHAR(255),
                       person_id BIGINT,
                       person_email VARCHAR(255),
                       company_id BIGINT,
                       company_name VARCHAR(255)
);

CREATE TABLE sessions (
                          session_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          browser_id BIGINT,
                          user_id BIGINT,
                          os_id BIGINT,
                          device_id BIGINT,
                          engine_id BIGINT,
                          geolocation_id BIGINT,
                          referer VARCHAR(255),
                          utm_source VARCHAR(255),
                          utm_medium VARCHAR(255),
                          utm_campaign VARCHAR(255),
                          utm_term VARCHAR(255),
                          utm_content VARCHAR(255),
                          google_click_id VARCHAR(255),
                          bing_click_id VARCHAR(255),
                          facebook_click_id VARCHAR(255),
                          linkedin_click_id VARCHAR(255),
                          CONSTRAINT fk_session_browser FOREIGN KEY (browser_id) REFERENCES browsers(browser_id) ON DELETE CASCADE,
                          CONSTRAINT fk_session_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
                          CONSTRAINT fk_session_os FOREIGN KEY (os_id) REFERENCES operating_systems(os_id) ON DELETE CASCADE,
                          CONSTRAINT fk_session_device FOREIGN KEY (device_id) REFERENCES devices(device_id) ON DELETE CASCADE,
                          CONSTRAINT fk_session_engine FOREIGN KEY (engine_id) REFERENCES engines(engine_id) ON DELETE CASCADE,
                          CONSTRAINT fk_session_geolocation FOREIGN KEY (geolocation_id) REFERENCES geolocations(geolocation_id) ON DELETE CASCADE
);

CREATE TABLE pages (
                       page_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       title VARCHAR(255),
                       url VARCHAR(2048),
                       canonical_url VARCHAR(2048),
                       design_size VARCHAR(255)
);

CREATE TABLE events (
                        event_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        session_id BIGINT,
                        page_id BIGINT,
                        event_name VARCHAR(255),
                        event_type VARCHAR(255),
                        event_subtype VARCHAR(255),
                        timestamp DATETIME,
                        CONSTRAINT fk_event_session FOREIGN KEY (session_id) REFERENCES sessions(session_id) ON DELETE CASCADE,
                        CONSTRAINT fk_event_page FOREIGN KEY (page_id) REFERENCES pages(page_id) ON DELETE CASCADE
);

CREATE TABLE items (
                       item_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(255),
                       brand VARCHAR(255),
                       affiliation VARCHAR(255),
                       category VARCHAR(255),
                       category2 VARCHAR(255),
                       variant VARCHAR(255),
                       list_id VARCHAR(255),
                       list_name VARCHAR(255),
                       item_index BIGINT,
                       price DOUBLE,
                       quantity BIGINT
);

CREATE TABLE event_items (
    event_id BIGINT,
    item_id BIGINT,
    PRIMARY KEY (event_id, item_id),
    CONSTRAINT fk_event_items_event FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE,
    CONSTRAINT fk_event_items_item FOREIGN KEY (item_id) REFERENCES items(item_id) ON DELETE CASCADE
);
