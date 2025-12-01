package co.com.flexiespumas.erp.objects.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SenderPhoneObj {
    private String recipient;
    private String type;
    private String content;
    private String tag;
    private String sender;

    public SenderPhoneObj(String phoneNumber, String message) {
        this.recipient = phoneNumber;
        this.content = message;
        this.type = "transactional";
        this.tag = "Capital Humano";
        this.sender = "123456";
    }
}
