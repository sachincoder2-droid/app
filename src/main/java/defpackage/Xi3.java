package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Xi3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Xi3> CREATOR = new Jb3(19);
    public final String O;
    public final String P;
    public final int Q;

    public Xi3(String str, int i, String str2) {
        this.O = str;
        this.P = str2;
        this.Q = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 1, this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.k(parcel, i2);
    }
}
