public class yt_view {
    public static void main(String[] args) {
  long views=6000000l;
  
  
  if(views<1000000){
      if(views<1000){
          System.out.println(views);
      }
      else if(views >=1000 && views<10000){
          if(views%1000==0){
              System.out.println(views/1000+"K");
          }else{
          System.out.println((views/100)/10.0+"k");}
    }else{
        System.out.println(views/1000+"K");
    }
  }else if(views<1000000000){
      if(views<10000000){
          
       if(views%1000000==0){
             System.out.println(views/1000000+" M");  
          }
          else{
        System.out.println((views/100000)/10.0+"M");
      }
      
          
      }else{
      System.out.println(views/1000000+"M");
      }
  }else
     System.out.println(views/1000000000+"B");
  
  }
}
