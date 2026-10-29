
class Solution {
    public int[] scoreValidator(String[] events) {
        int runs = 0;
        int wickets = 0;
        for (String c : events) {
            if(wickets==10)
            {
                break;
            }
            else if (c.equals("0")) {
                runs += 0;
            } else if (c.equals("1")) {
                runs += 1;
            } else if (c.equals("2")) {
                runs += 2;
            } else if (c.equals("3")) {
                runs += 3;
            } else if (c.equals("4")) {
                runs += 4;
            } else if (c.equals("6")) {
                runs += 6;
            } else if (c.equals("WD") || c.equals("NB")) {
                runs += 1;
            } else if (c.equals("W")) {
                wickets++;
            }
            
        }

        return new int[]{runs, wickets};
    }
}
