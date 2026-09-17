package Data;
//imports requuired for code
//code courtesy of H V
import java.sql.SQLException;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class Validation // class to validate data inputted to create user, in signup screen
{

    private storeUsers u;

    public Validation() throws SQLException
    {
        u = new storeUsers();
    }

    public boolean isInteger(String value) // validates if input is an integer
    {
        boolean valid = false;
        if (value.isEmpty())
        {
            JOptionPane.showMessageDialog(null, "Please Input A Quantity", "Error", JOptionPane.ERROR_MESSAGE);
            return valid;
        } else
        {

            try
            {
                int n = Integer.parseInt(value);
                valid = true;
            } catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, value + " Is Not An Integer", "Error", JOptionPane.ERROR_MESSAGE);
                valid = false;
            }
        }

        return valid;
    }

    public boolean isName(String value) // validates if input is a name 
    {
        boolean valid = true;
        if (value.isEmpty())
        {
            valid = false;
            return valid;
        }
        for (int i = 0; i < value.length(); i++)
        {
            if (!(Character.isLetter(value.charAt(i))))
            {
                valid = false;
                return valid;
            }

        }
        return valid;
    }

    public boolean isEmail(String value) // checks if input is a valid email
    {
        String pattern = "^([a-zA-Z0-9_\\-\\.]+)@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.)|(([a-zA-Z0-9\\-]+\\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\\]?)$"; // from https://www.baeldung.com/java-email-validation-regex
        return Pattern.compile(pattern).matcher(value).matches();
    }

    public int validUsername(String value) throws SQLException // checks if input meets username specifications
    {
        if (value.length() >= 4)
        {
            for (int i = 0; i < value.length(); i++)
            {
                if (Character.isLetter(value.charAt(i)) || Character.isDigit(value.charAt(i)) || value.charAt(i) == '_' || value.charAt(i) == '.' || value.charAt(i) == '-')
                {
                } else
                {
                    return 1; // "Only Letters, Numbers, -, _ And . Are Allowed!"
                }
            }
        } else
        {
            return 0; // "The User Name Is Too Short!"
        }

        if (u.searchUser(value) == null)
        {
            return 3;
        } else
        {
            return 2; //"Username Already Taken!"
        }

    }

    public boolean isCellphoneNumber(String value) // validtaes if is cellphone number
    {
        try
        {
            double n = Double.parseDouble(value);
            if (value.length() == 10)
            {
                return n > 0;
            } else
            {
                return false;
            }
        } catch (Exception e)
        {
            return false;
        }

    }

    public boolean isAddress(String value) // validatates if input is address
    {
        boolean valid = true;
        if (value.isEmpty())
        {
            valid = false;
            return valid;
        }
        for (int i = 0; i < value.length(); i++)
        {
            if (!(Character.isLetter(value.charAt(i)) || Character.isDigit(value.charAt(i)) || value.charAt(i) == ' '))
            {
                valid = false;
                return valid;
            }

        }
        return valid;
    }

    public int isPassword(String value) // checks if input meets password specifications
    {
        int counter = 0;

        if (value.length() >= 9)
        {
            if (Character.isUpperCase(value.charAt(0)))
            {
                for (int i = 0; i < value.length(); i++)
                {
                    if (!(Character.isLetter(value.charAt(i)) || Character.isDigit(value.charAt(i))))
                    {
                        return 2; // "Only Letters and Numbers are Allowed!"
                    }
                    if (Character.isDigit(value.charAt(i)))
                    {
                        counter++;
                    }
                }

            } else
            {
                return 1; // "First Character Must Be A Capital Letter!"
            }
        } else
        {
            return 0; // "Password Must be Longer Than 9 Characters!"
        }

        if (counter < 3)
        {
            return 3; // "Password Must Contain Atleast 3 Numbers!"
        } else
        {
            return 4;
        }

    }

}
