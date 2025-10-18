 import java.util.*;
import static java.lang.System.out;

public class Main {
    public static void main(String[] args){
        Scanner input =  new Scanner(System.in);

        ArrayList<String> vehicles = new ArrayList<>();
        int choice;
        do {

                out.print("=====================\n");
                out.print("1. Them oto moi\n");
                out.print("2. Them xe may moi\n");
                out.print("3. xem tat ca xe\n");
                out.print("4. tim oto theo hang\n");
                out.print("5. sap xep theo gia ( thap den cao)\n");
                out.print("6. thoat\n");
                choice = input.nextInt();
                input.nextLine();


                String id,brand;
                int seats;
                double price;


                switch(choice){
                    case 1:
                        out.print("\n ==Them oto moi ==\n");
                        out.print("Nhap ma xe\n");
                        id = input.nextLine();
                        out.print("Nhap hang xe\n");
                        brand = input.nextLine();
                        System.out.print("So ghe: ");
                        seats = input.nextInt();
                        out.print("Nhap Gia\n");
                        price = input.nextDouble();
                        input.nextLine();
                        String car = "Oto," + id + "," +brand + "," +price + "," +seats;
                        vehicles.add(car);
                        out.print("Da Them oto thanh cong\n");
                        break;
                    case 2:
                        out.print("\n == them xe may moi ==\n");
                        out.print("Nhap ma xe\n");
                        id = input.nextLine();
                        out.print("Nhap hang xe\n");
                        brand = input.nextLine();
                        out.print("Nhap gia xe\n");
                        price = input.nextDouble();
                        String xeMay = "Xemay," + id + "," +brand + "," +price;
                        vehicles.add(xeMay);
                        out.print("Da Them xe may thanh cong\n");
                        break;
                    case 3:
                        out.print("\n == Danh Sach Xe == \n");
                        if (vehicles.isEmpty()){
                            out.print("Khong co xe\n");
                            break;
                        }
                        for (String vehicle : vehicles) {
                            String[] p = vehicle.split(",");
                            if(p[0].equals("Oto")){
                                out.print("Oto - Ma: " + p[1] + ", Hang " + p[2] + ", Gia" + p[3] + ", Ghe " + p[4]+"\n");
                            }else{
                                out.print("Xe - Ma: " + p[1] + ", Hang " + p[2] + ", Gia" + p[3] +"\n");
                            }
                        }

                       break;
                    case 4:
                        out.print("\n Nhap Hang xe can tim");
                        String temp = input.nextLine();
                        int check = -1;
                        for (String vehicle : vehicles) {
                            String[] p = vehicle.split(",");
                            if ((p[2].equals(temp))){
                                check = 1;
                                if(p[0].equals("Oto")){
                                    out.print("Oto - Ma: " + p[1] + ", Hang " + p[2] + ", Gia" + p[3] + ", Ghe " + p[4]+"\n");
                                }else{
                                    out.print("Xe - Ma: " + p[1] + ", Hang " + p[2] + ", Gia" + p[3] +"\n");
                                }

                            }
                        }
                        if( check == -1){
                            out.print("Khong co xe\n");
                        }

                        break;
                    case 5:

                        for(int i = 0; i < vehicles.size() - 1; i++){
                            for(int j = i + 1; j < vehicles.size(); j++){
                                double price1 = Double.parseDouble(vehicles.get(i).split(",")[3]);
                                double price2 = Double.parseDouble(vehicles.get(j).split(",")[3]);
                                if (price1 > price2) {
                                    String temp1 = vehicles.get(i);
                                    vehicles.set(i, vehicles.get(j));
                                    vehicles.set(j, temp1);
                                }
                            }
                        }
                        out.print("\n Danh sach sau xap xe\n");
                        for (String vehicle : vehicles) {
                            String[] p = vehicle.split(",");
                            if(p[0].equals("Oto")){
                                out.print("Oto - Ma: " + p[1] + ", Hang " + p[2] + ", Gia" + p[3] + ", Ghe " + p[4]+"\n");
                            }else{
                                out.print("Xe - Ma: " + p[1] + ", Hang " + p[2] + ", Gia" + p[3] +"\n");
                            }
                        }

                        break;
                    case 6:
                        out.print("6");
                        break;
                    default:
                        out.print("Lu chon khong hop le");
                        break;

                }






        }while(choice != 6);
    }
}