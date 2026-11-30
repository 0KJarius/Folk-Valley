package entitypackage.enemypackage;

import blackjackpackage.BlackJackScreen;
import blackjackpackage.custom_matchpackage.tutorial.TutorialMatch;
import cutscenepackage.CutsceneLines;

public class HaoTwo extends Enemy{
	public HaoTwo() {
		super(
				200, 
				"Hao II", 
				"persuer.png", 
				"Mentor guy I guess... Do you even know this guy??", 
				new CutsceneLines[] {
						new CutsceneLines("", "Hey, kid!", "normal"),
						new CutsceneLines("", "You finally awake?", "normal"),
						new CutsceneLines("", "Damn, don't scare me like that. I thought you were wisped away.", "normal"),
						new CutsceneLines("", "What?", "normal"),
						new CutsceneLines("", "Who am I?", "normal"),
						new CutsceneLines("", "Hahahahaha don't be silly you know me...", "normal"),
						new CutsceneLines("", "You know me right?", "normal"),
						new CutsceneLines("", "Anyways, how bout we play some good old Folk Valley BlackJack! You know how to play?", "normal"),
						new CutsceneLines("", "Dice???", "normal"),
						new CutsceneLines("", "Pursuser???", "normal"),
						new CutsceneLines("", "Kid, I have no idea what you're talking about...", "normal"),
						new CutsceneLines("", "Looks like you'll need a refresher.", "normal"),
						new CutsceneLines("", "Leaf it to me!", "normal")
				},
				new CutsceneLines[] {
						new CutsceneLines("", "Geez kid, looks like you're good.", "normal"),
						new CutsceneLines("", "You sure you didn't know how to play??", "normal"),
						new CutsceneLines("", "Well, in any case, you're ready!", "normal"),
						new CutsceneLines("", "Run off now and have fun.", "normal")
				}, 
				"placeHolder", 
				"pursuer.png"
		);
	}

	@Override
	public BlackJackScreen getMatch() {
		return new TutorialMatch();
	}
	
	@Override
	public BlackJackScreen getMatch(int natural) {
		return new TutorialMatch(natural);
	}

}
