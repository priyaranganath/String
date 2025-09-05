public class ShortestPath {
    public static float shortestPath(String str){
        int X=0,Y=0;
        for(int i=0;i<str.length();i++){
            int dir=str.charAt(i);
            //for north
            if(dir=='N'){
                Y++;
            }
            else if(dir=='S'){
                Y--;
            }
            else if(dir=='E'){
                X++;
            }
            else{
                X--;
            }
        }
        int X2=X*X;
        int Y2=Y*Y;
        float shortestPath=(float)Math.sqrt(X2+Y2);
        return shortestPath;
    }
    public static void main(String args[]){
        String str="WNEENESENNN";
        System.out.println(shortestPath(str));
    }
}
