import com.qwenwork.enterprise.AdminUsersResource;
import com.qwenwork.enterprise.QwenWorkAdmin;

public class Example {
  public static void main(String[] args) throws Exception {
    boolean offline = args.length > 0 && args[0].equals("--offline");
    String base = offline ? "https://enterprise.example" : System.getenv("QWENWORK_BASE_URL");
    String key = offline ? "offline-only" : System.getenv("QWENWORK_OPENAPI_API_KEY");
    try (var admin = new QwenWorkAdmin(base, key)) {
      if (offline) {
        if (admin.users() == null) throw new AssertionError("Missing users resource");
        System.out.println("Installed Java SDK is ready");
        return;
      }
      var request = new AdminUsersResource.AdminUsersListRequest().withPage(1L).withPageSize(20L);
      var result = admin.users().list(request);
      System.out.println(result.data());
    }
  }
}
