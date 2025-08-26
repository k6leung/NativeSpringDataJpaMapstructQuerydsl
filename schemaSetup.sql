create table test_data (
                           id uuid primary key not null default uuid_generate_v4(),
                           str_val text not null,
                           version int
);

create table test_data_details(
                                  id uuid primary key not null default uuid_generate_v4(),
                                  test_data_id uuid not null,
                                  decimal_val numeric,
                                  version int
);

alter table test_data_details
    add constraint test_data_details_fk
        foreign key (test_data_id)
            references test_data(id);

create index test_data_details_fk_join_indx
    on test_data_details(test_data_id);

create index test_data_str_val_indx
    on test_data(str_val);