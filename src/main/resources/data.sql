CREATE TABLE IF NOT EXISTS hose_size (
  id          BIGSERIAL PRIMARY KEY,
  fraction    VARCHAR(10) NOT NULL,
  dash_size   VARCHAR(5)  NOT NULL,
  mm_nominal  NUMERIC(6,2) NOT NULL,
  mm_min      NUMERIC(6,2) NOT NULL,
  mm_max      NUMERIC(6,2) NOT NULL,
  description VARCHAR(100),
  created_at  TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS machine (
  id    BIGSERIAL PRIMARY KEY,
  brand VARCHAR(50) NOT NULL,
  model VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS search_log (
  id           BIGSERIAL PRIMARY KEY,
  mm_searched  NUMERIC(6,2),
  result_found BOOLEAN,
  searched_at  TIMESTAMP DEFAULT NOW()
);

-- Bitolas SAE J517 / ISO 1436
INSERT INTO hose_size (fraction,dash_size,mm_nominal,mm_min,mm_max,description)
  VALUES
  ('3/16"','-3', 4.8, 4.0,  5.5, 'Piloto/controle'),
  ('1/4"', '-4', 6.4, 5.5,  7.5, 'Piloto/retorno'),
  ('5/16"','-5', 7.9, 7.0,  9.0, 'Pressao media'),
  ('3/8"', '-6', 9.5, 9.0, 11.0, 'Servico padrao'),
  ('1/2"', '-8',12.7,11.5, 13.5, 'Alta pressao'),
  ('5/8"','-10',15.9,14.5, 17.0, 'Retorno/succao'),
  ('3/4"','-12',19.1,17.5, 20.5, 'Succao/retorno'),
  ('1"',  '-16',25.4,23.0, 26.5, 'Succao principal'),
  ('1 1/4"','-20',31.8,29.0,33.0,'Succao grande'),
  ('1 1/2"','-24',38.1,35.0,39.5,'Retorno principal'),
  ('2"',  '-32',50.8,47.0, 52.0, 'Retorno/tanque');

-- Maquinas JLG e Genie
INSERT INTO machine (brand,model) VALUES
  ('JLG','450AJ'),('JLG','600AJ'),('JLG','800AJ'),('JLG','1250AJP'),
  ('JLG','3246ES'),('JLG','4046ES'),('JLG','G6-42A'),
  ('Genie','Z-45/25J'),('Genie','Z-60/37FE'),('Genie','S-60'),
  ('Genie','GS-3246'),('Genie','GTH-636');
