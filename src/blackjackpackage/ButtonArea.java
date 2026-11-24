package blackjackpackage;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JButton;
import javax.swing.JPanel;

import blackjackpackage.handpackage.PlayerHand;
import utilities.EventBus;
import utilities.SoundBus;
import utilities.SwingUtils;

public class ButtonArea extends JPanel{
	JButton hit, stand, split, discard;
	private final String BUTTON_PATH = "BlackJack/blackJackButtons/";
	
	private final String SFX_PATH = "button/";
	private final String HOVER_SFX = SFX_PATH + "hover.wav";
	private final String PRESSED_SFX = SFX_PATH + "pressed.wav";
	private final String RELEASE_SFX = SFX_PATH + "release.wav";
	private final String NO_SFX =  SFX_PATH + "no.wav";
	private final String DISCARD_SFX = SFX_PATH + "discard.wav";
	
	private final String HIT_PATH = BUTTON_PATH + "hit/";
	private final String STAND_PATH = BUTTON_PATH + "stand/";
	private final String SPLIT_PATH = BUTTON_PATH + "split/";
	private final String DISCARD_PATH = BUTTON_PATH + "discard/";
	
	private JButton[] buttons = new JButton[4];
	
	BlackJackArea blackJack;
	
	public ButtonArea(BlackJackArea blackJackArea) 
	{
		this.blackJack = blackJackArea;
		this.setPreferredSize(new Dimension(0, 48));
		//this.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
		this.setOpaque(false);
		this.setBackground(Color.RED);
		
		hit = SwingUtils.createJButton(
				HIT_PATH + "hit.png",
				HIT_PATH + "hit_highlight.png",
				HIT_PATH + "hit_pressed.png", 
				HIT_PATH + "hit_disable.png",
				HOVER_SFX,
				PRESSED_SFX,
				RELEASE_SFX
		);
		stand = SwingUtils.createJButton(
				STAND_PATH + "stand.png",
				STAND_PATH + "stand_highlight.png",
				STAND_PATH + "stand_pressed.png", 
				STAND_PATH + "stand_disable.png",
				HOVER_SFX,
				PRESSED_SFX,
				RELEASE_SFX
		);
		split = SwingUtils.createJButton(
				SPLIT_PATH + "split.png",
				SPLIT_PATH + "split_highlight.png", 
				SPLIT_PATH + "split_pressed.png", 
				SPLIT_PATH + "split_disable.png",
				HOVER_SFX,
				PRESSED_SFX,
				RELEASE_SFX
		);
		discard = SwingUtils.createJButton(
				DISCARD_PATH + "discard.png", 
				DISCARD_PATH + "discard_highlight.png",
				DISCARD_PATH + "discard_pressed.png",
				DISCARD_PATH + "discard_disable.png",
				HOVER_SFX,
				PRESSED_SFX,
				RELEASE_SFX
		);
		buttons[0] = hit;
		buttons[1] = stand;
		buttons[2] = split;
		buttons[3] = discard;
		
		this.add(hit);
		this.add(stand);
		this.add(split);
		this.add(discard);
		setUpHit();
		setUpStand();
		setUpSplit();
		setUpDiscard();
	}
	
	public void setButtonsActivated(boolean isEnabled) {
		for (JButton button : buttons) {
			button.setEnabled(isEnabled);
		}
	}
	
	public void setButtonsActivated(boolean isEnabled, int exceptionIndex) {
		for (JButton button : buttons) {
			if (button != buttons[exceptionIndex]) {
				button.setEnabled(isEnabled);
			}
		}
	}
	
	private void setUpHit() {
		hit.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				onHit();
			}
		});
	}
	
	private void setUpStand() {
		stand.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				onStand();
			}
		});
		
	}
	
	private void setUpSplit() {
		split.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				onSplitPressed();
			}
		});
	}
	
	private void setUpDiscard() {
		discard.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				onDiscard();
			}
			
		});
	}
	
	private void onDiscard() {
		if (blackJack.playerHand.getSelectedCards().size() == blackJack.playerHand.getCards().size() 
			||blackJack.playerHand.getSelectedCards().isEmpty()) {
			
			try {
				SoundBus.playSFX(NO_SFX);
			} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {}
			return;
		}
		blackJack.playerHand.removeSelectedCards();
		EventBus.currentMatch.infoArea.updateDebtLabel(blackJack.playerHand.getDebt());
		EventBus.currentMatch.debtCounter =  blackJack.playerHand.getDebt();
		blackJack.getScoreArea().updateScoreLabel();
		
		try {
			SoundBus.playSFX(DISCARD_SFX);
		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {}
		
		if (blackJack.playerHand.verifySplit()) 
		{
			blackJack.buttonArea.split.setEnabled(true);
		} else {
			blackJack.buttonArea.split.setEnabled(false);
		}
	}
	
	private void onStand() {
		EventBus.currentMatch.rightArea.getBottom().getButtons().setButtonActivity(false);
		blackJack.playerHand.applyUnoCards();
		blackJack.playerHand.applyDebt();
		setButtonsActivated(false);
		blackJack.getEnemyHand().reveal();
		blackJack.getScoreArea().updateScoreLabel();
		
		if (blackJack.getEnemyHand().getScore() > ((EventBus.currentMatch.getNatural() * 16) / 21)) {
			System.out.println((EventBus.currentMatch.getNatural() * 16) / 21);
			EventBus.currentMatch.checkTimer();
		} else {
			System.out.println((EventBus.currentMatch.getNatural() * 16) / 21);
		}
		
	}
	
	private void onHit() {
		EventBus.currentMatch.addCard(blackJack.playerHand);

		blackJack.getScoreArea().updateScoreLabel();
		
		if (blackJack.playerHand.getScore() > EventBus.currentMatch.getNatural()) {
			setButtonsActivated(false);
			EventBus.currentMatch.checkTimer();		
			
		} else if (blackJack.playerHand.getScore() == EventBus.currentMatch.getNatural() && blackJack.playerHand.getDebt() <= 0) {
			setButtonsActivated(false);
			EventBus.currentMatch.checkTimer();
		}
		
	}
	
	private void onSplitPressed() {
		blackJack.playerHand.setDebt(blackJack.playerHand.getDebt() / 2);
		EventBus.currentMatch.rightArea.addNatural(blackJack.playerHand.getDebt() % 2);
		
		blackJack.playerHands.addLast(new PlayerHand());
		blackJack.playerHands.getLast().addNewCard(EventBus.currentMatch.blackJack.playerHands.getFirst().getCards().get(1));
		blackJack.playerHands.getFirst().removeCard(EventBus.currentMatch.blackJack.playerHands.getFirst().getCards().get(1));
		blackJack.getScoreArea().setPlayerLabelText("" + EventBus.currentMatch.blackJack.playerHand.getScore());
		blackJack.playerHand.revalidate();
		blackJack.playerHand.repaint();
		
		EventBus.currentMatch.infoArea.updateDebtLabel(blackJack.playerHand.getDebt());
		EventBus.currentMatch.blackJack.getScoreArea().updateScoreLabel();
		split.setEnabled(false);
    }
}
