import java.util.*;
import static java.lang.System.out;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> tv = new ArrayList<>();

        int choice;

        do{
            out.print("--------MENU-------\n");
            out.print("1. Nhap thong tin TV \n");
            out.print("2. In Danh sach TV\n");
            out.print("3. Tim TV theo ma\n");
            out.print("4. Tim TV theo ten\n");
            out.print("5. IN TV co chung nang dieu khien giong noi\n");
            out.print("6. IN TV theo nam\n");
            out.print("7. In TV theo khoang gia\n");
            out.print("8. In TV moi ra mat len tr \n");
            out.print("9.Sắp xếp các tivi tăng dần theo hãng \n");
            out.print("10.Thoat \n");
            choice = input.nextInt();
            input.nextLine();

            switch(choice){
                case 1:
                    out.print("Enter code modal of TV: ");
                    String codeTV  = input.nextLine();


                    out.print("Enter Name of TV: ");
                    String nameTV  = input.nextLine();

                    out.print("Enter operating system of TV: ");
                    String system  = input.nextLine();

                    out.print("Enter technology of TV: ");
                    String technology  = input.nextLine();

                    int voice;
                    String voiceRemote;
                    do{
                        out.print("This tv has vioce voiceRemote: \n");
                        out.print("1. YES: \n");
                        out.print("2. NO: \n");
                        voice = input.nextInt();

                        if(voice == 1){
                             voiceRemote = "YES";
                        }else{
                             voiceRemote = "NO";
                        }

                    }while(voice != 1 && voice != 2);



                    out.print("Nhap kich thuoc man hinh: \n");

                    out.print("Chieu Ngang: ");
                    int ngang = input.nextInt();
                    out.print("Chieu Cao: ");
                    int Cao = input.nextInt();
                    out.print("do Day: ");
                    int Day = input.nextInt();
                    String kichThuoc = "Ngang " + ngang + "cm - Cao" + Cao  + "cm - Dày " + Day +"cm";

                    out.print("Nhap nam san xuat: \n");
                    double year = input.nextDouble();

                    out.print("Nhap gia ban: \n");
                    input.nextLine(); // consume leftover newline
                    String price = input.nextLine();

                    String newTV = codeTV + "," + nameTV +"," + system + "," + technology +"," + voiceRemote + "," + kichThuoc + "," + year + "," + price;

                    tv.add(newTV);
                    break;
                case 2:
                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }

                    int i = 0;
                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        out.print("\n----------  TV" +  i+"------------------\n");
                        out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                        out.print("\n----------------------------\n");
                        i++;
                    }

                    break;

                case 3:
                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }

                    int k = 0;
                    out.print("Enter the code modal of TV: ");
                    String code = input.nextLine();
                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        if(code.equals(p[0])){
                            out.print("\n----------  TV" +  k+"------------------\n");
                            out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                            out.print("\n----------------------------\n");
                            k++;
                        }
                    }
                    if(k == 0){
                        out.print("=====There is no TV======\n");
                    }

                    break;
                case 4:
                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }

                    int j = 0;
                    out.print("Enter the code modal of TV: ");
                    String name = input.nextLine();
                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        if(name.equals(p[1])){
                            out.print("\n----------  TV" +  j+"------------------\n");
                            out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                            out.print("\n----------------------------\n");
                            j++;
                        }
                    }
                    if(j == 0){
                        out.print("=====There is no TV======\n");
                    }

                    break;
                case 5:
                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }

                    int s = 0;
                    out.print("Enter the code modal of TV: ");
                    String test = "YES";
                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        if(test.equals(p[4])){
                            out.print("\n----------  TV" +  s+"------------------\n");
                            out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                            out.print("\n----------------------------\n");
                            s++;
                        }
                    }
                    if(s == 0){
                        out.print("=====There is no TV======\n");
                    }




                    break;
                case 6:
                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }


                    out.print("Enter the year modal of TV: ");
                    String years = input.nextLine();
                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        if(years.equals(p[6])){
                            out.print("\n----------  TV------------------\n");
                            out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                            out.print("\n----------------------------\n");

                        }
                    }
                    break;
                case 7:
                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }


                    out.print("Enter price from a to b price ");
                    out.print("Enter price from  ");
                    double price1 = input.nextDouble();
                    out.print("Enter price from price to ");
                    double price2 = input.nextDouble();



                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        int number = Integer.parseInt(p[7]);
                        if(number >= price1 && number <= price2 ){
                            out.print("\n----------  TV------------------\n");
                            out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                            out.print("\n----------------------------\n");
                        }
                    }

                    break;

                case 8:


                    for(int n = 0; n < tv.size() - 1; n++ ){
                        for(int m = n + 1; m < tv.size(); m++ ) {
                            int year1 = Integer.parseInt(tv.get(n).split(",")[6]);
                            int year2 = Integer.parseInt(tv.get(m).split(",")[6]);
                            if(year1 >= year2){
                                String temp1 = tv.get(n);
                                tv.set(n, tv.get(m));
                                tv.set(m, temp1);
                            }

                        }
                    }

                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }

                    int l = 0;
                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        out.print("\n----------  TV" +  l+"------------------\n");
                        out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                        out.print("\n----------------------------\n");
                        l++;
                    }


                    break;
                case 9:

                    for(int n = 0; n < tv.size() - 1; n++ ){
                        for(int m = n + 1; m < tv.size(); m++ ) {
                            int year1 = Integer.parseInt(tv.get(n).split(",")[1]);
                            int year2 = Integer.parseInt(tv.get(m).split(",")[1]);
                            if(year1 >= year2){
                                String temp1 = tv.get(n);
                                tv.set(n, tv.get(m));
                                tv.set(m, temp1);
                            }

                        }
                    }

                    out.print("=====ALL TV WAS ADD======\n");
                    if(tv.isEmpty()){
                        out.print("=====There is no TV======\n");
                        break;
                    }

                    int v= 0;
                    for(String TVV: tv){
                        String[] p = TVV.split(",");
                        out.print("\n----------  TV" +  v+"------------------\n");
                        out.print("TV - Ma: " + p[0] +  "\n TEN " + p[1] + "\n He dieu Hanh " + p[2] + "\n Cong Nghe " + p[3]+  "\nDieu kien bang giong noi" + p[4] + "\n Kich thuoc: " + p[5] + "\n Year "+ p[6] + "\n price " +p[7]);
                        out.print("\n----------------------------\n");
                        v++;
                    }

                    break;
                default:
                    out.print("INVALIDE\n");
                    break;

            }
        }while(choice != 10);

    }
}