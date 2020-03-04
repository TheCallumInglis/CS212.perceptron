// This is the template for Lab 1.
// Change it as the lab instructions suggest.

// For simplicity, we keep all our functions inside the same class 'Perceptron'
public class Perceptron {

    double W [];
    public Perceptron(double [] Wi){
        W = Wi;
    }

    static void Assert (boolean res) // We use this to test our results - don't delete or modify!
    {
        if(!res)	{
            System.out.print("Something went wrong.");
            System.exit(0);
        }
    }


    static double [] add(double [] U, double [] V) {
        Assert(U.length == V.length);
        double [] result = new double [U.length];

        // add something here ...

        return result;
    }
    static double [] mult(double a, double [] V) {
        double [] result = new double [V.length];

        // add something here ...

        return result;
    }

    static double dot(double [] U, double [] V) {

        Assert(U.length == V.length);
        double result = 0;

        // add something here ...

        return result;
    }

    double output(double [] X){  // the prediction that the perceptron makes
        // finish the function:

        return 0; // replace this with something meaningful, e.g.:
    	/*double activation = ..
    			
        if (activation  >= 0)
            return 
        
        else
            return */

    }

    public static void main(String[] args)  {

        // Testing vectors operations using examples in the slides
        {

            double [] res = mult(2, new double[]{1,2,3});
            Assert(res[0] == 2);
            Assert(res[1] == 4);
            Assert(res[2] == 6);

        }

        {
            double [] res = add(new double[]{1,2,3},new double[]{3,2,1});
            Assert(res[0] == 4);
            Assert(res[1] == 4);
            Assert(res[2] == 4);
        }


        Assert(dot(new double[]{1,2,3},new double[]{1,10,100}) == 321);


        // Add more Assert statements for vector operations here


        // Testing Perceptron correctly implementing boolean AND as in the exercise during our lecture
        // (Comment this out when working on Task 3)

        {
            Perceptron AND = new Perceptron(new double[]{1,1, -1.5});
            Assert(AND.output(new double[]{0,0,1}) == 0);
            Assert(AND.output(new double[]{0,1,1}) == 0);
            Assert(AND.output(new double[]{1,0,1}) == 0);
            Assert(AND.output(new double[]{1,1,1}) == 1);
        }


        // Add you code to test Perceptron correctly implementing boolean OR


        // Add you code to test Perceptron correctly implementing boolean NOT OR

    }
}