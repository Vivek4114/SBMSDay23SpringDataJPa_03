package com.nit.main.Runner;

import java.util.Optional;
import java.util.Scanner;

import com.nit.main.controller.TravelController;
import com.nit.main.entity.Travel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TravelRunner implements CommandLineRunner {

	 

	@Autowired
	TravelController controller;

	 

	@Override
	public void run(String... args) throws Exception {

		Scanner sc = new Scanner(System.in);

		int choice = 0;

		do {
			System.out.println("1.Add a new travel booking.\r\n" + "2.Retrieve all travel bookings.\r\n"
					+ "3.Find a travel booking by ID.\r\n" + "4.Delete a travel booking by ID.\r\n"
					+ "5.Check if a travel booking exists.\r\n" + "6.Count total travel bookings.\r\n"
					+ "7.Delete a specific travel booking.\r\n" + "8.Delete all travel bookings.\r\n" + "9.Exit.");

			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {

				System.out.println("Enter teh Desitination : ");
				String destination = sc.nextLine();
				System.out.println("Enter the Transportaion Mode");
				String transMode = sc.nextLine();
				System.out.println("Enter the price of the Travel : ");
				Double price = Double.parseDouble(sc.nextLine());

				Travel trvel = new Travel(destination, price, transMode);
				controller.insertTravel(trvel);

			}
				break;
			case 2: {
				System.out.println("============All Record is================");
				Iterable<Travel> travelsFromSevice = controller.getAllTravelsFromSevice();
				travelsFromSevice.forEach(System.out::println);

			}
				break;
			case 3: {
				System.out.println("Enter the Id : ");
				Long id = Long.parseLong(sc.nextLine());
				Optional<Travel> byIds = controller.findTravelByIds(id);
				if (byIds.isPresent()) {
					System.out.println("Record is Present ");
				} else {
					System.out.println("Record is not present");
				}

			}
				break;
			case 4: {
				System.out.println("Enter the Id : ");
				Long id = Long.parseLong(sc.nextLine());
				controller.deleteTravelByIds(id);

			}
				break;
			case 5: {
				System.out.println("Enter the Id : ");
				Long id = Long.parseLong(sc.nextLine());
				boolean existByIdsOrNot = controller.checkExistByIdsOrNot(id);
				if (existByIdsOrNot) {
					System.out.println("Record is Existed with Id " + id);
				} else {
					System.out.println("Record  is not existed : ");
				}

			}
				break;
			case 6: {
				System.out.println("Total Count is : " + controller.counts());

			}
				break;
			case 7: {
				System.out.println("=======Delete Specific Travel==============");
				System.out.println("Enter the id ");
				Long id = Long.parseLong(sc.nextLine());
				Optional<Travel> travelByIds = controller.findTravelByIds(id);
				if (travelByIds.isPresent()) {
					Travel travel = travelByIds.get();
					controller.deleteEntity(travel);
				} else {
					System.out.println("Record is not Deleted");
				}

			}
				break;
			case 8: {
				System.out.println("====All Record is Deleted============");
				controller.deleteAlls();

			}
				break;
			case 9: {
				System.out.println("thank You For visiting our Application");
			}
				break;

			default:
				break;
			}

		} while (choice != 9);
		sc.close();

	}

}
