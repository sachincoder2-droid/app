package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: tc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7958tc0 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C7958tc0> CREATOR = new GZ2(25);
    public final String O;
    public final int P;
    public final long Q;

    public C7958tc0(long j, int i, String str) {
        this.O = str;
        this.P = i;
        this.Q = j;
    }

    public final long a() {
        long j = this.Q;
        return j == -1 ? this.P : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7958tc0) {
            C7958tc0 c7958tc0 = (C7958tc0) obj;
            String str = this.O;
            if (((str != null && str.equals(c7958tc0.O)) || (str == null && c7958tc0.O == null)) && a() == c7958tc0.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.O, Long.valueOf(a())});
    }

    public final String toString() {
        RA0 ra0 = new RA0(this);
        ra0.k(this.O, "name");
        ra0.k(Long.valueOf(a()), "version");
        return ra0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 1, this.O);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P);
        long jA = a();
        AbstractC3167bh3.m(parcel, 3, 8);
        parcel.writeLong(jA);
        AbstractC3167bh3.k(parcel, i2);
    }

    public C7958tc0(long j, String str) {
        this.O = str;
        this.Q = j;
        this.P = -1;
    }
}
