import java.util.ArrayList;
public class AIBabyMaker
	{

		public static void main(String[] args)
			{
				ArrayList<Baby>nursery=new ArrayList<Baby>();
                nursery.add(new Baby("Johnny","Boy", 1, 22.2));
                nursery.add(new Baby("Stella", "Girl", 0.5, 11.3));
                nursery.add(new Baby ("Marcus", "Boy", 7.3, 40.7));
                System.out.println(nursery.get(0).getWeight());
                nursery.get(0).setWeight(6.7);
                System.out.println(nursery.get(0).getWeight());
                for(int i = 0; i < nursery.size(); i++)
                	{
                		System.out.println(nursery.get(i).getWeight());
                		System.out.println("hello");
                	}
			}

	}
