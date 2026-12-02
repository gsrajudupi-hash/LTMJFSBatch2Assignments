package com.jdbc.util;

import java.sql.Connection;
import java.sql.SQLException;

/** A unit of JDBC work that runs on a supplied Connection. */
@FunctionalInterface
public interface SqlFunction<T> {
	T apply(Connection connection) throws SQLException;
}
