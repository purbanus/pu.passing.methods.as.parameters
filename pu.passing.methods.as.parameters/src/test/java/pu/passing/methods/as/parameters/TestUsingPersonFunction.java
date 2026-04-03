package pu.passing.methods.as.parameters;

//====================================================================================================================
//BELANGRIJK
//In Eclipse kan hij de volgende twee imports niet vinden. Deze moet je dus met de hand toevoegen
//===================================================================================================================== 
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matchers.*;

import org.junit.jupiter.api.Test;

public class TestUsingPersonFunction
{
PersonFunction personFunction;

public void performOperation( Person aPerson, PersonFunction aPersonFunction )
{
    aPersonFunction.doWithPerson( aPerson );
}

@Test 
public void testPersonFunction()
{
	Person person = new Person( "peter", 70 );
	personFunction = new SomePersonFunctions()::CapFirstLetter;
	performOperation( person, personFunction );
	assertThat( person.getName(), is( "Peter" ) );
}
@Test 
public void testPersonFunctionRechtstreeksAanroepen()
{
	Person person = new Person( "peter", 70 );
	personFunction = new SomePersonFunctions()::CapAll;
    personFunction.doWithPerson( person );
	assertThat( person.getName(), is( "PETER" ) );
}
}
