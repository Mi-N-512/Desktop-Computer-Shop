package Data;

//imports required
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class storeComputers
{
     private DBConnect db; //Object of dbManager class called db

    private List<Computer> compList = new ArrayList(); // an ArrayList is a replacement for a normal 
    //array due to it having an unspecific number of blocks 

    public storeComputers() throws SQLException
    {
        db = new DBConnect();
        getCompList("SELECT * FROM Computertbl");
    }
    
     public void getCompList(String sql) throws SQLException
    {
        ResultSet rs = db.query(sql);
        compList.clear();
        while (rs.next())
        {
            Computer temp = new Computer(rs.getString("Type"), rs.getInt("StartPrice"), rs.getInt("IncreaseFactor"));
            compList.add(temp);
        }
        rs.close();
    }
     
        public Computer searchComp(String type) throws SQLException // allows access to a specific user
    {
        for (int i = 0; i < compList.size(); i++)
        {
            if (compList.get(i).getType().equals(type))
            {
                return compList.get(i);
            }
        }
        return null;
    }
    
    
}
