public class Plot{
	private String id;
	private PlotType type;
	private double price;
	private boolean available;
	private double area;
	
	Plot(String id,PlotType type){
		setId(id);
		setType(type);
		setPrice(type);
		this.available=true;
	}
	
	public void setType(PlotType type){
		this.type=type;
	}
	
	public void setId(String id){
		this.id=id;
	}
	
	public void setPrice(PlotType type){
		if(type==PlotType.RES_5_MARLA){
			this.price=4000000;
		}
		else if(type==PlotType.RES_10_MARLA){
			this.price=7500000;
		}
		else if(type==PlotType.RES_1_KANAL){
			this.price=14000000;
		}
		else if(type==PlotType.COMM_SHOP){
			this.price=3000000;
		}
		else if(type==PlotType.COMM_OFFICE){
			this.price=5000000;
		}
		else if(type==PlotType.PARKING){
			this.price=2000000;
		}
		else{
			System.out.println("Inavalid type of plot.");
		}
	}
	
	public String getId(){
		return id;
	}
	
	public PlotType getPlotType(){
		return type;
	}
	
	public bolean getPrice(){
		return price;
	}
	
	public boolean isAvailable(){
		return available;
	}
	
	public boolean bookPlot(){
		if(isAvailable()){
			available=false;
			return true;
		}
		else{
			return false;
		}
	}
	
	public boolean cancelPlot(){
		if(!isAvailable()){
			available =true;
			return true;
		}
		else{
			return false;
		}
	}
	
	@Override
	public String toString(){
		return String.format("%-10s %-20s %.2f %-10b",id,type,price,available);
	}
}