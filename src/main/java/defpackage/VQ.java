package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public final class VQ extends AbstractC8329v0 {
    public final int O;
    public final int P;
    public final PendingIntent Q;
    public final String R;
    public static final VQ S = new VQ(0);
    public static final Parcelable.Creator<VQ> CREATOR = new GZ2(7);

    public VQ(int i, int i2, PendingIntent pendingIntent, String str) {
        this.O = i;
        this.P = i2;
        this.Q = pendingIntent;
        this.R = str;
    }

    public static String a(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case TYPE_UINT32_VALUE:
                        return "CANCELED";
                    case TYPE_ENUM_VALUE:
                        return "TIMEOUT";
                    case TYPE_SFIXED32_VALUE:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case TYPE_SINT32_VALUE:
                        return "SIGN_IN_FAILED";
                    case TYPE_SINT64_VALUE:
                        return "SERVICE_UPDATING";
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return AbstractC1329Mu.g("UNKNOWN_ERROR_CODE(", i, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VQ)) {
            return false;
        }
        VQ vq = (VQ) obj;
        return this.P == vq.P && I73.c(this.Q, vq.Q) && I73.c(this.R, vq.R);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.P), this.Q, this.R});
    }

    public final String toString() {
        RA0 ra0 = new RA0(this);
        ra0.k(a(this.P), "statusCode");
        ra0.k(this.Q, "resolution");
        ra0.k(this.R, "message");
        return ra0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.d(parcel, 3, this.Q, i);
        AbstractC3167bh3.e(parcel, 4, this.R);
        AbstractC3167bh3.k(parcel, i2);
    }

    public VQ(int i) {
        this(1, i, null, null);
    }

    public VQ(int i, PendingIntent pendingIntent) {
        this(1, i, pendingIntent, null);
    }
}
