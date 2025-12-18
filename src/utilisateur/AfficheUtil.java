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


public class AfficheUtil extends JFrame{
	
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
		public AfficheUtil() {
			System.out.println("bonjour");
			super.setTitle("mon topit note");
			super.setSize(1000,750); 
			super.setLocationRelativeTo(null);  //centre la fenetre
			super.setResizable(true); // permettre la modificaation de la taille
			super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fermer tous les procesure lors de l'arret
			JPanel pn = new JPanel();
//			JScrollPane sc= new JScrollPane(pn);
	// getconttntpane
			pn.setLayout(null);
			add(pn);
			pn.setBackground(Color.ORANGE);
//			pn.setBackground(new Color(225 , 151, 147));
			
	//jlabel
			lb1Titre=new JLabel("Bienvenue sur TOPIC note");
			lb1Titre.setBounds(250,0,600,30); // x y larger longueur comme les margin
			lb1Titre.setFont(new Font("couriel",Font.ITALIC,30));
			lb1Titre.setForeground(new Color (124,200,125));
			
			pn.add(lb1Titre);
	//form
			
			//--------------NOM
			lb1nom=new JLabel("CODE");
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
			lb1code=new JLabel("NOM");
			lb1code.setBounds(50,100,600,30); // x y larger longueur comme les margin
			lb1code.setFont(new Font("couriel",Font.ITALIC,16));
			lb1code.setForeground(new Color (0,0,125));
			pn.add(lb1code);
			
			txtcode=new JTextField();
			txtcode.setBounds(200,100,150,30); // x y larger longueur comme les margin
			txtcode.setFont(new Font("couriel",Font.PLAIN,14));
			txtcode.setForeground(new Color (124,200,125));
			pn.add(txtcode);
		
		// BOUTON***************************
				//enregistre--------------------------
//				btnenregistrer=new JButton("ENREGISTRER");
//				btnenregistrer.setBounds(200,250,150,30); // x y larger longueur comme les margin
//				btnenregistrer.setFont(new Font("couriel",Font.ITALIC,16));
//				btnenregistrer.setForeground(new Color (0,0,125));
//				btnenregistrer.setBackground(Color.green);
//				
//				btnenregistrer.addActionListener(new ActionListener() {
//					public void actionPerformed(ActionEvent ev) {
//						String num,nom,sexe,classe;
//						
//						num=txtcode.getText();
//						nom=txtnom.getText();
//						sexe=combosexe.getSelectedItem().toString();
//						classe=comboclasse.getSelectedItem().toString();
//						
//						String rq="insert into utilisateur(numero_u,email_u,passew_u,statut_u,faculté_u,specialite_u) values (?,?,?,?,?,?)";
//						try {
//							PreparedStatement ps=con.getConnection().prepareStatement(rq);
//							ps.setInt(1, 12554852);
//							ps.setString(2, num);
//							ps.setString(3, nom);
//							ps.setString(4, sexe);
//							ps.setString(5, classe);
//							ps.setBytes(6, userimage);
//							
//							ps.executeUpdate();
//							
//							JOptionPane.showMessageDialog(null, "Eleve Enregistrer ",null, JOptionPane.INFORMATION_MESSAGE);
//							con.getConnection().close();
//						}catch (SQLException ex){
//							JOptionPane.showMessageDialog(null, "ERREUR : "+ ex.getMessage() ,null, JOptionPane.ERROR_MESSAGE);
//						}
//					}
//				});
//				
//				
//				pn.add(btnenregistrer);		
				
				//SUPPRIMER ********************------------------------
				
//				btnsupprimer=new JButton("SUPPRIMEER");
//				btnsupprimer.setBounds(370,250,150,30); // x y larger longueur comme les margin
//				btnsupprimer.setFont(new Font("couriel",Font.ITALIC,16));
//				btnsupprimer.setForeground(new Color (0,0,125));
//				btnsupprimer.setBackground(Color.green);
//				
//				btnsupprimer.addActionListener(new ActionListener() {
//					public void actionPerformed(ActionEvent ev) {
//						String num;
//					
//						
//						num=txtcode.getText();
//						
//						
//						String rq="delete from utilisateur where numero_u='"+num+"'";
//						try {
//							pst=con.getConnection().createStatement();
//							pst.executeUpdate(rq);
//							
//							
//							JOptionPane.showMessageDialog(null, "Eleve Supprimmer ",null, JOptionPane.INFORMATION_MESSAGE);
//							con.getConnection().close();
//						}catch (SQLException ex){
//							JOptionPane.showMessageDialog(null, "ERREUR : "+ ex.getMessage() ,null, JOptionPane.ERROR_MESSAGE);
//						}
//						dispose();
//						AfficheUtil note=new AfficheUtil();
//						note.setVisible(true);
//					}
//				});
//				
//				pn.add(btnsupprimer);	
				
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
						
						String nom;
						
//						num=txtcode.getText();
						nom=txtnom.getText();
						
						System.out.println("bonjour1"+nom);
						if(nom != null) {
							//liste eleve
									DefaultTableModel model= new DefaultTableModel();
									init();
									pn.add(srcoll1);
									model.addColumn("code");
									model.addColumn("nom");
									model.addColumn("sexe");
									model.addColumn("classe");
									
									
									
									table1.setModel(model);
									String sql="SELECT * FROM utilisateur WHERE nom_u='"+nom+"'";
									System.out.println(1);
									System.out.println("avant");
									
									System.out.println("avant");
									try {
										System.out.println(2);
							
							//			System.out.println(con.maConnection().createStatement());
										System.out.println("apres");
										pst=con.getConnection().createStatement();
										rs=pst.executeQuery(sql);
										
										
										
							//			sexe=combosexe.getSelectedItem().toString();
							//			classe=comboclasse.getSelectedItem().toString();
										
										
										while(rs.next()) {
											model.addRow(new Object [] {
													rs.getString("id_u"),
													rs.getString("numero_u"),
													rs.getString("email_u"),
													rs.getString("statut_u")
												
							//						int id = rs.getInt("id_u");
							//		                String nom = rs.getString("numero_u"); adapter selon vos colonnes
							//		                String age = rs.getString("email_u");        adapter selon vos colonnes
							//
							//		                System.out.println("ID: " + id + ", Nom: " + nom + ", Age: " + age);
											});
							//				System.out.println(rs.next()+"l");
							//				int id = rs.getInt("id_u");
							//                String nomp = rs.getString("numero_u"); adapter selon vos colonnes
							//                String age = rs.getString("email_u");        adapter selon vos colonnes
							//
							//                System.out.println("ID: " + id + ", Nom: " + nomp + ", Age: " + age);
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
							}
						
						try {
							String rq="SELECT * FROM utilisateur WHERE nom_u=?";
							PreparedStatement ps=con.getConnection().prepareStatement(rq);
							ps.setString(1,nom);
							System.out.println("bonjour");
							rs=ps.executeQuery() ;
							
							
							if(rs.next()==false) {
								JOptionPane.showMessageDialog(null, "ERREUR 111 : " ,null, JOptionPane.ERROR_MESSAGE);
								txtcode.setText("");;
								
							}else {
								System.out.println("bonjourr   e");
								txtnom.setText(rs.getString(2).trim());
								combosexe.setSelectedItem(rs.getString(3).trim());
								comboclasse.setSelectedItem(rs.getString(4).trim());
								
								try {
									Blob blob1=rs.getBlob("specialite_u");
									byte[] imagebyte= blob1.getBytes(1, (int) blob1.length());
									
									ImageIcon imag = new ImageIcon (new ImageIcon (imagebyte).getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT));
									image1.setIcon(imag);
								}catch(Exception e){
									JOptionPane.showMessageDialog(null, "ERREUR 222 : "+ e.getMessage() ,null, JOptionPane.ERROR_MESSAGE);
								}
							}
							
							
							
							JOptionPane.showMessageDialog(null, "Eleve Supprimmer ",null, JOptionPane.INFORMATION_MESSAGE);
							con.getConnection().close();
						}catch (SQLException ex){
							JOptionPane.showMessageDialog(null, "ERREUR 333: "+ ex.getMessage() ,null, JOptionPane.ERROR_MESSAGE);
						}
//						dispose();
//						EnregistremNote note=new EnregistremNote();
//						note.setVisible(true);
					}
					
				});
				
				pn.add(btntelecharger);	
				
				
		//liste eleve
				DefaultTableModel model= new DefaultTableModel();
				init();
				pn.add(srcoll1);
				model.addColumn("code");
				model.addColumn("nom");
				model.addColumn("sexe");
				model.addColumn("classe");
				
				table1.setModel(model);
				String sql="select * from utilisateur order by id_u desc";
				try {
					pst=con.getConnection().createStatement();
					rs=pst.executeQuery(sql);
					while(rs.next()) {
						model.addRow(new Object [] {
								rs.getString(0),
								rs.getString(1),
								rs.getString(2),
								rs.getString(3)
						});
						
					}
					con.getConnection().close();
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
			}
			
			public static void main(String [] agrs) {
				AfficheUtil en = new AfficheUtil();
				en.setVisible(true);
			}
		
}


	