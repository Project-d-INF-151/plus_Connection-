package utilisateur;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Blob;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

//import note.EnseigRech;


public class EnseigRech extends JFrame{
	
//	les variable
	TestConnexion con =new TestConnexion();
	String path=null;
	byte[] userimage=null;
	Statement pst;
	ResultSet rs;
	JLabel lb1Titre,lb1code,lb1sexe,lb1nom,lb1classe,image1;
	JTextField txtcode,txtnom;
	JComboBox combosexe,comboclasse;
	JButton btnenregistrer,btnsupprimer,btntelecharger;
	JTable table,table1;
	JScrollPane scroll,srcoll1;
	
	public void init() {
		table1=new JTable();
		srcoll1=new JScrollPane();
		srcoll1.setBounds(10,300,770,130);
		srcoll1.setViewportView(table1);
		
	}
	
	
//contructeur	
	public EnseigRech() {
		super.setTitle("mon topit note");
		super.setSize(1000,750); 
		super.setLocationRelativeTo(null);  //centre la fenetre
		super.setResizable(true); // permettre la modificaation de la taille
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fermer tous les procesure lors de l'arret
		JPanel pn = new JPanel();
//		JScrollPane sc= new JScrollPane(pn);
// getconttntpane
		pn.setLayout(null);
		add(pn);
		pn.setBackground(Color.ORANGE);
//		pn.setBackground(new Color(225 , 151, 147));
		
//jlabel
		lb1Titre=new JLabel("Bienvenue sur TOPIC note");
		lb1Titre.setBounds(250,0,600,30); // x y larger longueur comme les margin
		lb1Titre.setFont(new Font("couriel",Font.ITALIC,30));
		lb1Titre.setForeground(new Color (124,200,125));
		
		pn.add(lb1Titre);
//form
		
		//--------------NOM
		lb1nom=new JLabel("NOM");
		lb1nom.setBounds(50,50,600,30); // x y larger longueur comme les margin
		lb1nom.setFont(new Font("couriel",Font.ITALIC,16));
		lb1nom.setForeground(new Color (0,0,125));
		pn.add(lb1nom);
		
		txtnom=new JTextField();
		txtnom.setBounds(200,60,150,30); // x y larger longueur comme les margin
		txtnom.setFont(new Font("couriel",Font.PLAIN,14));
		txtnom.setForeground(new Color (124,200,125));
		pn.add(txtnom);

		
		//--------------code
		lb1code=new JLabel("CODE");
		lb1code.setBounds(50,100,600,30); // x y larger longueur comme les margin
		lb1code.setFont(new Font("couriel",Font.ITALIC,16));
		lb1code.setForeground(new Color (0,0,125));
		pn.add(lb1code);
		
		txtcode=new JTextField();
		txtcode.setBounds(200,100,150,30); // x y larger longueur comme les margin
		txtcode.setFont(new Font("couriel",Font.PLAIN,14));
		txtcode.setForeground(new Color (124,200,125));
		pn.add(txtcode);

		//--------------SEXE
		lb1sexe=new JLabel("SEXE");
		lb1sexe.setBounds(50,150,600,30); // x y larger longueur comme les margin
		lb1sexe.setFont(new Font("couriel",Font.ITALIC,16));
		lb1sexe.setForeground(new Color (0,0,125));
		pn.add(lb1sexe);
		
		combosexe=new JComboBox();
		combosexe.setBounds(200,150,150,30); // x y larger longueur comme les margin
		combosexe.setFont(new Font("couriel",Font.PLAIN,14));
		combosexe.addItem(" ");
		combosexe.addItem("MASCULIN ");
		combosexe.addItem("FEMININ ");
		combosexe.setForeground(new Color (124,200,125));
		pn.add(combosexe);
		
		//--------------CLASSE
		lb1classe=new JLabel("NIVEAU");
		lb1classe.setBounds(50,200,600,30); // x y larger longueur comme les margin
		lb1classe.setFont(new Font("couriel",Font.ITALIC,16));
		lb1classe.setForeground(new Color (0,0,125));
		pn.add(lb1classe);
		
		
		comboclasse=new JComboBox();
		comboclasse.setBounds(200,200,150,30); // x y larger longueur comme les margin
		comboclasse.setFont(new Font("couriel",Font.PLAIN,14));
		comboclasse.addItem(" ");
		comboclasse.addItem("NIVEAU 1");
		comboclasse.addItem("NIVEAU 2");
		comboclasse.addItem("NIVEAU BTS /HDS");
		comboclasse.addItem("MASTER 1");
		comboclasse.addItem("MASTER 2");
		comboclasse.setForeground(new Color (124,200,125));
		pn.add(comboclasse);
		
		
		
		//recherche ------------------------
		

				btntelecharger=new JButton("RECHERCHE");
				btntelecharger.setBounds(370,60,150,30); // x y larger longueur comme les margin
				btntelecharger.setFont(new Font("couriel",Font.ITALIC,16));
				btntelecharger.setForeground(new Color (0,0,125));
				btntelecharger.setBackground(Color.green);
				
				btntelecharger.addActionListener(new java.awt.event.ActionListener () {
					public void actionPerformed(java.awt.event.ActionEvent evt) {
						btntelechargerActionPerformed(evt);
					}
					private void btntelechargerActionPerformed(ActionEvent evt) {
						
						String num;
						
						num=txtcode.getText();
						
						
						
						try {
							String sql="select * from note where util_n="+num;
//							PreparedStatement ps=con.getConnection().prepareStatement(rq);
//							ps.setString(1, num);
							pst=con.getConnection().createStatement();
							rs=pst.executeQuery(sql);
//							rs=pst.executeQuery() ;
							
							if(rs.next()==false) {
								JOptionPane.showMessageDialog(null, "ERREUR : " ,null, JOptionPane.ERROR_MESSAGE);
								txtcode.setText("");;
							}else {
								
								System.out.println("UTIL: " +rs.getString("util_n") + ", MATIERE: " + rs.getString("matiere_n") + ", NOTE: " + rs.getString("note_n")+ "SEMESTRE "+ rs.getString("semestre_n"));
								
								
								
					//			sexe=combosexe.getSelectedItem().toString();
					//			classe=comboclasse.getSelectedItem().toString();
								
								
								
								
								
								while(rs.next()) {
//									DefaultTableModel model = null;
//									model.addRow(new Object [] {
//											rs.getString("util_n"),
//											rs.getString("matiere_n"),
//											rs.getString("note_n"),
//											rs.getString("semestre_n")
											System.out.println("UTIL: " +rs.getString("util_n") + ", MATIERE: " + rs.getString("matiere_n") + ", NOTE: " + rs.getString("note_n")+ "SEMESTRE "+ rs.getString("semestre_n"));
//													                
//									});
											 
										
					//						int id = rs.getInt("id_u");
					//		                String nom = rs.getString("numero_u"); adapter selon vos colonnes
					//		                String age = rs.getString("email_u");        adapter selon vos colonnes
					//
					//		                System.out.println("ID: " + id + ", Nom: " + nom + ", Age: " + age);
									
								}
								
//								txtnom.setText(rs.getString(2).trim());
//								combosexe.setSelectedItem(rs.getString(3).trim());
//								comboclasse.setSelectedItem(rs.getString(4).trim());
//								
//								
//								try {
//									Blob blob1=rs.getBlob("specialite_u");
//									byte[] imagebyte= blob1.getBytes(1, (int) blob1.length());
//									
//									ImageIcon imag = new ImageIcon (new ImageIcon (imagebyte).getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT));
//									image1.setIcon(imag);
//								}catch(Exception e){
//									JOptionPane.showMessageDialog(null, "ERREUR : "+ e.getMessage() ,null, JOptionPane.ERROR_MESSAGE);
//								}
							}
						
							
							
							JOptionPane.showMessageDialog(null, "Eleve Supprimmer ",null, JOptionPane.INFORMATION_MESSAGE);
//							con.maConnection().close();
						}catch (SQLException ex){
							JOptionPane.showMessageDialog(null, "ERREUR : "+ ex.getMessage() ,null, JOptionPane.ERROR_MESSAGE);
						}
//						dispose();
//						EnregistremNote note=new EnregistremNote();
//						note.setVisible(true);
					}
					
				});
				
				pn.add(btntelecharger);	
			
	};


public static void main(String [] agrs) {
	EnseigRech en = new EnseigRech();
	en.setVisible(true);
}
}