import com.fasterxml.jackson.annotation.JsonProperty;

public class Answer {

    String message;
    String code;
    String status;

    public Answer(@JsonProperty("message") String message,
                  @JsonProperty("code") String code,
                  @JsonProperty("status") String status) {
        this.message = message;
        this.code = code;
        this.status = status;
    }
}
