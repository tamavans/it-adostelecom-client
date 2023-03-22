package es.gossan.it.adostelecom.client.model;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import com.google.gson.annotations.SerializedName;

import es.gossan.it.rest.client.JSON;
import lombok.Getter;
import lombok.Setter;

public class CdrsJsonResponseDTO implements Serializable {

    private static final long serialVersionUID = -1578529560183637127L;

    @Getter
    @Setter
    @SerializedName("data")
    private List<DataDTO> data = null;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CdrsJsonResponseDTO object = (CdrsJsonResponseDTO) o;
        return Objects.equals(this.data, object.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data);
    }

    @Override
    public String toString() {
        return this.getClass().getName() + " " + new JSON().serialize(this);
    }
}
