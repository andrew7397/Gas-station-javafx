package application;
import Memento.rifornimentoObj;
/**
 * Classe identificante di un distributore
 * @author Andrea
 *
 */
public class Distributore {

		private int id;
		/**
		 * @param id id del distributore creato
		 */
		public Distributore (int id) {
			this.id = id;
		}
		/**
		 * Metodo invocato quando un distributore richiede all admin l acquisto del carburante
		 * @param rifornimentoOggetto consultare la classe rifornimentoOggetto
		 */
		public float rifornisciCarburante (rifornimentoObj rifornimentoOggetto) {
			Admin admin = Admin.getIstance();
			switch (rifornimentoOggetto.getSceltaCarburante() )
			{
			case("benzina"):
				admin.acquistoBenzina(rifornimentoOggetto.getQuantita(),id,rifornimentoOggetto.getPagamento());
				return (float)rifornimentoOggetto.getQuantita()/admin.getPrezzoBenzina();
			case("diesel"):
				admin.acquistoDiesel(rifornimentoOggetto.getQuantita(),id,rifornimentoOggetto.getPagamento());
				return (float)rifornimentoOggetto.getQuantita()/admin.getPrezzoDiesel();
			case("gpl"):
				admin.acquistoGpl(rifornimentoOggetto.getQuantita(),id,rifornimentoOggetto.getPagamento());
				return (float)rifornimentoOggetto.getQuantita()/admin.getPrezzoGpl();
			}
			return 0;
			
			
		}
		
		
		
		
		
		
}
