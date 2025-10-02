package cce105;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class LabExam2 {

	// Patient class
	static class Patient implements Comparable<Patient> {
		String name;
		int priority; // 1 = highest, 4 = lowest
		String condition;
		String arrivalTime;

		public Patient(String name, int priority, String condition, String arrivalTime) {
			this.name = name;
			this.priority = priority;
			this.condition = condition;
			this.arrivalTime = arrivalTime;
		}

		@Override
		public int compareTo(Patient other) {
			if (this.priority != other.priority) {
				return Integer.compare(this.priority, other.priority);
			}
			return this.arrivalTime.compareTo(other.arrivalTime);
		}

		@Override
		public String toString() {
			return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";
		}
	}

	// ERQueue class
	static class ERQueue {
		private PriorityQueue<Patient> queue;

		public ERQueue() {
			queue = new PriorityQueue<>();
		}

		public void arrive(String name, int priority, String condition, String time) {
			Patient p = new Patient(name, priority, condition, time);
			queue.add(p);
			System.out.println("Patient added: " + p);
		}

		public void treatNext() {
			if (queue.isEmpty()) {
				System.out.println("No patients to treat.");
			} else {
				Patient next = queue.poll();
				System.out.println(">>> Treating patient now...");
				System.out.println("Treated: " + next);
			}
		}

		public void displayQueue() {
			System.out.println("=== UPDATED QUEUE ===");
			System.out.println("Patients Waiting: " + queue.size());

			List<Patient> sortedList = new ArrayList<>(queue);
			Collections.sort(sortedList);

			for (int i = 0; i < sortedList.size(); i++) {
				System.out.println((i + 1) + ". " + sortedList.get(i));
			}
		}
	}

	// Main program
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ERQueue er = new ERQueue();
		DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");

		while (true) {
			System.out.println("\n=== Emergency Room Menu ===");
			System.out.println("1. Add Patient");
			System.out.println("2. Treat Next Patient");
			System.out.println("3. Display Queue");
			System.out.println("4. Exit");
			System.out.print("Choose an option: ");

			if (!sc.hasNextInt()) {
				System.out.println("Invalid input. Please enter 1-4.");
				sc.nextLine();
				continue;
			}

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.print("Enter patient name: ");
				String name = sc.nextLine();

				int priority;
				while (true) {
					System.out.println("Enter priority:");
					System.out.println("1 - Critical");
					System.out.println("2 - Serious");
					System.out.println("3 - Stable");
					System.out.println("4 - Minor");
					System.out.print("Choice: ");

					if (sc.hasNextInt()) {
						priority = sc.nextInt();
						sc.nextLine();
						if (priority >= 1 && priority <= 4) {
							break;
						} else {
							System.out.println("Priority must be between 1 and 4.");
						}
					} else {
						System.out.println("Invalid input. Please enter 1-4.");
						sc.nextLine();
					}
				}

				System.out.print("Enter condition: ");
				String condition = sc.nextLine();

				String time;
				while (true) {
					System.out.print("Enter arrival time (HH:mm): ");
					time = sc.nextLine();
					try {
						LocalTime.parse(time, timeFormat);
						break; // valid
					} catch (DateTimeParseException e) {
						System.out.println("Invalid time. Please use HH:mm.");
					}
				}

				er.arrive(name, priority, condition, time);
				break;

			case 2:
				er.treatNext();
				break;

			case 3:
				er.displayQueue();
				break;

			case 4:
				System.out.println("Exiting system...");
				sc.close();
				return;

			default:
				System.out.println("Invalid choice. Please enter 1-4.");

			}

		}

	}

}
