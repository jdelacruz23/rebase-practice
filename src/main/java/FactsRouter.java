import java.sql.SQLException;

class FactsRouter {

    private final FactDatabase database;

    FactsRouter(FactDatabase database) {
        this.database = database;
    }

    Response route(String method, String path, String body) throws SQLException {
        if (method.equals("GET") && path.equals("/facts/count")) {
            return new Response(200, new FactCount(database.countFacts()), null);
        }
        // The other routes are left out of this practice repository.
        return new Response(404, new ErrorBody("not found"), null);
    }
}
