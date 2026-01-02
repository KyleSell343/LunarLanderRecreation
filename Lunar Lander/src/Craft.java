import javafx.scene.shape.Rectangle;

public class Craft
{

	Rectangle ship;
	double xvel = 1.5; // ship starts with momentum
	double yvel;
	double velocity;
	double xthrust;
	double ythrust;
	double fuelVal = 200;
	double rot;
	double deltafuel= .5;
	
	
	Craft()
	{
		
	}
	
	Craft(Rectangle ship)
	{
	this.ship = ship;
	rot = ship.getRotate();
	}
	
	public void SpinR(double deg)
	{	
			rot = ship.getRotate();
			//Change ship orientation to between 0 and 360 degrees
				while(rot >= 360)
				{
					rot -= 360;
				}
				while(rot < 0)
				{
					rot += 360;
				}
			ship.setRotate(rot + deg);
			
	}
	
	public void SpinL(double deg)
	{
			rot = ship.getRotate();
			//Change ship orientation to between 0 and 360 degrees
				while(rot >= 360)
				{
					rot -= 360;
				}
			
				while(rot < 0)
				{
					rot += 360;
				}
			
			ship.setRotate(rot - deg);
			
	}
	public void AddVel(double velocityVector)
	{
		if(fuelVal> 0)
		{
			fuelVal-= deltafuel;
			rot = ship.getRotate();
			//Change ship orientation to between 0 and 360 degrees
				while(rot >= 360)
				{
					rot -= 360;
				}
				while(rot < 0)
				{
					rot += 360;
				}
				
				
				/******************************************************************************
				 *              		Velocity Vector Calculation
				 *****************************************************************************/
			if(rot >= 0 && rot < 90) // Quadrant I
			{
				rot = rot * 0.0174533; //Convert Rot from degrees to radians ( pi/180 = 0.0174533)
				xthrust = velocityVector * Math.sin(rot);
				xvel += xthrust;
				ythrust = velocityVector * Math.cos(rot);
				yvel -= ythrust;
			}
			else if(rot >= 90 && rot < 180)//Quadrant II
			{
				rot = rot * 0.0174533; //Convert Rot from degrees to radians ( pi/180 = 0.0174533)
				xthrust = velocityVector * Math.sin(rot);
				xvel += xthrust;
				ythrust = velocityVector * Math.cos(rot);
				yvel -= ythrust;
			}
			else if(rot >= 180 && rot < 270)//Quadrant III
			{
				rot = rot * 0.0174533; //Convert Rot from degrees to radians ( pi/180 = 0.0174533)
				xthrust = velocityVector * Math.sin(rot);
				xvel += xthrust;
				ythrust = velocityVector * Math.cos(rot);
				yvel -= ythrust;
			}
			else if(rot >= 270 && rot < 360)//Quadrant IV
			{
				rot = rot * 0.0174533; //Convert Rot from degrees to radians ( pi/180 = 0.0174533)
				xthrust = velocityVector * Math.sin(rot);
				xvel += xthrust;
				ythrust = velocityVector * Math.cos(rot);
				yvel -= ythrust;
			}
			/*
			 * To calculate the directional velocity of the ship I must use a consatant variable (velocityVector)
			 * to dictate the magnitude of the vector. We know the angle and magnitude of the vector, but must imput 
			 * the directional velocity as horizontal and vertical velocities proportional to the magnitude and angle 
			 * of the ship. Since the calculated velocities are added to the current velocity, the actual magnitude of
			 * the ship is going to differ from the static one used to add to the ships current velocity.
			 * The calculated velocity below uses the current x and y velocity to calculate the magnitude
			 * of the ships current vector. This vector cannot be accuratley called a velocity as it only includes a
			 * speed with no correlation do direction.
			 */
			velocity = Math.sqrt((xvel*xvel)+(yvel*yvel));
		}
	}
}
