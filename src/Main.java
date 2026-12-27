//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Dublikatları silmək-Arrays
/*        int[] arr2 = {1,1,1,2,2,3,4,4,5};
        int count=1;
        for (int i=1; i<arr2.length; i++){
            if (arr2[i]!=arr2[i-1]){
                count++;
            }
        }
        int[] newArr=new int[count];
        newArr[0]=arr2[0];
        int index=1;
        for (int i=1; i<arr2.length; i++){
            if (arr2[i]!=arr2[i-1]){
                newArr[index]=arr2[i];
                index++;
            }
        }
        System.out.print("Unikal elementler ");
        for (int i=0; i<newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}*/


        //Methods
/*        System.out.println(add(5,3));
    }
    public static int add(int a,int b){
        return a+b;
    }
}*/

/*
        System.out.println(isEven(6));
    }
    public static boolean isEven(int n){
        return n%2==0;
    }
}*/

/*
                System.out.println(max(20, 32, 21));
            }
            public static int max(int a, int b, int c){
                int boyuk=a;
                if (b>boyuk){
                    boyuk=b;
                }
                if (c>boyuk){
                    boyuk=c;
                }
                return boyuk;
            }
        }*/


        //String

/*        String word="nigar";
        System.out.println(word.toUpperCase());
    }
}*/
/*
        String word = "nigarqedirli";
        char symbol='i';
        int count=0;
        for (int i=0; i<word.length(); i++){
            if (word.charAt(i)==symbol){
                count++;
            }
        }
        System.out.println("Simvol sayi " + count);
    }
}*/

/*
        String word1="Nigar";
        String word2="Qedirli";
        String result=word1+ " " +word2;
        System.out.println(result);
    }
}*/

/*        String sentence="yaprak dokumu canli yayina baxiram";
        String[] words=sentence.split(" ");
        String longest=words[0];
        for (int i=1; i<words.length; i++) {
            if (words[i].length()>longest.length()){
                longest=words[i];
            }
        }
        System.out.println("En uzun soz- " + longest);
    }
}*/

/*
                String word="Gadirli";
                boolean[] checked=new boolean[word.length()];
                for (int i=0; i<word.length(); i++){
                    if (checked[i]){
                        continue;
                    }
                    int count=0;
                    for (int j=0; j<word.length(); j++){
                        if (word.charAt(i)==word.charAt(j)){
                            count++;
                            checked[j]=true;
                        }
                    }
                    System.out.println(word.charAt(i)+" = " + count);
                }
            }
        }*/




/*        Announcement announcement = new Announcement("Ford", "Fusion", 2019, "ag", "Baki", 20800);

        System.out.println("Marka: " + announcement.marka);
        System.out.println("Model: " + announcement.model);
        System.out.println("Il: " + announcement.il);
        System.out.println("Reng: " + announcement.reng);
        System.out.println("Seher: " + announcement.seher);
        System.out.println("Qiymet: " + announcement.qiymet);
        System.out.println( announcement);
    }
}*/

        //Vehicle
/*        Car car = new Car("Ford", "Fusion", "2024", 20800, "Baku", "14000 km",
                "4", "Petrol", "Automatic");
        Motorcycle motorcycle = new Motorcycle("Yamaha", "R", "2024", 14000, "Baku",
                "5400 km", "1000 cc", true);
        Truck truck = new Truck("Mercedes", "Actros", "2024", 123456, "Baku",
                "40000 km", "10 tons", "6");
        ElectricCar electricCar = new ElectricCar("Tesla", "Model S", "2024", 95000, "Baku",
                "2500 km", "4", "Electric", "Automatic", "100 kWh",
                "432 km");
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};
        for (int i=0; i< vehicles.length; i++) {
            System.out.println(vehicles[i]);
        }*/


        //Polymorphism
/*        Notification[] notifications = {new SMSNotification("0500000000", " Agzimizin tadi bozulmasin"),
        new EmailNotification("nejlatekin@mail.com", " of of yeter")};
        for(Notification n:notifications){
            n.send();
            System.out.println(" ");
        }*/


        //Abstract
/*        Shape[] shapes = {
                new Circle(5),
                new Rectangle(4, 6),
                new Circle(3),
                new Rectangle(5, 8)
        };
        for (Shape s : shapes) {
            s.showInfo();
            System.out.println(" ");
        }*/

        //Encapsulation
        BankAccount account=new BankAccount("Nigar Gadirli", "00000000");
        account.showInfo();
        System.out.println(" ");
        account.deposit(1300);
        account.deposit(400);
        account.withdraw(100);

        System.out.println(" ");
        account.showInfo();
    }
}
