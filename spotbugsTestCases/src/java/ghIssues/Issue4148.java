package ghIssues;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Issue4148 {

    public void leakPreparedCall(Connection connection) throws SQLException {
        connection.prepareCall("call example()");
    }

    public void leakPreparedCallWithResultSetType(Connection connection) throws SQLException {
        connection.prepareCall("call example()", ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
    }

    public void leakPreparedCallWithHoldability(Connection connection) throws SQLException {
        connection.prepareCall("call example()", ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY,
                ResultSet.CLOSE_CURSORS_AT_COMMIT);
    }

    public void closePreparedCall(Connection connection) throws SQLException {
        try (CallableStatement statement = connection.prepareCall("call example()")) {
            statement.execute();
        }
    }
}
