package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class JS1 extends AbstractC8329v0 {
    public static final Parcelable.Creator<JS1> CREATOR = new F2(9);
    public final Bundle O;
    public C0242Ci P;

    public JS1(Bundle bundle) {
        this.O = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.b(parcel, 2, this.O);
        AbstractC3167bh3.k(parcel, i2);
    }
}
