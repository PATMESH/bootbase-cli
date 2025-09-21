package ${packageName}.dto.response;

public class APIResponse<T> {
    private boolean success;
    private String message;
    private T data;

    public APIResponse() {}

    public APIResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
