public class overload {
     public static int calculate(int salary)
    {
          return salary;
    }
    public static int  calculate(int salary,int bonus)
    {
            return salary+bonus;
    }
    public static int calculate(int salary,int bonus,int incentive)
    {
        return salary+bonus+incentive;
    }
    public static void main(String[] args) {
        int salary=30000;
        System.out.println("Basic salary:"+(calculate(salary)));
        int bonus=5000;
        System.out.println("salary with bonus:"+(calculate(salary,bonus)));
        int incentive=3000;
        System.out.println("salary with bonus and incentive:"+(calculate(salary, bonus, incentive)));
        
    }
}
