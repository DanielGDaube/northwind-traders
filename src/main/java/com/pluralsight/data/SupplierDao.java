package com.pluralsight.data;

import javax.sql.DataSource;

public class SupplierDao {
    private final DataSource dataSource;

    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }
}
