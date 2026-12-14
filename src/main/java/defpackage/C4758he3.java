package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: he3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4758he3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C4758he3> CREATOR = new F2(26);
    public double O;
    public double P;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 2, 8);
        parcel.writeDouble(this.O);
        AbstractC3167bh3.m(parcel, 3, 8);
        parcel.writeDouble(this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
