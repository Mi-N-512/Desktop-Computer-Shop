package Data;

public class User
{
//delaring variables
    private String Username, FirstName, LastName, Email, PhoneNum, Password;
    private boolean isAdmin;

    //constuctor
    public User(String Username, String FirstName, String LastName, String Email, String PhoneNum, String Password, boolean isAdmin)
    {
        this.Username = Username;
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.Email = Email;
        this.PhoneNum = PhoneNum;
        this.Password = Password;
        this.isAdmin = isAdmin;
    }
//Getter/accessor method
    public String getUsername()
    {
        return Username;
    }
//Setter/mutator method
    public void setUsername(String Username)
    {
        this.Username = Username;
    }
//Getter/accessor method
    public String getFirstName()
    {
        return FirstName;
    }
//Setter/mutator method
    public void setFirstName(String FirstName)
    {
        this.FirstName = FirstName;
    }
//Getter/accessor method
    public String getLastName()
    {
        return LastName;
    }
//Setter/mutator method
    public void setLastName(String LastName)
    {
        this.LastName = LastName;
    }
//Getter/accessor method
    public String getEmail()
    {
        return Email;
    }
//Setter/mutator method
    public void setEmail(String Email)
    {
        this.Email = Email;
    }
//Getter/accessor method
    public String getPhoneNum()
    {
        return PhoneNum;
    }
//Setter/mutator method
    public void setPhoneNum(String PhoneNum)
    {
        this.PhoneNum = PhoneNum;
    }
//Getter/accessor method
    public String getPassword()
    {
        return Password;
    }
//Setter/mutator method
    public void setPassword(String Password)
    {
        this.Password = Password;
    }
// if user is admin
    public boolean IsAdmin()
    {
        return isAdmin;
    }
//Setter/mutator method
    public void setIsAdmin(boolean isAdmin)
    {
        this.isAdmin = isAdmin;
    }
//to string method
    @Override
    public String toString()
    {
        return super.toString();
    }

}
