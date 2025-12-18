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


public class Util_con extends JFrame{
	
	
	
//	les variable
	TestConnexion con =new TestConnexion();
	String path=null;
	byte[] userimage=null;
	Statement pst, pst_1;
	ResultSet rs,rs_1;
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
	public Util_con() throws SQLException {
		super.setTitle("mon topit noteddd");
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
		lb1Titre=new JLabel("Affichage des notes");
		lb1Titre.setBounds(250,0,600,30); // x y larger longueur comme les margin
		lb1Titre.setFont(new Font("couriel",Font.ITALIC,30));
		lb1Titre.setForeground(new Color (124,200,125));
		
		pn.add(lb1Titre);
//form
		
		//--------------NOM
		lb1nom=new JLabel("NOM :");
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
		lb1code=new JLabel("MATRICULE :");
		lb1code.setBounds(50,100,600,30); // x y larger longueur comme les margin
		lb1code.setFont(new Font("couriel",Font.ITALIC,16));
		lb1code.setForeground(new Color (0,0,125));
		pn.add(lb1code);
		
		txtcode=new JTextField();
		txtcode.setBounds(200,100,150,30); // x y larger longueur comme les margin
		txtcode.setFont(new Font("couriel",Font.PLAIN,14));
		txtcode.setForeground(new Color (124,200,125));
		pn.add(txtcode);

		

		
		
		
		
//		num=txtcode.getText();
//		nom=txtnom.getText();
//////////////		// BOUTON***************************
				//enregistre--------------------------
				btnenregistrer=new JButton("RECHERCHE");
				btnenregistrer.setBounds(200,250,150,30); // x y larger longueur comme les margin
				btnenregistrer.setFont(new Font("couriel",Font.ITALIC,16));
				btnenregistrer.setForeground(new Color (0,0,125));
				btnenregistrer.setBackground(Color.green);
				
				btnenregistrer.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent ev) {
						String num = null;
						String nom = null;
						
						
						
						num=txtcode.getText();
						nom=txtnom.getText();
						System.out.println("bonjour reussi"+nom );
						System.out.println("bonjour reussi"+num);
						
						
						if(num != null && nom != null) {
							//liste eleve
									DefaultTableModel model= new DefaultTableModel();
									init();
									pn.add(srcoll1);
									model.addColumn("N_1");
									model.addColumn("semestre");
									model.addColumn("matiere");
									model.addColumn("note");
									
									
									
									table1.setModel(model);
									String sql="SELECT * FROM note WHERE util_n="+num;
									String sql_2="SELECT * FROM utilisateur WHERE numero_u='"+num;
									System.out.println(1);
									System.out.println("avant");
									
									System.out.println("avant");
									try {
										System.out.println(2);
							
							//			System.out.println(con.maConnection().createStatement());
										System.out.println("apres");
										pst=con.getConnection().createStatement();
										rs=pst.executeQuery(sql);
										
//										pst_1=con.getConnection().createStatement();
//										
//										rs_1=pst_1.executeQuery(sql_2);
//										while(rs_1.next()) {
//												
//										
//													int nom_u = rs_1.getInt("nom_u");
//												                String fac = rs_1.getString("faculté_u"); //adapter selon vos colonnes
//												                String niv = rs_1.getString("niveau _u");   //     adapter selon vos colonnes
//										
//												                System.out.println("Nom: " + nom_u + ",faculte : " + fac + ", niveau: " + niv);
//										
//										
//										}
										
										
							//			sexe=combosexe.getSelectedItem().toString();
							//			classe=comboclasse.getSelectedItem().toString();
										
										int i=0;
										while(rs.next()) {
											i++;
											model.addRow(new Object [] {
													rs.getString(i),
													rs.getString("semestre_n"),
													rs.getString("matiere_n"),
													rs.getString("note_n")
													
													
													
													
													
								
													
													
												
							//						int id = rs.getInt("id_u");
							//		                String nom = rs.getString("numero_u"); adapter selon vos colonnes
							//		                String age = rs.getString("email_u");        adapter selon vos colonnes
							//
							//		                System.out.println("ID: " + id + ", Nom: " + nom + ", Age: " + age);
											});
							//				System.out.println(rs.next()+"l");
//											int id = rs.getInt("id_u");
//							                String nomp = rs.getString("numero_u");// adapter selon vos colonnes
//							                String age = rs.getString("email_u");     //   adapter selon vos colonnes
							
//							                System.out.println("ID: " + id + ", Nom: " + nomp + ", Age: " + age);
										}
										
									}catch(Exception e) {
										JOptionPane.showMessageDialog(null, "ERREUR : "+ e.getMessage() ,null, JOptionPane.ERROR_MESSAGE);
									}
									table1.addMouseListener(new java.awt.event.MouseAdapter() {
										public void mouseReleased(java.awt.event.MouseEvent evt) {
											table1MouseeReleased(evt);
										}
										
										
										private void table1MouseeReleased(MouseEvent evt) {
											int selectionner =table1.getSelectedRow();
											DefaultTableModel model=(DefaultTableModel) table1.getModel();
											txtcode.setText(model.getValueAt(selectionner, 0).toString());
											txtnom.setText(model.getValueAt(selectionner, 1).toString());
											combosexe.setSelectedItem(model.getValueAt(selectionner, 2).toString());
											comboclasse.setSelectedItem(model.getValueAt(selectionner, 3).toString());
											
										}
									
									});
									 num = null;
									 nom = null;
									 txtcode.getText();
									txtnom.getText();
							}
					}
						
				});
				
				
				pn.add(btnenregistrer);		
		

		
		
		
	}
	
	public static void main(String [] agrs) {
		System.out.println("avant");
		Util_con en;
		try {
			en = new Util_con();
			en.setVisible(true);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
}

