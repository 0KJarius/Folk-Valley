package mainpackage;
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import savepackage.SaveManager;
import utilities.EventBus;
import utilities.GlobalConstants;
import utilities.Signal;
import utilities.SwingUtils;

public class MainFrame extends JFrame{
	public static final MainFrame FRAME = new MainFrame();
	
	private JPanel currentPanel;
	JLayeredPane baseLayer;
	
	private MainFrame() {
		this.setIconImage(SwingUtils.getImage("icon.png").getImage());
		this.setTitle("Folk Valley 2: Reign Of The Monopoly Man");
		this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        try {
			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException| UnsupportedLookAndFeelException e) {}

        this.setResizable(false);
        this.setLayout(new BorderLayout());
        
        baseLayer = new JLayeredPane();
        baseLayer.setPreferredSize(GlobalConstants.SCREEN_SIZE);
        currentPanel = new JPanel();
        this.add(baseLayer, BorderLayout.CENTER);
        this.pack();
        
        this.addWindowListener(new WindowAdapter() {

			@Override
			public void windowClosing(WindowEvent e) {
				SaveManager.saveGame();
				super.windowClosing(e);
			}
        	
        	
        });
	}
	
	public static MainFrame getInstance() {
		return FRAME;
	}
	
	public void setScreen(JPanel panel) 
	{
		if (currentPanel != null) {
			baseLayer.remove(currentPanel);
		}
		
		currentPanel = panel;
		baseLayer.add(currentPanel, JLayeredPane.DEFAULT_LAYER);
		this.pack();
		baseLayer.repaint();
		baseLayer.revalidate();
		
	}
	
	public void layerOnScreen(JComponent component, Integer layer) 
	{
		baseLayer.add(component, layer);
		baseLayer.repaint();
		baseLayer.revalidate();
	}
	
	public void removeLayer(JComponent component) {
		baseLayer.remove(component);
		baseLayer.repaint();
		baseLayer.revalidate();
	}
}
