package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: kw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5636kw2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5636kw2> CREATOR = new F2(11);
    public final int O;
    public List P;

    public C5636kw2(int i, List list) {
        this.O = i;
        this.P = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.h(parcel, 2, this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
