package pu.passing.methods.as.parameters;

//====================================================================================================================
//BELANGRIJK
//In Eclipse kan hij de volgende twee imports niet vinden. Deze moet je dus met de hand toevoegen
//===================================================================================================================== 
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matchers.*;

import java.util.function.BiFunction;

import org.junit.jupiter.api.Test;

public class PassingMethodsAsParameters
{
/**
 * 2. Using Interfaces and Anonymous Inner Classes

Before Java 8, we relied on interfaces and anonymous inner classes to 
pass methods as parameters. Here’s an example to illustrate this approach:

interface Operation // Zie main source
{
    int execute(int a, int b);
}

We define an interface named Operation with a single abstract method execute(). This method 
takes two integers as parameters and returns an integer. Any class that implements this 
interface must provide an implementation for the execute() method.
Next, we create a method called performOperation() to take in two integer parameters 
and an instance of Operation:
*/
public int performOperation(int a, int b, Operation operation)
{
    return operation.execute(a, b);
}
/**
Inside this method, we call operation.execute(a, b). This line of code invokes the execute() 
method of the Operation instance that is passed as a parameter.
We then invoke the performOperation() method and pass in three arguments:
*/
@Test
public void doOperation()
{
	int actualResult = performOperation(5, 3, new Operation()
	{
	    @Override
	    public int execute(int a, int b)
	    {
	        return a + b;
	    }
	});
    assertThat( actualResult, is( 8 ) );
}
/**
Inside the performOperation() method, a new instance of the Operation interface is created 
using an anonymous inner class. This class doesn’t have a name, but it provides an 
implementation for the execute() method on the fly.
Within the anonymous inner class, the execute() method is overridden. In this case, it 
simply adds the two integers a and b, and returns the sum of the two integers.
Finally, let’s verify our implementation using an assertion to ensure the result is as 
expected:

3. Using Lambda Expressions
With Java 8, lambda expressions made passing methods as parameters more elegant and concise. 
Here’s how we can achieve the same functionality using lambdas:

@FunctionalInterface // Zie weer main source
interface Operation 
{
    int execute(int a, int b);
}

We define an interface Operation and use the @FunctionalInterface annotation to indicate 
that this interface has exactly one abstract method.
Next, we invoke the performOperation() method and pass in two integer parameters and an 
instance of the Operation interface:
*/
@Test
public void testLambda()
{
	int actualResult = performOperation(5, 3, (a, b) -> a + b);
/**
For the third argument, instead of an anonymous inner class, we pass a lambda 
expression (a, b) -> a + b, which represents an instance of the Operation functional interface.
We should get back the same result:
*/
    assertThat( actualResult, is( 8 ) );
}
/**
Using lambda expressions simplifies the syntax and makes the code more readable compared to 
anonymous inner classes.

4. Using Method References

Method references in Java provide a streamlined way to pass methods as parameters. They serve 
as shorthand for lambda expressions that invoke a specific method. Let’s see how we can 
achieve the same functionality using method references.
We define a method named add() that takes two integers a and b as parameters and returns their sum:
*/
public int add(int a, int b)
{
    return a + b;
}
/**
 * This method simply adds the two integers together and returns the result. Then, the method 
 * is passed as a reference using the syntax object::methodName or  ClassName::methodName:
*/
@Test
public void testMethodAsParameter()
{
	int actualResult = performOperation(5, 3, this::add);
    assertThat( actualResult, is( 8 ) );
}
@Test
public void testMetStaticFunctionParameter()
{
	// Gek: add werkte eerst niet nu wel!!
	//int actualResult = performOperation(5, 3, FunctionParameter::add);
	int actualResult = performOperation(5, 3, FunctionParameter::staticAdd);
    assertThat( actualResult, is( 8 ) );
}
@Test
public void testMetFunctionParameterInstance()
{
	/* Gek, ik krijg hier de volgende fouten:
	 * - The method performOperation(int, int, Operation) in the type PassingMethodsAsParameters is not applicable for the arguments (int, int, 
new FunctionParameter()::add)
	 * - The method add(int, int) from the type FunctionParameter should be accessed in a static way
	 */
	//int actualResult = performOperation(5, 3, new FunctionParameter()::add);
	// Dit daarentegen werkt wel, ondanks de documentatie, zie de tabel in https://docs.oracle.com/javase/tutorial/java/javaOO/methodreferences.html
	int actualResult = performOperation(5, 3, FunctionParameter::add);
    assertThat( actualResult, is( 8 ) );
}
/**
Here, FunctionParameter::add refers to the add() method within the FunctionParameter class. 
It allows us to pass the behavior defined by the add() method as an argument to another 
method, in this case, the performOperation() method.
Moreover, in the performOperation() method, the add() method reference is treated as an 
instance of the Operation functional interface, which has a single abstract method execute().

5. Using Function Class

In addition to method references and lambda expressions, Java 8 introduced the 
java.util.function package, which provides functional interfaces for common operations.
Among these, BiFunction is a functional interface that represents a function with two 
input parameters and a return value. Let’s explore how to use BiFunction to achieve 
similar functionality.
First, we create the executeFunction() method that accepts a BiFunction<Integer, Integer, Integer> as the first parameter. This means it receives a function that takes in two Integer values as input and returns an Integer:
*/
public int executeFunction( BiFunction<Integer, Integer, Integer> function, int a, int b) 
{
    return function.apply(a, b);
}
/**
The apply() method is used to apply the function to its two arguments. Next, we can create 
an instance of BiFunction using a lambda expression and pass it as a parameter to the 
executeFunction() method:
*/
@Test
public void testExecuteFunction()
{
	int actualResult = executeFunction((a, b) -> a + b, 5, 3);
/**
This lambda expression (a, b) -> a + b represents a function that sums its two inputs. The 
integers 5 and 3 are passed as the second and third arguments respectively.
Finally, we use an assertion to verify that our implementation works as expected:
*/
    assertThat( actualResult, is( 8 ) );
}


}
