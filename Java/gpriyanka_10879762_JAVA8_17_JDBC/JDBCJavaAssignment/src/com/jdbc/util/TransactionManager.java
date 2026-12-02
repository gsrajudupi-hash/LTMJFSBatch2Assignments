package com.jdbc.util;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Central place for connection and transaction handling. Every connection is
 * closed by try-with-resources; every SQLException is translated.
 */
public final class TransactionManager {

	private TransactionManager() {
	}

	/** Runs work in auto-commit mode (single statements, reads). */
	public static <T> T execute(SqlFunction<T> work) {
		try (Connection c = DBConnection.getConnection()) {
			return work.apply(c);
		} catch (SQLException e) {
			throw SqlErrorTranslator.toServiceException(e);
		}
	}

	/** Runs work as ONE transaction: commit on success, rollback on any failure. */
	public static <T> T inTransaction(SqlFunction<T> work) {
		try (Connection c = DBConnection.getConnection()) {
			c.setAutoCommit(false);
			try {
				T result = work.apply(c);
				c.commit();
				return result;
			} catch (SQLException | RuntimeException ex) {
				rollbackQuietly(c);
				throw ex;
			}
		} catch (SQLException e) {
			throw SqlErrorTranslator.toServiceException(e);
		}
	}

	private static void rollbackQuietly(Connection c) {
		try {
			c.rollback();
		} catch (SQLException ignored) {
			// connection is being discarded anyway
		}
	}
}
