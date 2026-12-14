package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Li3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Li3> CREATOR = new Jb3(6);
    public final int O;
    public final String[] P;

    public Li3(int i, String[] strArr) {
        this.O = i;
        this.P = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.f(parcel, 2, this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
