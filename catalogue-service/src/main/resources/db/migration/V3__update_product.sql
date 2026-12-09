DROP TABLE product;

CREATE TABLE product (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    price DOUBLE PRECISION NOT NULL,
    stock INTEGER NOT NULL,
    shop_id UUID NOT NULL REFERENCES shop(id)
);

INSERT INTO product (name, description, price, stock, shop_id) VALUES
('Gaufres à la vanille', 'Pâtisserie briochée garnie à la vanille, vous entraînera avec délices au pays de la douce gourmandise.', 30.33, 25, (SELECT id FROM shop WHERE name = 'Méert')),
('Maroilles Fermier AOP', 'Un Maroilles fermier de garde, affiné environ 100 jours : une pièce de musée !', 14.70, 50, (SELECT id FROM shop WHERE name = 'Philippe Olivier')),
('HindBag', 'Le sac banane Olivia de HINDBAG adopte une teinte bleu marine sobre et intemporelle, facile à associer au quotidien.', 49.00, 10, (SELECT id FROM shop WHERE name = 'el MARKET')),
('Bouquet rose rouge', 'Nos bouquets sont uniques et réalisés à partir de fleurs fraîches de saisons. Le bouquet en présentation est au format XL', 45.00, 4, (SELECT id FROM shop WHERE name = 'monFleuriste'));