import jade.core.*;
import jade.core.behaviours.*;
import jade.lang.acl.ACLMessage;
import jade.domain.FIPAAgentManagement.ServiceDescription;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.util.*;

public class ClientAgent extends Agent {

	private Logger myLogger = Logger.getMyLogger(getClass().getName());

	private class ClientAgentBehaviour extends OneShotBehaviour {

		public ClientAgentBehaviour(Agent a) {
			super(a);
		}

		public void action() {
			AID server = findServerAgent();

            ACLMessage req = new ACLMessage(ACLMessage.REQUEST);

            req.addReceiver(server);
            req.setContent("Movies");

            send(req);

            System.out.println(getLocalName() + " send a request for movies.");

            ACLMessage movieMsg = blockingReceive();

            if(movieMsg.getPerformative() == ACLMessage.INFORM) {
                String moviesFromServer = movieMsg.getContent();
                System.out.println("Server send the movies: " + moviesFromServer);
            }
		}
	} // END of inner class ClientAgentBehaviour

    private AID findServerAgent() {
		DFAgentDescription template = new DFAgentDescription();
		ServiceDescription sd = new ServiceDescription();
		sd.setType("ServerAgent");
		template.addServices(sd);
		try {
			DFAgentDescription[] result = DFService.search(this, template); 
			System.out.println("Found the server agents.");
			if(result.length > 0) {
                return result[0].getName();
            }
		}
		catch (FIPAException fe) {
			fe.printStackTrace();
		}
		return null;
	}

	protected void setup() {
		// Registration with the DF 
		DFAgentDescription dfd = new DFAgentDescription();
		ServiceDescription sd = new ServiceDescription();   
		sd.setType("ClientAgent"); 
		sd.setName(getName());
		sd.setOwnership("TILAB");
		dfd.setName(getAID());
		dfd.addServices(sd);
		try {
			DFService.register(this,dfd);
			ClientAgentBehaviour ClientBehaviour = new  ClientAgentBehaviour(this);
			addBehaviour(ClientBehaviour);
		} catch (FIPAException e) {
			myLogger.log(Logger.SEVERE, "Agent "+getLocalName()+" - Cannot register with DF", e);
			doDelete();
		}
	}
}


// javac -cp "jade.jar;." ServerAgent.java ClientAgent.java

// java -cp "jade.jar;." jade.Boot -agents server:ServerAgent;Gimantha:ClientAgent;Nazik:ClientAgent