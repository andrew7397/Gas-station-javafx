package Memento;
/**
 * Classe Originator per Pattern Memento
 */
public class Originator {
 
    private rifornimentoObj originatorState;
    /**
     * Classe innestata Memento per il Pattern Memento
     * @author Andrea
     *
     */
    
    public class Memento {
    	 
        private rifornimentoObj mementoState;
 
        private rifornimentoObj getMementoState() {
        	
            return this.mementoState;
        }
 
        private void setMementoState(rifornimentoObj originatorState) {
            this.mementoState = originatorState;
        }
    }
 
    
    
    
    
    
    
    
    public void setOriginatorState(rifornimentoObj state) {
        originatorState = state;
        
    }
 
    public rifornimentoObj getOriginatorState() {
        return originatorState;
    }
 
    public Memento createMemento() {
        Memento memento = new Memento();
        memento.setMementoState( originatorState );
        return memento;
    }
 
    public void restoreMemento(Memento memento) {
    	
        originatorState = memento.getMementoState();
        
    }
 
   
}