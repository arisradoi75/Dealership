-- O rezervare este ori pentru o mașină, ori pentru o motocicletă.
alter table bookings alter column car_id drop not null;
alter table bookings add column motorcycle_id bigint references motorcycles (id);
alter table bookings add constraint booking_one_vehicle check ((car_id is null) <> (motorcycle_id is null));
