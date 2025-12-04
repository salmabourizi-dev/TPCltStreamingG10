import io.grpc.stub.StreamObserver;
import stub.MultiplicationGrpc;
import stub.MultiplicationOuterClass;

public class MultiplicationService extends MultiplicationGrpc.MultiplicationImplBase {
    @Override
    public void getMultiplicationTable(MultiplicationOuterClass.MultiplicationRequest request,
                                       StreamObserver<MultiplicationOuterClass.MultiplicationResponse> responseObserver) {
        int nombre = request.getNombre();
        int limite = request.getLimite();

        try {
            if (limite <= 0) {
                responseObserver.onError(new IllegalArgumentException("Limite doit être > 0"));
                return;
            }

            for (int i = 1; i <= limite; i++) {
                String result = nombre + " x " + i + " = " + (nombre * i);
                MultiplicationOuterClass.MultiplicationResponse response = MultiplicationOuterClass.MultiplicationResponse.newBuilder()
                        .setResultat(result)
                        .build();
                responseObserver.onNext(response);
                Thread.sleep(1000);
            }
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
}