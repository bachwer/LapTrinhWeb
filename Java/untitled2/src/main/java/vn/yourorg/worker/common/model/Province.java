package vn.yourorg.worker.common.model;

import java.io.Serializable;

public class Province implements Serializable {
    private String code;
    private String name;

    // ⚙️ Getter & Setter
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // (Tùy chọn) Constructor & toString()
    public Province() {}
    public Province(String code, String name) {
        this.code = code;
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}