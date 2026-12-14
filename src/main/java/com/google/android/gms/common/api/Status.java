package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.crypto.tink.subtle.Base64;
import defpackage.AbstractC3167bh3;
import defpackage.AbstractC6494o8;
import defpackage.AbstractC8329v0;
import defpackage.GZ2;
import defpackage.I73;
import defpackage.RA0;
import defpackage.VQ;
import java.util.Arrays;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC8329v0 implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new GZ2(8);
    public final int O;
    public final String P;
    public final PendingIntent Q;
    public final VQ R;

    public Status(int i, String str, PendingIntent pendingIntent, VQ vq) {
        this.O = i;
        this.P = str;
        this.Q = pendingIntent;
        this.R = vq;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.O == status.O && I73.c(this.P, status.P) && I73.c(this.Q, status.Q) && I73.c(this.R, status.R);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.O), this.P, this.Q, this.R});
    }

    public final String toString() {
        RA0 ra0 = new RA0(this);
        String strJ = this.P;
        if (strJ == null) {
            int i = this.O;
            switch (i) {
                case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                    strJ = "SUCCESS_CACHE";
                    break;
                case 0:
                    strJ = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strJ = AbstractC6494o8.j("unknown status code: ", i);
                    break;
                case 2:
                    strJ = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strJ = "SERVICE_DISABLED";
                    break;
                case 4:
                    strJ = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strJ = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strJ = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strJ = "NETWORK_ERROR";
                    break;
                case 8:
                    strJ = "INTERNAL_ERROR";
                    break;
                case 10:
                    strJ = "DEVELOPER_ERROR";
                    break;
                case TYPE_UINT32_VALUE:
                    strJ = "ERROR";
                    break;
                case TYPE_ENUM_VALUE:
                    strJ = "INTERRUPTED";
                    break;
                case TYPE_SFIXED32_VALUE:
                    strJ = "TIMEOUT";
                    break;
                case 16:
                    strJ = "CANCELED";
                    break;
                case TYPE_SINT32_VALUE:
                    strJ = "API_NOT_CONNECTED";
                    break;
                case TYPE_SINT64_VALUE:
                    strJ = "DEAD_CLIENT";
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    strJ = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strJ = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strJ = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strJ = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        ra0.k(strJ, "statusCode");
        ra0.k(this.Q, "resolution");
        return ra0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.d(parcel, 3, this.Q, i);
        AbstractC3167bh3.d(parcel, 4, this.R, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
