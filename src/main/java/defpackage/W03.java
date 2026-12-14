package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class W03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<W03> CREATOR = new GZ2(12);
    public final C8338v13 O;

    public W03(C8338v13 c8338v13) {
        this.O = c8338v13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.d(parcel, 1, this.O, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
