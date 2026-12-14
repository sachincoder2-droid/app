package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: v13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8338v13 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C8338v13> CREATOR = new GZ2(19);
    public final boolean O;
    public final byte[] P;
    public final boolean Q;
    public final float R;
    public final boolean S;

    public C8338v13(boolean z, byte[] bArr, boolean z2, float f, boolean z3) {
        this.O = z;
        this.P = bArr;
        this.Q = z2;
        this.R = f;
        this.S = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O ? 1 : 0);
        AbstractC3167bh3.c(parcel, 2, this.P);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q ? 1 : 0);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeFloat(this.R);
        AbstractC3167bh3.m(parcel, 5, 4);
        parcel.writeInt(this.S ? 1 : 0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
