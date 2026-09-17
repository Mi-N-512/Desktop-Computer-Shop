package Data;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class storeUsers
{

    private DBConnect db; //Object of dbManager class called db

    private List<User> userList = new ArrayList(); // an ArrayList is a replacement for a normal 
    //array due to it having an unspecific number of blocks 

    public storeUsers() throws SQLException
    {
        db = new DBConnect();
        getUserList("SELECT * FROM Users");
    }

    ////Getter/accessor method
    public void getUserList(String sql) throws SQLException
    {
        ResultSet rs = db.query(sql);
        userList.clear();
        while (rs.next())
        {
            User temp = new User(rs.getString("Username"), rs.getString("FirstName"), rs.getString("LastName"), rs.getString("Email"), rs.getString("PhoneNum"), rs.getString("Password"), rs.getBoolean("Admin"));
            userList.add(temp);
        }
        rs.close();
    }

    public User searchUser(String username) throws SQLException // allows access to a specific user
    {
        for (int i = 0; i < userList.size(); i++)
        {
            if (userList.get(i).getUsername().equals(username))
            {
                return userList.get(i);
            }
        }
        return null;
    }

    public void newUser(String Username, String FN, String LN, String Email, String PN, String Address, String Password) // creates new user, inserts user data into secondary storage
    {
        boolean in = db.insert("INSERT INTO Users VALUES ('" + Username + "', '" + FN + "', '" + LN + "', '" + Email + "', '" + Address + "', '" + Password + "', " + false + ")");
    }
//Getter/accessor method
    public List<User> getUserList()
    {
        return userList;
    }
    
    
}
