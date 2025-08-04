
package ca.ubc.cs304.database;

import ca.ubc.cs304.model.*;
import java.sql.*;
import java.util.List;

public class InsertOps {
    private Connection connection;

    public InsertOps(Connection connection) {
        this.connection = connection;
    }

    public boolean insertTrail(Trail trail) {
        return false;
    }
    

    public boolean insertCamper(Camper camper) {
        return false;
    }
    
    public boolean insertReview(Review review) {
        return false;
    }
    
    public boolean insertLocation(Location location) {
        return false;
    }
    
    public int insertTrailsBatch(List<Trail> trails) {
        return 0;
    }
}