
ALTER TABLE ticket_tiers
ADD COLUMN reserved_quantity INTEGER NOT NULL DEFAULT 0,
ADD COLUMN sold_quantity INTEGER NOT NULL DEFAULT 0;

ALTER TABLE ticket_tiers
ADD CONSTRAINT chk_ticket_tier_quantities
CHECK (
    reserved_quantity >= 0
    AND sold_quantity >= 0
    AND reserved_quantity + sold_quantity <= capacity
);
