package eylüll;

public class HesapMakinesi {
	public int s1;
	public int s2;
	public String renk;
	HesapMakinesi(int s1, int s2, String renk){
	this.s1=s1;
	this.s2=s2;
	this.renk=renk;
}
   public int toplama(){
	return this.s1+this.s2;
}	
   public int cikarma(){
	 return this.s1 - this.s2;
   }
   public int carpma() {
	   return this.s1*this.s2;
   }

}
