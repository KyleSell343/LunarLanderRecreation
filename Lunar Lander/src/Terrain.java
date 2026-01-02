import javafx.geometry.Point2D;
import javafx.scene.shape.Polyline;

public class Terrain
{
	
	//Used in for loop to calc each point on line
	double px;
	double py;
	//used later to call specific points on the line
	Point2D[] p;
	//the line used for terrain
	Polyline pl;
	
	//These points are used to differientiate the different equations
	//on the piecewise function that is the terrain
	//to be declared as proportions of the width of the screen
	double eq1;
	double eq2;
	double eq3;
	double eq4;
	double eq5;
	double eq6;
	double eq7;
	double eq8;
	double eq9;
	double eq10;
	double eq11;
	double eq12;
	double eq13;
	
	Terrain( Polyline pl, int w) // Requires polyline to draw terrain, and the width of the terrain
	{
		this.pl = pl;
		p = new Point2D[w];
		eq1 = 123.0;
		eq2 = 246.0;
		eq3 = 296.0;
		eq4 = 345.0;
		eq5 = 445.0;
		eq6 = 522.0;
		eq7 = 684.0;
		eq8 = 724.0;
		eq9 = 1077.0;
		eq10 = 1230.0;
		eq11 = 1353.0;
		eq12 = 1476.0;
		eq13 = 1600.0;
					
	}
	
	
	//Used to generate ever point on the line that represents the terrain
	public void GenTerrain()
	{
		for(int i = 0; i<p.length; i++)
		{
			
			if(i <= eq1)
			{
				py = -5* Math.cbrt(i + 2) - 5;
			}
			else if(i <= eq2)
			{
				py = (-0.00999*(i-123)*(i-123)) - 30;
			}
			else if(i <= eq3)
			{
				py = -.0195*((i-271)*(i-271)+8760);
			}
			else if(i <= eq4)
			{
				py = (-3* Math.sqrt(i - eq3)) - 180.1;
			}
			else if(i <= eq5)
			{
				py = 15*Math.cos(i*.05 - 15.01*(3.14)) - 201;
			}
			else if(i <= eq6)
			{
				py = (((i-eq5)*(i-eq5))/40) - 186;
			}
			else if(i <= eq7)
			{
				py = (-1*(i-((eq7-eq6)/2 + eq6))*(i-((eq7-eq6)/2 + eq6)))/76 + 50;
			}
			else if(i <= eq8)
			{
				py = -50*Math.tan(i*.005 + 7.3) + 135;
			}
			else if(i <= eq9)
			{
				py = (i-((eq9-eq8)/2 + eq6))*(i-((eq9-eq8)/2 + eq8))/150 - 513;
			}
			else if(i <= eq10)
			{
				py = Math.cbrt(i-(eq9-4))*30 - 109;
			}
			else if(i <= eq11)
			{
				py = 53;
			}
			else if(i <= eq12)
			{
				py = -1*((i-(eq12-190))*(i-(eq12-160))*(i-(eq12-150)))/50000 + 54;
			}
			else if(i <= eq13)
			{
				py = -1*Math.sqrt(i-eq12)*4-100;
			}
			py = py + 800;
			p[i] = new Point2D(i, py);
			pl.getPoints().addAll((double)i, py);
			
		}	
	}

	
	//Used to return a Y-value for any specific X-value
	public double getY(int x)
	{
		
		return p[x].getY();
	}
	
	
	//Used to return a Y-value for any specific X-value
	public double getX(int y)
	{
		
		return p[y].getX();
	}
}
