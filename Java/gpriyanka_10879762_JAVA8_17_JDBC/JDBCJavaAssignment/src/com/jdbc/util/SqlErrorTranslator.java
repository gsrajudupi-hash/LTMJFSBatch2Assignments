package com.jdbc.util;

import java.sql.SQLException;

import com.jdbc.exception.ServiceException;

/**
 * Converts low-level MySQL error codes into messages a console user can
 * understand.
 */
public final class SqlErrorTranslator {

	private SqlErrorTranslator() {
	}

	public static ServiceException toServiceException(SQLException e) {
		return new ServiceException(friendlyMessage(e), e);
	}

	public static String friendlyMessage(SQLException e) {
		// BatchUpdateException may carry the real MySQL error as its cause.
		SQLException root = (e.getErrorCode() == 0 && e.getCause() instanceof SQLException inner) ? inner : e;
		String state = root.getSQLState() == null ? "" : root.getSQLState();

		return switch (root.getErrorCode()) {
		case 1045 -> "Invalid database credentials. Check db.user / db.password in db.properties.";
		case 1049 -> "Database not found. Make sure 'foodDeliveryDB' exists (run your schema script first).";
		case 1146 -> "A required table is missing. Run your schema script first.";
		case 1062 -> "Duplicate value: a record with the same unique key (e.g. email / mobile / name) already exists.";
		case 1451 -> "Cannot delete or update: other records still reference this record (foreign-key constraint).";
		case 1452 ->
			"Foreign-key violation: a referenced record (customer / restaurant / item / address ...) does not exist.";
		case 3819 -> "Check constraint violated: a value is outside the allowed range or format.";
		case 1048 -> "A mandatory column was left empty (NOT NULL violation).";
		case 1064 -> "SQL syntax error in the query.";
		case 1054 -> "Unknown column in the query.";
		case 1265, 1366, 1292 -> "Invalid value for a column (wrong data type or not an allowed ENUM value).";
		case 1406 -> "A value is too long for its column.";
		case 1305 -> "Stored procedure not found. Run sql/02_stored_procedures.sql first.";
		case 1644 -> "Business rule: " + root.getMessage();
		default -> state.startsWith("08")
				? "Database unavailable. Check that MySQL is running and the host/port in db.url are correct."
				: "Database error [code " + root.getErrorCode() + ", SQLState " + state + "].";
		};
	}
}
