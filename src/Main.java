public class Main {
    public static void main(String[] args) {

        try {
            GetRequest get = new GetRequest();
            PostRequest post = new PostRequest();
            PutRequest put = new PutRequest();
            DeleteRequest delete = new DeleteRequest();

            System.out.println("\n---- PETICION GET ----");
            get.sendGet();

            System.out.println("\n---- PETICION POST ----");
            post.sendPost();

            System.out.println("\n---- PETICION PUT ----");
            put.sendPut();

            System.out.println("\n---- PETICION DELETE ----");
            delete.sendDelete();


        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
