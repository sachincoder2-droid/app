package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: wI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8679wI extends AbstractC8329v0 {
    public static final Parcelable.Creator<C8679wI> CREATOR = new F2(24);
    public final Intent O;

    public C8679wI(Intent intent) {
        this.O = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.d(parcel, 1, this.O, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
