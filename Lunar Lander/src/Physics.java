import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class Physics extends AnimationTimer
{
	Craft ship;
	Terrain ground;
	Scene scene;
	Label score;
	double pointbase = 50;
	double scoreVal;
	boolean pointadd = true;
	int falsetime;
	Label velocity;
	double velTemp;
	double shipvelocity;
	Label fuel;
	Label banner;

	Physics(Terrain ground, Craft ship, Scene scene, Label score, double scoreVal, Label velocity, Label fuel, Label banner)
	{
		this.ship = ship;
		this.ground = ground;
		this.scene = scene;
		this.score = score;
		this.scoreVal = scoreVal;
		this.velocity = velocity;
		this.fuel = fuel;
		this.banner = banner;
	}
	public void handle(long now)
	{
		/******************************************************************************
		 *              Ship Movement
		 *****************************************************************************/
		ship.ship.setX(ship.ship.getX() + ship.xvel); // Move the Ship on the X-Axis according to current X Velocity
		ship.ship.setY(ship.ship.getY() + ship.yvel); // Move the Ship on the Y-Axis according to current Y Velocity
		ship.yvel += .0015; // Lunar Gravity
		velTemp = Math.sqrt((ship.xvel * ship.xvel)+(ship.yvel*ship.yvel)); // Velocity Calculation
		/******************************************************************************
		 *       Ship and Terrian Colision Detection w/ victory Condition Testing
		 *****************************************************************************/
		
		if(ship.ship.getX() >= 1600)
		{
			ship.ship.setX(0);
		}
		else if(ship.ship.getX() < 0)
		{
			ship.ship.setX(1599);
		}
		else
		{
			for (int i = 0; i <= ship.ship.getWidth(); i++) // Run collision check for the y values spanning the entire ship
			{
				if((ship.ship.getY()+25) >= ground.getY((int) ship.ship.getX() + i)) // If Ship Y is greater than or equal to the point in the array on the object ground Y axis of the same X value then...
				{
					if(velTemp >= .5)
					{
						ship.ship.setFill(null);
						banner.setTextFill(Color.RED);
						banner.setText("Mission Failed, we'll get them next time. Score: " + Integer.toString((int)scoreVal));
					}
					else
					{
						if(pointadd == true)
						{
							if(ship.ship.getX() > 0 && ship.ship.getX() <= 200)
							{
								scoreVal += pointbase * 2;
								pointadd = false;
							}
							else if(ship.ship.getX() > 540 && ship.ship.getX() <= 630)
							{
								scoreVal += pointbase * 4;
								pointadd = false;
							}
							else if(ship.ship.getX() > 660 && ship.ship.getX() <= 760)
							{
								scoreVal += pointbase * 3;
								pointadd = false;
							}
							else if(ship.ship.getX() > 300 && ship.ship.getX() <= 400)
							{
								scoreVal += pointbase * 2;
								pointadd = false;
							}
							else if(ship.ship.getX() > 1450 && ship.ship.getX() <= 1599)
							{
								scoreVal += pointbase * 2;
								pointadd = false;
							}
							else
							{
								scoreVal += pointbase;
								pointadd = false;
							}
						}
					}
					ship.yvel = 0;
					ship.xvel = 0;
					falsetime = 0;
					
	
				}//end if statement
				else if((ship.ship.getY()+30) < ground.getY((int) ship.ship.getX() + i)) // If Ship Y is greater than or equal to the point in the array on the object ground Y axis of the same X value then...
				{
					if(falsetime <= 1000)
					{
						falsetime++;
					}
					else
					{
						pointadd = true;
					}
	
				}//end if statement
			}// end for loop
		}// end else statement
		

		/******************************************************************************
		 *                             Label Updates
		 *****************************************************************************/
		score.setText("Score: " + Integer.toString((int)scoreVal));
		fuel.setText("Fuel: " + ship.fuelVal);
		
		velTemp = Math.round(velTemp * 1000);//rounding velocity to be better visually on screen
		velTemp /= 100;
		velocity.setText("Velocity(m/s): " + velTemp);
		
		
		
		/******************************************************************************
		 *                     Win/Loss Condition Updates
		 *****************************************************************************/
		
		if(ship.fuelVal == 0 && Math.round(velTemp) == 0)
		{
			banner.setText("Misson Complete, Final Score: " + Integer.toString((int)scoreVal));
			banner.setTextFill(Color.LIMEGREEN);
		}
	}
}
