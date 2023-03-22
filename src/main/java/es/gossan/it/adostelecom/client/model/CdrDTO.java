package es.gossan.it.adostelecom.client.model;

import java.io.Serializable;
import java.util.Objects;

import com.google.gson.annotations.SerializedName;

import es.gossan.it.rest.client.JSON;
import lombok.Getter;
import lombok.Setter;

public class CdrDTO implements Serializable {

    private static final long serialVersionUID = 1760397092335083071L;

    @Getter
    @Setter
    @SerializedName("calldate")
    private String calldate = null;

    @Getter
    @Setter
    @SerializedName("clid")
    private String clid = null;

    @Getter
    @Setter
    @SerializedName("src")
    private String src = null;

    @Getter
    @Setter
    @SerializedName("dst")
    private String dst = null;

    @Getter
    @Setter
    @SerializedName("dcontext")
    private String dcontext = null;

    @Getter
    @Setter
    @SerializedName("channel")
    private String channel = null;

    @Getter
    @Setter
    @SerializedName("dstchannel")
    private String dstchannel = null;

    @Getter
    @Setter
    @SerializedName("lastapp")
    private String lastapp = null;

    @Getter
    @Setter
    @SerializedName("lastdat")
    private String lastdat = null;

    @Getter
    @Setter
    @SerializedName("duration")
    private String duration = null;

    @Getter
    @Setter
    @SerializedName("billsec")
    private String billsec = null;

    @Getter
    @Setter
    @SerializedName("disposition")
    private String disposition = null;

    @Getter
    @Setter
    @SerializedName("amaflags")
    private String amaflags = null;

    @Getter
    @Setter
    @SerializedName("accountcode")
    private String accountcode = null;

    @Getter
    @Setter
    @SerializedName("userfield")
    private String userfield = null;

    @Getter
    @Setter
    @SerializedName("uniqueid")
    private String uniqueid = null;

    @Getter
    @Setter
    @SerializedName("linkedid")
    private String linkedid = null;

    @Getter
    @Setter
    @SerializedName("sequence")
    private String sequence = null;

    @Getter
    @Setter
    @SerializedName("peeraccount")
    private String peeraccount = null;

    @Getter
    @Setter
    @SerializedName("agente")
    private String agente = null;

    @Getter
    @Setter
    @SerializedName("direccion")
    private String direccion = null;

    @Getter
    @Setter
    @SerializedName("dstcall")
    private String dstcall = null;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CdrDTO object = (CdrDTO) o;
        return Objects.equals(this.calldate, object.calldate) //
                && Objects.equals(this.clid, object.clid) //
                && Objects.equals(this.dst, object.dst) //
                && Objects.equals(this.dcontext, object.dcontext) //
                && Objects.equals(this.channel, object.channel) //
                && Objects.equals(this.dstchannel, object.dstchannel) //
                && Objects.equals(this.lastapp, object.lastapp) //
                && Objects.equals(this.lastdat, object.lastdat) //
                && Objects.equals(this.duration, object.duration) //
                && Objects.equals(this.billsec, object.billsec) //
                && Objects.equals(this.disposition, object.disposition) //
                && Objects.equals(this.amaflags, object.amaflags) //
                && Objects.equals(this.accountcode, object.accountcode) //
                && Objects.equals(this.userfield, object.userfield) //
                && Objects.equals(this.uniqueid, object.uniqueid) //
                && Objects.equals(this.linkedid, object.linkedid) //
                && Objects.equals(this.sequence, object.sequence) //
                && Objects.equals(this.peeraccount, object.peeraccount) //
                && Objects.equals(this.agente, object.agente) //
                && Objects.equals(this.direccion, object.direccion) //
                && Objects.equals(this.dstcall, object.dstcall);
    }

    @Override
    public int hashCode() {
        return Objects.hash(calldate, clid, dst, dcontext, channel, dstchannel, lastapp, lastdat, duration, billsec, disposition, amaflags,
                accountcode, userfield, uniqueid, linkedid, sequence, peeraccount, agente, direccion, dstcall);
    }

    @Override
    public String toString() {
        return this.getClass().getName() + " " + new JSON().serialize(this);
    }
}
