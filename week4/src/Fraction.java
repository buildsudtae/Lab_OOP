
public class Fraction {
    
    public int topN;
    public int btmN;
    
    public String toFraction(){
        return topN + "/" + btmN;
    }
    public String toFloat(){
        double ans = (double) topN/btmN;
        return "" + ans;
    }
    public void addFraction(Fraction f){
        if (this.topN == f.topN){
            this.btmN = this.topN + f.topN;
        } else {
            this.topN = (this.topN * f.btmN) + (f.topN * this.btmN);
            this.btmN = this.btmN * f.btmN;
        }
    }
}
