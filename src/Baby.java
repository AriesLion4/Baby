
public class Baby
	{
 private String name;
 private String gender;
 private double age;
 private double weight;
	
public Baby ( String n, String g, double a, double w)
{
	name = n;
	gender = g;
	age = a;
	weight= w;
}

public String getName()
	{
		return name;
	}

public void setName(String name)
	{
		this.name = name;
	}

public String getGender()
	{
		return gender;
	}

public void setGender(String gender)
	{
		this.gender = gender;
	}

public double getAge()
	{
		return age;
	}

public void setAge(double age)
	{
		this.age = age;
	}

public double getWeight()
	{
		return weight;
	}

public void setWeight(double weight)
	{
		this.weight = weight;
	}

}
