package pu.passing.methods.as.parameters;

public class SomePersonFunctions
{
public void CapFirstLetter( Person aPerson )
{
	String name = aPerson.getName();
	aPerson.setName( Character.toUpperCase( name.charAt( 0 ) ) + name.substring( 1 ) );
}
public void CapAll( Person aPerson )
{
	aPerson.setName( aPerson.getName().toUpperCase() );
}
public void incrementAge( Person aPerson )
{
	aPerson.setAge( aPerson.getAge() + 1 );
}
}
