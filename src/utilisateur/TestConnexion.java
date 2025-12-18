package utilisateur;
	
	//Language : Java
	
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	
	public class TestConnexion {
	
	// Méthode pour créer et retourner un objet Connection
	public static Connection getConnection() {
	   // Paramètres de connexion à la base de données
	   String url = "jdbc:mysql://localhost:3306/gestnote"; // remplacez par votre URL
	   String username = "root"; // remplacez par votre nom d'utilisateur
	   String password = ""; // remplacez par votre mot de passe
	
	   Connection connection = null;
	
	   try {
	       // Charger le driver si nécessaire (optionnel pour JDBC 4.0+)
	       Class.forName("com.mysql.cj.jdbc.Driver");
	
	       // Créer la connexion
	       connection = DriverManager.getConnection(url, username, password);
	       System.out.println("Connexion établie avec succès !");
	   } catch (SQLException e) {
	       System.err.println("Erreur lors de l'établissement de la connexion : " + e.getMessage());
	   } catch (ClassNotFoundException e) {
	       System.err.println("Driver JDBC non trouvé : " + e.getMessage());
	   }
	
	   return connection;
	}
	
	// Exemple d'utilisation
	public static void main(String[] args) {
	   Connection conn = getConnection();
	
	   if (conn != null) {
	       // Ici vous pouvez utiliser la connexion pour exécuter des requêtes SQL
	       try {
	           conn.close(); // toujours fermer la connexion après utilisation
	           System.out.println("Connexion fermée.");
	       } catch (SQLException e) {
	           System.err.println("Erreur lors de la fermeture de la connexion : " + e.getMessage());
	       }
	   }
	}
	}