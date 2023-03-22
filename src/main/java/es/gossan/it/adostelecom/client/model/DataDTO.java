package es.gossan.it.adostelecom.client.model;

import java.io.Serializable;
import java.util.Objects;

import com.google.gson.annotations.SerializedName;

import es.gossan.it.rest.client.JSON;
import lombok.Getter;
import lombok.Setter;

public class DataDTO implements Serializable {

    private static final long serialVersionUID = -8112514835274093748L;

    @Getter
    @Setter
    @SerializedName("Cdr")
    private CdrDTO cdr = null;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DataDTO object = (DataDTO) o;
        return Objects.equals(this.cdr, object.cdr);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cdr);
    }

    @Override
    public String toString() {
        return this.getClass().getName() + " " + new JSON().serialize(this);
    }
}
