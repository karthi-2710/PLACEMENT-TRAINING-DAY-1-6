public class merge_two_sortedarray_without_space {
     public static void main(String[] args) {
int[] a={1,3,4,5,9,11,15,16,20};
int[] b={2,4,6,13,18,19};
int k=a.length+b.length;
int[] c=new int[k];
int i=0,j=0,z=0;
while(i<a.length && j<b.length){
    if(a[i]<b[j]){
        c[z++]=a[i++];
    }else{
        c[z++]=b[j++];
    }
} if(j!=b.length){
    for(int n=z;n<k;n++){
        if(j<b.length){
            c[n]=b[j++];
}
    }
}
if(i!=a.length){
    for(int m=z;m<k;m++){
        if(i<a.length){
            c[m]=a[i++];
}
    }
}
for(int t:c){
    System.out.print(t+" ");
}
}
}
