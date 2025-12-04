import io.grpc.stub.StreamObserver;
import stub.Presence;
import stub.SalutationGrpc;

public class MessageService extends SalutationGrpc.SalutationImplBase {
    @Override
    public StreamObserver<Presence.SalutRequest> message(StreamObserver<Presence.SalutResponse> responseObserver) {
        return new StreamObserver<>() {
            StringBuilder names = new StringBuilder();
            @Override
            public void onNext(Presence.SalutRequest request) {
// Traite chaque message envoyé par le client
                names.append(request.getName()).append(", ");
            }
            @Override
            public void onError(Throwable t) {
                System.err.println("Erreur reçue : " + t.getMessage());
            }
            @Override
            public void onCompleted() {
// Envoie une réponse au client une fois que tous les messages sont reçus
                String responseMessage = "Salut à tous : " + names.toString();
                Presence.SalutResponse response = Presence.SalutResponse.newBuilder()
                        .setMessage(responseMessage)
                        .build();
                responseObserver.onNext(response);
                responseObserver.onCompleted();
            }
        };
    }
}