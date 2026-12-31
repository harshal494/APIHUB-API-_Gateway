CREATE TABLE route_header_rule (
                                    id BIGINT NOT NULL AUTO_INCREMENT,
                                    route_pk BIGINT NOT NULL,
                                    direction VARCHAR(20) NOT NULL,
                                    action VARCHAR(20) NOT NULL,
                                    header_name VARCHAR(200) NOT NULL,
                                    header_value VARCHAR(2000),
                                    created_at DATETIME(6) NOT NULL,
                                    updated_at DATETIME(6) NOT NULL,
                                    CONSTRAINT pk_route_header_rule PRIMARY KEY (id),
                                    CONSTRAINT fk_route_header_rule_route FOREIGN KEY (route_pk) REFERENCES api_routes (id) ON DELETE CASCADE
);