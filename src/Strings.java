/*
void main(){
    int[]a={24,32,20,21};
    for(int i=0; i<a.length; i++) {
        for(int j=i+1; j<a.length; j++) {
            if(a[i]>a[j]) {
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
            }
        }
    }
    for(int i=0; i<a.length; i++) {
        System.out.println(a[i]);
    }
}
*/
/*
void main(){
    int[]a={24,32,20,21};
    for(int i=0; i<a.length; i++) {
        for(int j=i+1; j<a.length; j++) {
            if(a[i]<a[j]) {
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
            }
        }
    }
    for(int i=0; i<a.length; i++) {
        System.out.println(a[i]);
    }
}*/
/*
void main(){
    int[]a={8,12,13,21,3,88,53};
    int count=0;
    for(int i=0; i<a.length; i++){
        if(a[i] % 2==0){
            count++;
        }
    }
    int[]b=new int[count];
    int j=0;
    for(int i=0; i<a.length; i++){
        if(a[i]%2==0){
            b[j]=a[i];
            j++;
        }
    }
    for(int i=0; i<b.length; i++){
        System.out.println(b[i]);
    }
}*/
/*
void main(){
    int a=5;
    int b=6;
    int c=a;
    a=b;
    b=c;
    System.out.println(a+" "+b);
}*/
