package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: x03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8869x03 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C8869x03> CREATOR = new GZ2(24);
    public final String O;
    public final String P;

    public C8869x03(String str, String str2) {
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
