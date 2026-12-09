CREATE TABLE shop (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    opening_hours VARCHAR(255),
    merchant_id UUID
);

INSERT INTO shop (name, address, opening_hours) VALUES
('Méert', '25-27 Rue Esquermoise, 59000 Lille', 'Lundi 14H00-19H00 , Mardi-Samedi 10H00-19h30, Dimanche 9h-19h'),
('Philippe Olivier', '3 Rue du Curé Saint-Étienne, 59000 Lille', 'Mardi-Samedi 9h-19h45'),
('el MARKET', '128 Rue Léon Gambetta, 59000 Lille', 'Lundi-Samedi 10h-19h'),
('monFleuriste', 'Rue du Molinel, 59000 Lille', 'Mardi-Dimanche 10h-19h30');