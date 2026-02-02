package WWW;

import java.awt.event.KeyEvent;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JPanel;

public class Forme2 {
	static int nbClick=0;
	static JPanel creeComposant () {
	final JPanel label =new JLabel("Le nombre de click est :0");
	JButton bouton =new JButton("calcule le nombre de click");
	bouton.setMnemonic(KeyEvent.VK_C);
	bouton.addActionListener(new ActionListener(){
		public void actionPerformed(ActionEvent e) {
			nbClick++;
			((AbstractButton) label).setText("le nombrfe de clicl est :"+nbClick);	}
	});
	}
	JPanel pane = new JPanel();
	pane.setBorder(BorderFactory.creatEmptyBorder());
	
	
}