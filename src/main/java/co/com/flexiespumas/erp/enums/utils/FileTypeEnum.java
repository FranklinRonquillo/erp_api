package co.com.flexiespumas.erp.enums.utils;

import lombok.Getter;

import java.util.List;

@Getter
public enum FileTypeEnum {
    PDF("pdf"),
    JPEG("jpeg"),
    JPG("jpg"),
    PNG("png"),
    XLS("xls"),
    XLSX("xlsx"),
    DOC("doc"),
    DOCX("docx"),
    CSV("csv"),
    GIF("gif"),
    PPT("ppt"),
    PPTX("pptx"),
    PPSX("ppsx"),
    ODP("odp"),
    MP4("mp4"),
    MOV("mov"),
    WMV("wmv"),
    AVI("avi"),
    AVCHD("avchd"),
    FLV("flv"),
    F4V("f4v"),
    SWF("swf"),
    MKV("mkv"),
    WEBM("webm"),
    HTML5("html5"),
    MPEG_2("mpeg-2"),
    JFIF("jfif"),
    THREE_GP("3gp"),
    TXT("txt");

    private final String value;

    FileTypeEnum(String value) {
        this.value = value;
    }

    public static boolean containValue(String findValue) {
        for (FileTypeEnum path : values()) {
            if (findValue.contains(path.value)) {
                return true;
            }
        }
        return false;
    }

    public static boolean containValues(List<String> findValue) {
        for (FileTypeEnum path : values()) {
            if (!findValue.contains(path.value)) {
                return false;
            }
        }
        return true;
    }

}
