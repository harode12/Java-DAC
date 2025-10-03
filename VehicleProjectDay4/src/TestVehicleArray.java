import java.util.Scanner;
public class TestVehicleArray {

	public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 int choice=0;

do {
	 System.out.println("1. Add New Vehical \n 2. Display Vehicle \n  3. Search By Id");
	 System.out.println("4. Search By Name\n 5. Exit");
	choice =sc.nextInt();
	switch(choice) {
	case 1:
		boolean status = VehicleService.AddNewVehicle();
		break;
	case 2:
		break;
	case 3:
		break;
	case 4:
		break;
	case 5:
		sc.close();
		System.out.println("Thank you for visiting....");
		break;
		default:
			System.out.println("Enter Valid details");
	}
}
while(choice!=5);
{
	}

}
