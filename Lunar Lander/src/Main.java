import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Polyline;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application
{

	public static void main(String[] args)
	{
		launch(args);
	}
	
	Font bold;
	
	public void start(Stage stage)
	{
		/******************************************************************************
		 *                       Create Player Ship with icon 
		 *****************************************************************************/
		Image playerIcon = new Image("Lander.png");
		Rectangle player = new Rectangle(300,100,25,25);
		player.setFill(new ImagePattern(playerIcon));
		player.setStroke(null);
		player.setRotate(90);
		Craft ship = new Craft(player);
		
		/******************************************************************************
		 *               Initilize Variables used for labels and calculations
		 *****************************************************************************/
		final double rotate = 2.5;
		final double minVel = .025;	
		double scoreVal = 0;
		
		/******************************************************************************
		 *                    Initilize and Format labels
		 *****************************************************************************/
		Label score = new Label("Score: " + scoreVal);
		score.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		score.setTextFill(Color.WHITE);
		score.setLayoutX(1380);
		score.setLayoutY(25);
		
		Label fuel = new Label("Fuel: " + ship.fuelVal);
		fuel.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		fuel.setTextFill(Color.WHITE);
		fuel.setLayoutX(1380);
		fuel.setLayoutY(50);
		
		Label velocity = new Label("Velocity: " + ship.fuelVal);
		velocity.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		velocity.setTextFill(Color.WHITE);
		velocity.setLayoutX(1380);
		velocity.setLayoutY(75);
		
		Label banner = new Label("Safely Land to Earn Points");
		banner.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		banner.setTextFill(Color.GREY);
		banner.setLayoutX(600);
		banner.setLayoutY(15);
		
		//Labels Designating Scoring Zones
		Label score1 = new Label("x2");
		score1.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		score1.setTextFill(Color.GREY);
		score1.setLayoutX(100);
		score1.setLayoutY(750);
		
		Label score2 = new Label("x4");
		score2.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		score2.setTextFill(Color.GREY);
		score2.setLayoutX(590);
		score2.setLayoutY(800);
		
		Label score3 = new Label("x3");
		score3.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		score3.setTextFill(Color.GREY);
		score3.setLayoutX(740);
		score3.setLayoutY(200);
		
		Label score4 = new Label("x2");
		score4.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		score4.setTextFill(Color.GREY);
		score4.setLayoutX(350);
		score4.setLayoutY(550);
		
		Label score5 = new Label("x2");
		score5.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
		score5.setTextFill(Color.GREY);
		score5.setLayoutX(1500);
		score5.setLayoutY(650);
		
		/******************************************************************************
		 *               Create Pane bg (Background) and set properties
		 *****************************************************************************/
		Pane bg = new Pane();
		bg.setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));
		bg.setMinSize(1600,900);

		/******************************************************************************
		 *                      Create Ground Terrain Object
		 *****************************************************************************/
		Polyline pl = new Polyline();
		Terrain ground = new Terrain(pl, 1600); //Polyline assumes a length of 1600
		ground.GenTerrain(); //Generate Terrain using Object Function
		pl.setStroke(Color.WHITE); // Set Terrain to look like Old Vector Graphics
		bg.getChildren().addAll(player, pl, score, fuel, velocity, banner,
								score1, score2, score3, score4, score5); // Add Player and Terrain to the Pane
		
		/******************************************************************************
		 *                   Set Scene with Pane as Background
		 *****************************************************************************/
		Scene lvl1 = new Scene(bg);
		
		/******************************************************************************
		 *              Player Ship Control with Physics integration
		 *****************************************************************************/
		Physics p = new Physics(ground, ship, lvl1, score, scoreVal, velocity, fuel, banner);
		p.start();

		lvl1.setOnKeyPressed(new EventHandler<KeyEvent>()
				{
					public void handle(KeyEvent event)
					{
						switch(event.getCode())
						{
						case UP:
							ship.AddVel(minVel);
							break;
						case LEFT:
							ship.SpinL(rotate);
							break;
						case RIGHT:
							ship.SpinR(rotate);
							break;
						default:
							break;
						}
						
					}
			
				}
				);
	
		/******************************************************************************
		 *                   Stage setup and construction
		 *****************************************************************************/
		stage.setScene(lvl1);
		stage.setTitle("Lunar Lander - Kyle Sellers");
		stage.setMaxHeight(900);
		stage.setMaxWidth(1600);
		stage.show();
	}
}
