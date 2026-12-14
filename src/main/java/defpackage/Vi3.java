package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Vi3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Vi3> CREATOR = new Jb3(18);
    public final String O;
    public final String P;

    public Vi3(String str, String str2) {
        this.O = str;
        this.P = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.e(parcel, 1, this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
