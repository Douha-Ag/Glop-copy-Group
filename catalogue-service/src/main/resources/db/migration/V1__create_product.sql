create TABLE product (

    id BIGSERIAL primary key  ,
    name varchar (100) not null ,
    description varchar (500),
    price numeric (10,2) not null ,
    shop varchar (100) not null,
    stock integer not null

);

insert into product(name, description, price, shop, stock) values
                                                               ('Gaufres à la vanille','Pâtisserie briochée garnie à la vanille, vous entraînera avec délices au pays de la douce gourmandise.',30.33,'Méert',25),
                                                               ('Maroilles Fermier AOP','Un Maroilles fermier de garde, affiné environ 100 jours : une pièce de musée !',14.70,'Philipe Olivier',50),
                                                               ('HindBag','Le sac banane Olivia de HINDBAG adopte une teinte bleu marine sobre et intemporelle, facile à associer au quotidien.',49.00,'el MARKET',10),
                                                               ('Bouquet rose rouge','Nos bouquets sont uniques et réalisés à partir de fleurs fraîches de saisons. Le bouquet en présentation est au format XL  ',45.00,'monFleuriste',4);


