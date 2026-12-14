package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: ii1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5043ii1 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5043ii1> CREATOR = new F2(10);
    public final boolean O;
    public final int P;

    public C5043ii1(boolean z, int i) {
        this.O = z;
        this.P = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O ? 1 : 0);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
