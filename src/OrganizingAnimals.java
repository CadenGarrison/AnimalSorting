import java.util.*;
import java.io.File;
import java.io.IOException;
// Master Branch
public class OrganizingAnimals
	{
		static Scanner animalList;
		static int trueAnimalAge;
		static double animalCounter;
		static double ageCounter;
		static double average;
		
		public static void main(String[] args) throws IOException 
			{
				animalList = new Scanner(new File("AnimalList.txt"));
				sortAnimals();
			}
		
		public static void sortAnimals()
		{
			
			ArrayList<String> animals = new ArrayList<String>();
			ArrayList<String> animalAges = new ArrayList<String>();
			
			
			while (animalList.hasNext())
				{
					String animalsAll = animalList.nextLine();
					String[] animalTitle = animalsAll.split(",");
					animals.add(animalTitle[0]);
					animalAges.add(animalTitle[1]);
				}
			Collections.sort(animals);
			System.out.println("The animals alphebetized are...");
			System.out.println(" ");
			for (String a: animals)
				{
					System.out.println(a);
				}
			for (String b: animalAges)
				{
					animalCounter++;
					trueAnimalAge = Integer.parseInt(b);
					ageCounter += trueAnimalAge;
				}
			average = (ageCounter/animalCounter);
			
			System.out.println(" ");
			System.out.println("The average animal age is " + average + ".");
		}
		

	}
